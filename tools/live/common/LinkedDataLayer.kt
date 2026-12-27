package com.ffmathy.pooparazzi.live

import com.ffmathy.pooparazzi.core.Core
import com.ffmathy.pooparazzi.core.sync.DataLayer
import com.ffmathy.pooparazzi.core.sync.PeerState
import com.ffmathy.pooparazzi.core.sync.RemoteItem
import java.io.File
import java.net.URLDecoder
import java.net.URLEncoder
import java.nio.file.Files
import java.nio.file.StandardCopyOption
import java.util.concurrent.atomic.AtomicBoolean
import kotlin.concurrent.thread
import kotlinx.coroutines.runBlocking
import kotlinx.coroutines.withTimeoutOrNull

/**
 * The Wearable Data Layer between the live phone and the live watch, which have no Play Services: each is a JVM of its
 * own, so the items live in a folder both see ([root], live.link): `items/<node>/<path>`, one file per item, as each
 * device's data layer holds the items every node put. A device that runs touches `alive/<node>` every turn ([beat]); the
 * other is connected while that is fresh. [deliver] hands the items the other device changed to this one's sync, as
 * the listener service does on a watch.
 */
class LinkedDataLayer(private val root: File, private val node: String, private val other: String) : DataLayer {
    private val seen = mutableMapOf<String, Long>()
    private val delivering = AtomicBoolean(false)

    override suspend fun put(path: String, data: ByteArray, urgent: Boolean) {
        // Out of reach, what this device puts waits here (as Play services keeps it) until the devices meet again.
        val folder = File(root, if (apart) "outbox/$node" else "items/$node").apply { mkdirs() }
        val next = File(folder, ".next-${System.nanoTime()}").apply { writeBytes(data) }
        Files.move(next.toPath(), File(folder, URLEncoder.encode(path, Charsets.UTF_8)).toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE)
    }

    override suspend fun items(pathPrefix: String): List<RemoteItem> =
        (listOf(node, other).flatMap { owner -> stored(owner) } + stored(node, "outbox")).filter { it.path.startsWith(pathPrefix) }

    override suspend fun localNodeId(): String = node

    override suspend fun peerState(): PeerState {
        val alive = File(root, "alive/$other")
        return when {
            !alive.exists() -> PeerState.NONE
            apart -> PeerState.DISCONNECTED
            System.currentTimeMillis() - alive.lastModified() < ALIVE_MILLIS -> PeerState.CONNECTED
            else -> PeerState.DISCONNECTED
        }
    }

    /** This device runs: the other sees it connected. */
    fun beat() {
        File(root, "alive").mkdirs()
        File(root, "alive/$node").apply { if (!exists()) createNewFile() }.setLastModified(System.currentTimeMillis())
    }

    /** The other device's items as they are now, counted as seen: what this device's start pulls itself. */
    fun catchUp() {
        File(root, "items/$other").listFiles()?.forEach { seen[it.name] = it.lastModified() }
    }

    /**
     * The items the other device put since the last look, merged into this device's log and settings on a thread of
     * their own, as Play Services calls the listener service, then the after-merge work (the watch's tile).
     */
    fun deliver() {
        if (apart) return
        // Back in reach: what waited goes over.
        File(root, "outbox/$node").listFiles()?.filter { !it.name.startsWith(".") }?.forEach { file ->
            val folder = File(root, "items/$node").apply { mkdirs() }
            Files.move(file.toPath(), File(folder, file.name).toPath(), StandardCopyOption.REPLACE_EXISTING, StandardCopyOption.ATOMIC_MOVE)
        }
        if (delivering.get()) return
        val changed = File(root, "items/$other").listFiles().orEmpty().filter { !it.name.startsWith(".") && seen[it.name] != it.lastModified() }
        if (changed.isEmpty()) return
        changed.forEach { seen[it.name] = it.lastModified() }
        val items = changed.mapNotNull { file -> runCatching { RemoteItem(URLDecoder.decode(file.name, Charsets.UTF_8), file.readBytes(), other) }.getOrNull() }
        delivering.set(true)
        thread(name = "live data layer", isDaemon = true) {
            try {
                val graph = Core.graph
                runBlocking {
                    val applied = withTimeoutOrNull(20_000) { graph.sync.receive(items) } ?: 0
                    val after = graph.afterRemoteMerge
                    if (applied > 0 && after != null) withTimeoutOrNull(5_000) { after() }
                }
            } catch (e: Exception) {
                println("live: the data layer could not deliver: $e")
            } finally {
                delivering.set(false)
            }
        }
    }

    /** Whether the phone is out of the watch's reach (the watch's "Phone" button): both devices see the other away. */
    var apart: Boolean
        get() = File(root, "apart").exists()
        set(value) {
            if (value) File(root, "apart").createNewFile() else File(root, "apart").delete()
        }

    private fun stored(owner: String, box: String = "items"): List<RemoteItem> =
        File(root, "$box/$owner").listFiles().orEmpty().filter { !it.name.startsWith(".") }.mapNotNull { file ->
            runCatching { RemoteItem(URLDecoder.decode(file.name, Charsets.UTF_8), file.readBytes(), owner) }.getOrNull()
        }

    /** What [node] put, gone: a new install of it. */
    fun forget(node: String) {
        File(root, "items/$node").deleteRecursively()
        File(root, "outbox/$node").deleteRecursively()
        if (node == other) seen.clear()
    }

    companion object {
        /** How fresh the other device's beat must be for it to count as connected. */
        const val ALIVE_MILLIS = 5_000L

        /** The link folder both devices were given (live.link), or null when the device runs alone. */
        fun root(): File? = System.getProperty("live.link")?.takeIf { it.isNotBlank() }?.let(::File)
    }
}

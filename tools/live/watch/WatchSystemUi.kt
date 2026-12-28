package com.ffmathy.pooparazzi.live

import android.app.Activity
import android.app.Application
import android.app.Notification
import android.app.NotificationManager
import android.app.Service
import android.content.ComponentName
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.drawable.GradientDrawable
import android.util.TypedValue
import android.view.Gravity
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.TextView
import androidx.lifecycle.Lifecycle
import androidx.test.core.app.ActivityScenario
import androidx.test.platform.app.InstrumentationRegistry
import androidx.wear.protolayout.DeviceParametersBuilders
import androidx.wear.protolayout.ResourceBuilders
import androidx.wear.protolayout.StateBuilders
import androidx.wear.protolayout.expression.VersionBuilders
import androidx.wear.tiles.RequestBuilders
import androidx.wear.tiles.ResourcesCallback
import androidx.wear.tiles.ResourcesData
import androidx.wear.tiles.ResourcesRequestData
import androidx.wear.tiles.TileBuilders
import androidx.wear.tiles.TileCallback
import androidx.wear.tiles.TileData
import androidx.wear.tiles.TileProvider
import androidx.wear.tiles.TileRequestData
import androidx.wear.tiles.TileService
import androidx.wear.tiles.renderer.TileRenderer
import androidx.wear.watchface.complications.data.ComplicationData
import androidx.wear.watchface.complications.data.ComplicationText
import androidx.wear.watchface.complications.data.ComplicationType
import androidx.wear.watchface.complications.data.LongTextComplicationData
import androidx.wear.watchface.complications.data.ShortTextComplicationData
import androidx.wear.watchface.complications.datasource.ComplicationDataSourceService
import androidx.wear.watchface.complications.datasource.ComplicationRequest
import com.ffmathy.pooparazzi.wear.MainActivity
import java.text.DateFormat
import java.time.Instant
import java.util.Date
import java.util.concurrent.atomic.AtomicReference
import org.robolectric.Robolectric
import org.robolectric.Shadows.shadowOf
import org.robolectric.shadows.ShadowLooper

/**
 * The watch's own screens around the app, for what the app hands to the system: the watch face (the time, the app's
 * four complications as the face's editor names them, and its Ongoing Activity's chip, each tappable as on a face)
 * and the tile carousel with the app's tile (the system binds the tile service, asks for a tile as a host does, and
 * the real ProtoLayout renderer draws it; a button that logs asks for the next tile at once). They are real Android
 * views in one window over the app's. The face stops the app's activity, as leaving it on a watch does; a tap on a
 * complication, the Ongoing Activity, the tile or the app's chip brings it back.
 */
internal class WatchSystemUi(private val app: Application, private val problem: (String, Throwable) -> Unit) {
    private val density = app.resources.displayMetrics.density
    private val windows = app.getSystemService(WindowManager::class.java)
    private val root = FrameLayout(app)
    private var shown = false

    private enum class Screen { FACE, TILE }

    private var screen: Screen? = null

    lateinit var scenario: ActivityScenario<MainActivity>

    /** The system's window, for the screenshot and the screen reader: it covers the app's while it shows. */
    val view: View get() = root

    val covering: Boolean get() = screen != null

    fun start(scenario: ActivityScenario<MainActivity>) {
        this.scenario = scenario
        while (shadowOf(app).nextStartedActivity != null) Unit
    }

    /** The app's own window's root, for the crown. */
    fun appRoot(): View? = activity()?.window?.decorView

    /** Picks up what the app or a surface started: the app, brought forward. */
    fun tick() {
        val started = shadowOf(app).nextStartedActivity ?: activity()?.let { shadowOf(it).nextStartedActivity }
        if (started != null) runCatching { openApp(started) }.onFailure { problem("opening $started", it) }
        // The app gone (Back on its first screen): the watch face, as on a watch.
        if (!covering && activity() == null) face()
    }

    private var lastDue = 0L

    /** Fires the app's alarms that have come due (the Ongoing Activity's minute), a few times a second. */
    fun runDue() {
        val now = System.currentTimeMillis()
        if (now - lastDue < 500) return
        lastDue = now
        fireDueAlarms(app, watchNow(), problem)
    }

    private var drawnFrom: Any? = null
    private var lastDraw = 0L

    /** Draws the face or the tile again when what it shows changed (checked every second), never while touched. */
    fun refresh(fingerDown: Boolean) {
        if (!covering || fingerDown) return
        val now = System.currentTimeMillis()
        if (now - lastDraw < 1_000) return
        lastDraw = now
        runCatching {
            if (screen == Screen.TILE) {
                // The host asks again as the tile's freshness runs out; here, every few seconds.
                // By the watch's time, which the step clock holds still: asking the tile again lets time go by.
                if (watchNow() - tileAt > TILE_REFRESH_MILLIS) draw()
            } else if (faceSource() != drawnFrom) {
                draw()
            }
        }.onFailure { problem("watch face", it) }
    }

    fun face() {
        screen = Screen.FACE
        stopApp()
        draw()
    }

    fun tile() {
        screen = Screen.TILE
        stopApp()
        draw()
    }

    /** Back: the tile goes back to the face; on the face it does nothing. False when the app shows. */
    fun back(): Boolean {
        if (!covering) return false
        if (screen == Screen.TILE) face()
        return true
    }

    private fun draw() {
        val top = screen
        if (top == null) {
            if (shown) { windows.removeView(root); shown = false }
            return
        }
        root.removeAllViews()
        root.addView(if (top == Screen.FACE) watchFace() else tileScreen())
        if (!shown) {
            val params = WindowManager.LayoutParams(
                WindowManager.LayoutParams.MATCH_PARENT, WindowManager.LayoutParams.MATCH_PARENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY, 0, PixelFormat.OPAQUE,
            )
            windows.addView(root, params)
            shown = true
        }
    }

    private fun activity(): Activity? {
        var found: Activity? = null
        runCatching { scenario.onActivity { found = it } }
        return found?.takeUnless { it.isFinishing || it.isDestroyed }
    }

    private fun stopApp() {
        if (activity() != null) runCatching { scenario.moveToState(Lifecycle.State.CREATED) }.onFailure { problem("stopping the app", it) }
    }

    private fun openApp(given: Intent?) {
        val intent = given?.let { Intent(it).setComponent(ComponentName(app, MainActivity::class.java)) }
        screen = null
        draw()
        if (activity() == null) {
            runCatching { scenario.close() }
            scenario = ActivityScenario.launch(intent ?: Intent(app, MainActivity::class.java).setAction(Intent.ACTION_MAIN))
            return
        }
        runCatching { scenario.moveToState(Lifecycle.State.RESUMED) }.onFailure { problem("resuming the app", it) }
        if (intent != null) scenario.onActivity { InstrumentationRegistry.getInstrumentation().callActivityOnNewIntent(it, intent) }
    }

    // ---- The watch face ---------------------------------------------------------------------------------------------

    private fun complicationNames(): List<String> {
        val intent = Intent(ComplicationDataSourceService.ACTION_COMPLICATION_UPDATE_REQUEST).setPackage(app.packageName)
        return app.packageManager.queryIntentServices(intent, PackageManager.GET_META_DATA).map { it.serviceInfo.loadLabel(app.packageManager).toString() }
    }

    /** What the face shows: the minute, each complication's lines, and the Ongoing Activity's. */
    private fun faceSource(): Any = Triple(
        watchNow() / 60_000,
        complicationNames().map { name -> runCatching { complication(name) }.getOrDefault("") },
        ongoing()?.let { it.extras.getCharSequence(Notification.EXTRA_TITLE)?.toString() + it.extras.getCharSequence(Notification.EXTRA_TEXT) },
    )

    private fun watchFace(): View {
        drawnFrom = faceSource()
        val face = LinearLayout(app).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER_HORIZONTAL
            background = GradientDrawable().apply { shape = GradientDrawable.OVAL; setColor(Color.BLACK) }
            setPadding(dp(28), dp(22), dp(28), dp(16))
        }
        face.addView(text(DateFormat.getTimeInstance(DateFormat.SHORT).format(Date(watchNow())), 30f, center = true))
        val grid = LinearLayout(app).apply { orientation = LinearLayout.VERTICAL }
        complicationNames().chunked(2).forEach { pair ->
            val row = LinearLayout(app).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER }
            pair.forEach { name -> row.addView(complicationChip(name), LinearLayout.LayoutParams(0, ViewGroup.LayoutParams.WRAP_CONTENT, 1f).apply { setMargins(dp(2), dp(3), dp(2), dp(3)) }) }
            grid.addView(row)
        }
        face.addView(grid, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        ongoing()?.let { n ->
            val title = n.extras.getCharSequence(Notification.EXTRA_TITLE)?.toString().orEmpty()
            face.addView(chip("● $title", "Ongoing Activity: $title") {
                runCatching { n.contentIntent?.send() }.onFailure { problem("the Ongoing Activity", it) }
                tick()
            })
        }
        face.addView(chip("Pooparazzi", "Open Pooparazzi") { openApp(null) })
        val frame = FrameLayout(app).apply { setBackgroundColor(Color.BLACK) }
        frame.addView(face, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
        return frame
    }

    private fun complicationChip(name: String): View {
        val shows = runCatching { complication(name) }.getOrElse { problem("complication $name", it); "?" }
        val lines = shows.lines()
        return LinearLayout(app).apply {
            orientation = LinearLayout.VERTICAL
            gravity = Gravity.CENTER
            background = GradientDrawable().apply { setColor(Color.rgb(0x22, 0x22, 0x28)); cornerRadius = 14 * density }
            setPadding(dp(4), dp(3), dp(4), dp(3))
            addView(text(lines.getOrElse(0) { "" }, 12f, center = true).apply { importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO })
            lines.getOrNull(1)?.takeIf { it.isNotEmpty() }?.let { addView(text(it, 9f, center = true, dim = true).apply { importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO }) }
            // Which it is, small, as the face's editor names it.
            addView(text(name, 7f, center = true, dim = true).apply { importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO })
            // Spoken as the face speaks a complication: its own spoken name, else its texts; the face's editor names it.
            contentDescription = "$name: " + (lines.getOrNull(2) ?: lines.take(2).joinToString(", "))
            isClickable = true
            setOnClickListener { runCatching { tapComplication(name) }.onFailure { problem("tapping $name", it) } }
        }
    }

    private fun ongoing(): Notification? = app.getSystemService(NotificationManager::class.java).activeNotifications
        .firstOrNull { it.notification.flags and Notification.FLAG_ONGOING_EVENT != 0 }?.notification

    /** The complication [name]'s data, as a watch face asks its data source for it. */
    private fun complicationData(name: String): ComplicationData {
        val intent = Intent(ComplicationDataSourceService.ACTION_COMPLICATION_UPDATE_REQUEST).setPackage(app.packageName)
        val info = app.packageManager.queryIntentServices(intent, PackageManager.GET_META_DATA)
            .map { it.serviceInfo }
            .first { it.loadLabel(app.packageManager).toString() == name }
        val types = info.metaData?.getString(ComplicationDataSourceService.METADATA_KEY_SUPPORTED_TYPES).orEmpty()
        val type = if (types.split(",").first().trim() == "LONG_TEXT") ComplicationType.LONG_TEXT else ComplicationType.SHORT_TEXT
        @Suppress("UNCHECKED_CAST")
        val serviceClass = Class.forName(info.name) as Class<out ComplicationDataSourceService>
        val service = services.getOrPut(info.name) { Robolectric.buildService(serviceClass, intent).create().get().also { (it as ComplicationDataSourceService).onBind(intent) } } as ComplicationDataSourceService
        val answer = AtomicReference<ComplicationData?>()
        val done = AtomicReference(false)
        service.onComplicationRequest(
            ComplicationRequest(1, type, false),
            object : ComplicationDataSourceService.ComplicationRequestListener {
                override fun onComplicationData(complicationData: ComplicationData?) {
                    answer.set(complicationData)
                    done.set(true)
                }
            },
        )
        awaitService { done.get() }
        return answer.get() ?: throw IllegalStateException("the complication $name sent nothing")
    }

    private val services = mutableMapOf<String, Service>()

    /** Its text, title and spoken name, one per line. */
    private fun complication(name: String): String {
        val data = complicationData(name)
        val now = Instant.now()
        fun ComplicationText?.at(): String? = this?.getTextAt(app.resources, now)?.toString()?.takeIf { it.isNotEmpty() }
        val lines = when (data) {
            is ShortTextComplicationData -> listOf(data.text.at(), data.title.at(), data.contentDescription.at())
            is LongTextComplicationData -> listOf(data.text.at(), data.title.at(), data.contentDescription.at())
            else -> listOf(data.toString())
        }
        return lines.map { it ?: "" }.joinToString("\n").trimEnd('\n')
    }

    private fun tapComplication(name: String) {
        val tap = complicationData(name).tapAction ?: return
        tap.send()
        tick()
    }

    // ---- The tile ---------------------------------------------------------------------------------------------------

    private var tileProvider: TileProvider? = null
    private var pendingTileClick: String? = null
    private var tileAt = 0L

    private fun tileScreen(): View {
        tileAt = watchNow()
        val clicked = pendingTileClick
        pendingTileClick = null
        val frame = FrameLayout(app).apply { setBackgroundColor(Color.BLACK) }
        val tile = runCatching { renderTile(clicked) }.getOrElse { problem("the tile", it); text("The tile could not be drawn: $it", 12f, center = true) }
        frame.addView(tile, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.MATCH_PARENT))
        tileAt = watchNow()
        return frame
    }

    /** The tile as the carousel draws it now: asked for (with the button just tapped), then drawn by the renderer. */
    private fun renderTile(clickId: String?): View {
        val provider = tileProvider ?: run {
            val intent = Intent(TileService.ACTION_BIND_TILE_PROVIDER).setPackage(app.packageName)
            val info = app.packageManager.queryIntentServices(intent, 0).single().serviceInfo
            @Suppress("UNCHECKED_CAST")
            val type = Class.forName(info.name) as Class<out Service>
            val service = Robolectric.buildService(type, intent).create().get()
            services[info.name] = service
            TileProvider.Stub.asInterface(service.onBind(intent)).also { tileProvider = it }
        }
        val request = RequestBuilders.TileRequest.Builder().setTileId(TILE_ID).setDeviceConfiguration(device())
        if (clickId != null) request.setCurrentState(clickedState(clickId))
        val answer = AtomicReference<TileData>()
        provider.onTileRequest(
            TILE_ID,
            TileRequestData(protoBytes(request.build()), TileRequestData.VERSION_PROTOBUF),
            object : TileCallback.Stub() {
                override fun updateTileData(tileData: TileData) = answer.set(tileData)
            },
        )
        awaitService { answer.get() != null }
        val tile = fromProto("androidx.wear.tiles.proto.TileProto\$Tile", answer.get().contents, TileBuilders.Tile::class.java)
        val resources = tileResources(provider, tile.resourcesVersion)
        val now = watchNow()
        val entry = tile.tileTimeline!!.timelineEntries.firstOrNull { entry ->
            val validity = entry.validity
            validity == null || (validity.startMillis <= now && (validity.endMillis == 0L || now < validity.endMillis))
        } ?: tile.tileTimeline!!.timelineEntries.first()
        val size = (WATCH_DP * density).toInt()
        val holder = FrameLayout(app)
        holder.layoutParams = ViewGroup.LayoutParams(size, size)
        val renderer = TileRenderer(app, Runnable::run) { state: StateBuilders.State ->
            // A button that logs: the host asks for the next tile with it.
            pendingTileClick = state.lastClickableId
            holder.post { draw(); tick() }
        }
        followWatchClock(renderer)
        val inflated = renderer.inflateAsync(entry.layout!!, resources, holder)
        awaitService { inflated.isDone }
        inflated.get()
        return holder
    }

    private fun tileResources(provider: TileProvider, version: String): ResourceBuilders.Resources {
        val request = RequestBuilders.ResourcesRequest.Builder().setTileId(TILE_ID).setVersion(version).setDeviceConfiguration(device()).build()
        val answer = AtomicReference<ResourcesData>()
        provider.onResourcesRequest(
            TILE_ID,
            ResourcesRequestData(protoBytes(request), ResourcesRequestData.VERSION_PROTOBUF),
            object : ResourcesCallback.Stub() {
                override fun updateResources(resourcesData: ResourcesData) = answer.set(resourcesData)
            },
        )
        awaitService { answer.get() != null }
        return fromProto("androidx.wear.protolayout.proto.ResourceProto\$Resources", answer.get().contents, ResourceBuilders.Resources::class.java)
    }

    private fun device() = DeviceParametersBuilders.DeviceParameters.Builder()
        .setScreenWidthDp(WATCH_DP)
        .setScreenHeightDp(WATCH_DP)
        .setScreenDensity(density)
        .setFontScale(app.resources.configuration.fontScale)
        .setScreenShape(DeviceParametersBuilders.SCREEN_SHAPE_ROUND)
        .setDevicePlatform(DeviceParametersBuilders.DEVICE_PLATFORM_WEAR_OS)
        .setRendererSchemaVersion(VersionBuilders.VersionInfo.Builder().setMajor(1).setMinor(500).build())
        .build()

    /** The host fills in the tapped clickable's id; it is only settable on the proto. */
    private fun clickedState(clickId: String): StateBuilders.State {
        val protoClass = Class.forName("androidx.wear.protolayout.proto.StateProto\$State")
        val builder = protoClass.getMethod("newBuilder").invoke(null)
        builder.javaClass.getMethod("setLastClickableId", String::class.java).invoke(builder, clickId)
        val proto = builder.javaClass.getMethod("build").invoke(builder)
        return StateBuilders.State::class.java.getMethod("fromProto", protoClass).invoke(null, proto) as StateBuilders.State
    }

    private fun protoBytes(builderOutput: Any): ByteArray {
        val proto = builderOutput.javaClass.getMethod("toProto").invoke(builderOutput)
        return proto.javaClass.getMethod("toByteArray").invoke(proto) as ByteArray
    }

    private fun <T> fromProto(protoClass: String, bytes: ByteArray, type: Class<T>): T {
        val proto = Class.forName(protoClass).getMethod("parseFrom", ByteArray::class.java).invoke(null, bytes)
        @Suppress("UNCHECKED_CAST")
        return type.getMethod("fromProto", proto.javaClass).invoke(null, proto) as T
    }

    /** Runs the main looper (the services' answers) while their background work (Room) finishes. */
    private fun awaitService(condition: () -> Boolean) {
        val deadline = System.currentTimeMillis() + 15_000
        while (!condition()) {
            // The watch's time goes on meanwhile, as it does while a service works (its answers can wait for a frame).
            ShadowLooper.idleMainLooper(10, java.util.concurrent.TimeUnit.MILLISECONDS)
            if (condition()) break
            check(System.currentTimeMillis() < deadline) { "the watch's service didn't answer in 15 s" }
            Thread.sleep(10)
        }
    }

    // ---- Views ------------------------------------------------------------------------------------------------------

    private fun dp(value: Int): Int = (value * density).toInt()

    private fun text(value: String, size: Float, center: Boolean = false, dim: Boolean = false) = TextView(app).apply {
        text = value
        setTextSize(TypedValue.COMPLEX_UNIT_SP, size)
        setTextColor(if (dim) Color.rgb(0xB0, 0xB0, 0xB8) else Color.WHITE)
        if (center) gravity = Gravity.CENTER_HORIZONTAL
    }

    private fun chip(label: String, spoken: String, onClick: () -> Unit) = text(label, 12f, center = true).apply {
        background = GradientDrawable().apply { setColor(Color.rgb(0x30, 0x2C, 0x3A)); cornerRadius = 16 * density }
        setPadding(dp(10), dp(5), dp(10), dp(5))
        contentDescription = spoken
        isClickable = true
        setOnClickListener { onClick() }
        layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin = dp(4) }
    }

    private companion object {
        /** The watch's screen, in dp (its qualifiers). */
        const val WATCH_DP = 227

        /** The id the tile carousel gives the tile. */
        const val TILE_ID = 7

        /** How often the open tile is asked for again (its times move on the minute). */
        const val TILE_REFRESH_MILLIS = 5_000L
    }
}

/** The watch's time: the app's own clock on the live watch (it stands still on the step clock), else the wall clock. */
/**
 * Makes the tile's own clock the watch's. The renderer works out what reads against the time ("3h ago", a sleep's
 * minutes) by itself, from the system's clock, which on Robolectric is the computer's: a `pass` or a time ail set
 * would leave the tile counting from the real time, against logs stamped on the watch's. It offers no way to give it
 * another clock, so the clock the renderer's time source holds (EpochTimePlatformDataSource.mClock) is swapped for
 * the watch's.
 */
private fun followWatchClock(renderer: Any) {
    val clock = java.util.function.Supplier<java.time.Instant> { java.time.Instant.ofEpochMilli(watchNow()) }
    val seen = java.util.Collections.newSetFromMap(java.util.IdentityHashMap<Any, Boolean>())
    var swapped = 0
    fun walk(o: Any?, depth: Int) {
        if (o == null || depth > 8 || !seen.add(o)) return
        val type = o.javaClass
        if (!type.name.startsWith("androidx.wear.")) return
        if (type.name == "androidx.wear.protolayout.expression.pipeline.EpochTimePlatformDataSource") {
            type.getDeclaredField("mClock").apply { isAccessible = true }.set(o, clock)
            swapped++
            return
        }
        var c: Class<*>? = type
        while (c != null && c != Any::class.java) {
            for (field in c.declaredFields) {
                if (java.lang.reflect.Modifier.isStatic(field.modifiers) || field.type.isPrimitive) continue
                walk(runCatching { field.isAccessible = true; field.get(o) }.getOrNull(), depth + 1)
            }
            c = c.superclass
        }
    }
    walk(renderer, 0)
    check(swapped > 0) { "the tile renderer's clock wasn't found (EpochTimePlatformDataSource.mClock): its times would run on the computer's clock" }
}

private fun watchNow(): Long = com.ffmathy.pooparazzi.core.data.ClockOverride.instance?.now() ?: System.currentTimeMillis()

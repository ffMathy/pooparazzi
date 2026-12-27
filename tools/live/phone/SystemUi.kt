package com.ffmathy.pooparazzi.live

import android.Manifest
import android.app.Activity
import android.app.Application
import android.app.Notification
import android.app.NotificationManager
import android.appwidget.AppWidgetManager
import android.appwidget.AppWidgetProviderInfo
import android.content.ComponentName
import android.content.Intent
import android.content.pm.PackageManager
import android.graphics.Color
import android.graphics.PixelFormat
import android.graphics.Typeface
import android.graphics.drawable.GradientDrawable
import android.net.Uri
import android.provider.Settings
import android.service.notification.StatusBarNotification
import android.util.TypedValue
import android.view.Gravity
import android.view.MotionEvent
import android.view.View
import android.view.ViewGroup
import android.view.WindowManager
import android.widget.EditText
import com.ffmathy.pooparazzi.phone.account.AppAccounts
import android.widget.FrameLayout
import android.widget.LinearLayout
import android.widget.ScrollView
import android.widget.TextView
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import android.content.BroadcastReceiver
import android.os.Bundle
import android.util.SizeF
import android.widget.RemoteViews
import android.graphics.drawable.Icon
import androidx.work.Configuration
import androidx.work.WorkInfo
import androidx.work.WorkManager
import androidx.work.WorkQuery
import androidx.work.testing.WorkManagerTestInitHelper
import java.util.concurrent.Executors
import androidx.lifecycle.Lifecycle
import androidx.lifecycle.LifecycleOwner
import androidx.test.core.app.ActivityScenario
import androidx.test.platform.app.InstrumentationRegistry
import com.ffmathy.pooparazzi.phone.MainActivity
import com.ffmathy.pooparazzi.phone.widget.CoverWidgetReceiver
import com.ffmathy.pooparazzi.phone.widget.LogWidgetReceiver
import com.ffmathy.pooparazzi.phone.widget.QuickWidgetReceiver
import java.io.File
import java.net.HttpURLConnection
import java.net.URL
import java.text.DateFormat
import java.util.Date
import org.json.JSONObject
import org.robolectric.Shadows.shadowOf
import org.robolectric.shadows.ShadowActivity

/**
 * The phone's own screens around the app, as a phone's system shows them, for what the app hands to the system: the
 * home screen with the app's real widgets (Glance draws them for real widget ids, and their buttons send the widgets'
 * own PendingIntents) and the app's icon, a Mail app (the sign-in emails the Firebase emulator sent, and the links
 * shared from this phone), the notification shade (the posted notifications drawn by the system's own templates, with
 * their buttons), the question whether to allow notifications, the system's notification settings for the app, and a
 * page for what the app asked another app to open (the share sheet, a web page).
 *
 * They are real Android views in one window over the app's, so the screenshot, the screen reader's list and touches
 * treat them as any window. Home stops the app's activity, as on a phone; opening the app (its icon, a widget, a
 * notification, a link) brings it back.
 */
internal class SystemUi(
    private val app: Application,
    private val dir: File,
    private val problem: (String, Throwable) -> Unit,
) {
    private val density = app.resources.displayMetrics.density
    private val windows = app.getSystemService(WindowManager::class.java)
    private val notifications = app.getSystemService(NotificationManager::class.java)
    private val root = FrameLayout(app)
    private var shown = false

    /** The system's screens open over the app, the one showing last; empty while the app shows. */
    private val screens = mutableListOf<Screen>()

    lateinit var scenario: ActivityScenario<MainActivity>
    private var permissionAsked: ShadowActivity.PermissionsRequest? = null
    private val expanded = mutableSetOf<String>()

    private enum class Screen { HOME, SHADE, MAIL, BACKEND, NOTIFICATION_SETTINGS, CHANNEL_SETTINGS, PERMISSION, SHARE, ELSEWHERE }

    private var channelShown: String? = null
    private var shared: String = ""
    private var elsewhere: String = ""

    /** Whether the system's screens cover the app now (touches and Back go to them). */
    val covering: Boolean get() = screens.isNotEmpty()

    fun start(scenario: ActivityScenario<MainActivity>) {
        this.scenario = scenario
        while (shadowOf(app).nextStartedActivity != null) Unit
        placeWidgets()
    }

    // ---- What the app hands to the system, each turn of the loop ----------------------------------------------------

    /** Picks up what the app asked of the system since the last turn: an activity to start, notification permission. */
    fun tick() {
        while (true) {
            val intent = shadowOf(app).nextStartedActivity ?: break
            runCatching { started(intent) }.onFailure { problem("opening $intent", it) }
        }
        activity()?.let { activity ->
            val asked = shadowOf(activity).lastRequestedPermission
            if (asked != null && asked !== permissionAsked) {
                permissionAsked = asked
                if (Manifest.permission.POST_NOTIFICATIONS in asked.requestedPermissions) show(Screen.PERMISSION)
            }
        }
        // The app gone (Back on its first screen): the home screen, as on a phone.
        if (!covering && activity() == null) show(Screen.HOME)
    }

    private var drawnFrom: Any? = null

    /**
     * Draws the screen showing again when what it shows changed: a widget the app drew anew, a notification posted or
     * taken away. Never while a finger is down on it, which would lose the touch.
     */
    fun refresh(fingerDown: Boolean) {
        if (!covering || fingerDown) return
        val from = source()
        if (from == drawnFrom) return
        runCatching { draw() }.onFailure { problem("system screen", it) }
    }

    private fun source(): Any? = when (screens.lastOrNull()) {
        Screen.HOME -> widgetsSent() to resizing
        Screen.SHADE -> visible().map { Triple(it.key, it.postTime, it.notification.`when`) } to expanded.toSet()
        else -> screens.lastOrNull()
    }

    private fun started(intent: Intent) {
        val ours = intent.component?.packageName == app.packageName || intent.`package` == app.packageName
        when {
            // The permission prompt, which the app's request shows (see [tick]).
            intent.action == "android.content.pm.action.REQUEST_PERMISSIONS" -> Unit
            intent.component?.className == MainActivity::class.java.name || (ours && intent.action == Intent.ACTION_VIEW) ->
                openApp(intent)
            intent.action == Intent.ACTION_CHOOSER -> {
                val inner = intent.getParcelableExtra(Intent.EXTRA_INTENT, Intent::class.java)
                shared = inner?.getStringExtra(Intent.EXTRA_TEXT).orEmpty()
                show(Screen.SHARE)
            }
            intent.action == Intent.ACTION_SEND -> { shared = intent.getStringExtra(Intent.EXTRA_TEXT).orEmpty(); show(Screen.SHARE) }
            intent.action == Settings.ACTION_APP_NOTIFICATION_SETTINGS -> show(Screen.NOTIFICATION_SETTINGS)
            intent.action == Settings.ACTION_CHANNEL_NOTIFICATION_SETTINGS -> {
                channelShown = intent.getStringExtra(Settings.EXTRA_CHANNEL_ID)
                show(Screen.CHANNEL_SETTINGS)
            }
            else -> {
                elsewhere = listOfNotNull(intent.action, intent.dataString).joinToString(" ")
                show(Screen.ELSEWHERE)
            }
        }
    }

    // ---- Moving between the app and the system's screens ------------------------------------------------------------

    /** The bar's Home button. */
    fun home() {
        screens.clear()
        show(Screen.HOME)
    }

    /** Back: the system's screen on top goes. False when the app shows, for the app to take it. */
    fun back(): Boolean {
        if (!covering) return false
        // A widget's sizes close first, as a launcher's menu does.
        if (resizing != null && screens.lastOrNull() == Screen.HOME) { resizing = null; draw(); return true }
        val top = screens.removeAt(screens.lastIndex)
        if (top == Screen.PERMISSION) answerPermission(false)
        if (screens.isEmpty() && (top == Screen.HOME || activity() == null)) screens += Screen.HOME
        if (screens.isEmpty()) openApp(null) else draw()
        return true
    }

    /** A drag down from the top edge of the screen: the shade. */
    fun pullShade() = show(Screen.SHADE)

    private fun show(screen: Screen) {
        screens.remove(screen)
        screens += screen
        when (screen) {
            // The shade is drawn over the app, which stays resumed, as on a phone.
            Screen.SHADE -> Unit
            // A dialog-like screen over the app (the permission prompt, the share sheet): the app pauses.
            Screen.PERMISSION, Screen.SHARE -> pauseApp()
            // Any other screen is another app's (the launcher, Mail, the system's settings): the app stops, and
            // resumes when it comes back (its onResume: notifications allowed meanwhile are posted then).
            else -> stopApp()
        }
        draw()
    }

    private fun draw() {
        val top = screens.lastOrNull()
        if (top == null) {
            if (shown) { windows.removeView(root); shown = false }
            drawnScreen = null
            return
        }
        // Where its list was scrolled to stays, as the screen is drawn again.
        val scrolled = (root.getChildAt(0) as? ViewGroup)?.let { firstScroll(it) }?.scrollY ?: 0
        val again = drawnScreen == top
        root.removeAllViews()
        drawnFrom = source()
        drawnScreen = top
        root.addView(
            when (top) {
                Screen.HOME -> homeScreen()
                Screen.SHADE -> shade()
                Screen.MAIL -> mail()
                Screen.BACKEND -> backend()
                Screen.NOTIFICATION_SETTINGS -> notificationSettings()
                Screen.CHANNEL_SETTINGS -> channelSettings()
                Screen.PERMISSION -> permissionPrompt()
                Screen.SHARE -> shareSheet()
                Screen.ELSEWHERE -> page("Another app", "The phone would open this outside Pooparazzi:\n\n$elsewhere")
            },
        )
        if (again && scrolled > 0) (root.getChildAt(0) as? ViewGroup)?.let { firstScroll(it) }?.let { v -> v.post { v.scrollTo(0, scrolled) } }
        if (!shown) {
            val params = WindowManager.LayoutParams(
                WindowManager.LayoutParams.MATCH_PARENT,
                WindowManager.LayoutParams.MATCH_PARENT,
                WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
                0,
                PixelFormat.OPAQUE,
            )
            windows.addView(root, params)
            shown = true
        }
    }

    private var drawnScreen: Screen? = null

    private fun firstScroll(view: View): ScrollView? = when (view) {
        is ScrollView -> view
        is ViewGroup -> (0 until view.childCount).firstNotNullOfOrNull { firstScroll(view.getChildAt(it)) }
        else -> null
    }

    /** The system's window, for the screenshot and the screen reader: it covers the app's while it shows. */
    val view: View get() = root

    private fun activity(): Activity? {
        var found: Activity? = null
        runCatching { scenario.onActivity { found = it } }
        return found?.takeUnless { it.isFinishing || it.isDestroyed }
    }

    private fun stopApp() {
        if (activity() != null) runCatching { moveApp(Lifecycle.State.CREATED) }.onFailure { problem("stopping the app", it) }
    }

    private fun pauseApp() {
        val activity = activity() ?: return
        if (activity is LifecycleOwner && activity.lifecycle.currentState.isAtLeast(Lifecycle.State.RESUMED)) {
            runCatching { moveApp(Lifecycle.State.STARTED) }.onFailure { problem("pausing the app", it) }
        }
    }

    /**
     * The app's activity to [state], as the system moves it. ActivityScenario follows the activity only while its intent
     * is the one it was launched with, and the app takes each new one as its own (`setIntent` in `onNewIntent`, after a
     * widget, a notification or a link): then the scenario would wait for ever for a move it no longer hears of (its
     * wait goes by the main looper's clock, which stands still while it waits on the main thread). So for the move the
     * activity has the scenario's intent again, and its own back after.
     */
    private fun moveApp(state: Lifecycle.State) = asLaunched { scenario.moveToState(state) }

    /** The app closed for good, at the end of an install: the same wait, for its activity to be destroyed. */
    fun closeApp() = asLaunched { scenario.close() }

    private fun asLaunched(move: () -> Unit) {
        val launched = ActivityScenario::class.java.getDeclaredField("startActivityIntent").apply { isAccessible = true }.get(scenario) as Intent
        val activity = activity()
        val own = activity?.intent
        if (activity != null && own != null && !own.filterEquals(launched)) activity.intent = launched
        try {
            move()
        } finally {
            if (activity != null && own != null) activity.intent = own
        }
    }

    /** The app in front again (its icon, a widget, a notification, a link), given [intent] as a new one when there is one. */
    private fun openApp(given: Intent?) {
        val intent = given?.let { Intent(it).setComponent(ComponentName(app, MainActivity::class.java)) }
        screens.clear()
        draw()
        if (activity() == null) {
            runCatching { scenario.close() }
            scenario = ActivityScenario.launch(intent ?: Intent(app, MainActivity::class.java).setAction(Intent.ACTION_MAIN))
            return
        }
        runCatching { moveApp(Lifecycle.State.RESUMED) }.onFailure { problem("resuming the app", it) }
        if (intent != null) {
            scenario.onActivity { InstrumentationRegistry.getInstrumentation().callActivityOnNewIntent(it, intent) }
        }
    }

    /** A link as the phone opens it: the app takes it (its App Links), as a tap on it in an email or a message does. */
    private fun openLink(link: String) {
        openApp(Intent(Intent.ACTION_VIEW, Uri.parse(link)).addCategory(Intent.CATEGORY_BROWSABLE).setPackage(app.packageName))
    }

    // ---- Notifications ----------------------------------------------------------------------------------------------

    private fun allowed(): Boolean =
        app.checkSelfPermission(Manifest.permission.POST_NOTIFICATIONS) == PackageManager.PERMISSION_GRANTED

    private fun setAllowed(allowed: Boolean) {
        if (allowed) shadowOf(app).grantPermissions(Manifest.permission.POST_NOTIFICATIONS)
        else shadowOf(app).denyPermissions(Manifest.permission.POST_NOTIFICATIONS)
        shadowOf(notifications).setNotificationsEnabled(allowed)
    }

    /** What the shade shows: what the app posted, as long as notifications are allowed and its kind is on. */
    private fun visible(): List<StatusBarNotification> = if (!allowed()) emptyList() else
        notifications.activeNotifications.filter { sbn ->
            val channel = sbn.notification.channelId?.let { notifications.getNotificationChannel(it) }
            channel == null || channel.importance != NotificationManager.IMPORTANCE_NONE
        }.sortedByDescending { it.postTime }

    private fun answerPermission(allow: Boolean) {
        val asked = permissionAsked ?: return
        setAllowed(allow)
        val results = IntArray(asked.requestedPermissions.size) { if (allow) PackageManager.PERMISSION_GRANTED else PackageManager.PERMISSION_DENIED }
        activity()?.let { it.onRequestPermissionsResult(asked.requestCode, asked.requestedPermissions, results) }
    }

    private fun permissionPrompt(): View = FrameLayout(app).apply {
        setBackgroundColor(Color.argb(150, 0, 0, 0))
        val dialog = column(SURFACE, padding = 24).apply {
            background = rounded(SURFACE, 28f)
            addView(text("🔔", 28f, center = true))
            addView(text("Allow Pooparazzi to send you notifications?", 22f, center = true, top = 16))
            addView(button("Allow", top = 24) { screens.remove(Screen.PERMISSION); answerPermission(true); afterPrompt() })
            addView(button("Don't allow", top = 8) { screens.remove(Screen.PERMISSION); answerPermission(false); afterPrompt() })
        }
        addView(dialog, FrameLayout.LayoutParams(dp(320), ViewGroup.LayoutParams.WRAP_CONTENT, Gravity.CENTER))
    }

    /** The prompt answered: the app, paused under it, resumes once nothing else covers it. */
    private fun afterPrompt() = if (screens.isEmpty()) openApp(null) else draw()

    private fun shade(): View {
        val list = column(SHADE_BACKGROUND, padding = 12)
        list.addView(text(DateFormat.getTimeInstance(DateFormat.SHORT).format(Date(phoneNow())), 40f, top = 24))
        val shown = visible()
        if (shown.isEmpty()) list.addView(text("No notifications", 16f, dim = true, top = 24))
        for (sbn in shown) list.addView(notificationCard(sbn))
        list.addView(button("Manage", top = 16) { show(Screen.NOTIFICATION_SETTINGS) })
        list.addView(text("Swipe a notification sideways to clear it. Back closes the shade.", 12f, dim = true, top = 12))
        return ScrollView(app).apply { setBackgroundColor(SHADE_BACKGROUND); addView(list) }
    }

    private val bitmapIcons = mutableMapOf<String, Icon>()

    /** [icon] drawn into a bitmap once (a resource icon by its drawable, never through ImageDecoder). */
    private fun asBitmap(icon: Icon): Icon {
        if (icon.type == Icon.TYPE_BITMAP || icon.type == Icon.TYPE_ADAPTIVE_BITMAP) return icon
        val key = if (icon.type == Icon.TYPE_RESOURCE) "${icon.resPackage}:${icon.resId}" else return icon
        if (icon.resPackage != app.packageName) return icon
        return bitmapIcons.getOrPut(key) {
            val drawable = app.resources.getDrawable(icon.resId, app.theme)
            val size = dp(48)
            val bitmap = android.graphics.Bitmap.createBitmap(size, size, android.graphics.Bitmap.Config.ARGB_8888)
            drawable.setBounds(0, 0, size, size)
            drawable.draw(android.graphics.Canvas(bitmap))
            Icon.createWithBitmap(bitmap)
        }
    }

    private fun notificationCard(sbn: StatusBarNotification): View {
        val key = sbn.key
        val open = key in expanded
        val n = sbn.notification
        val builder = Notification.Builder.recoverBuilder(app, n)
        // The icons as bitmaps: a resource icon is decoded with Robolectric's native ImageDecoder, which now and then
        // crashes the whole JVM (SIGSEGV in libc); a bitmap one is drawn as it is.
        n.smallIcon?.let { builder.setSmallIcon(asBitmap(it)) }
        n.getLargeIcon()?.let { builder.setLargeIcon(asBitmap(it)) }
        val content = (if (open) builder.createBigContentView() else builder.createContentView())
        val card = SwipeCard(app, dismissible = !sbn.isOngoing) {
            notifications.cancel(sbn.tag, sbn.id)
            n.deleteIntent?.let { runCatching { it.send() } }
            draw()
        }
        card.background = rounded(CARD, 24f)
        // As tall as the shade lets a notification be: its collapsed height, or at most the expanded one.
        val body = Capped(app, dp(if (open) 320 else 106))
        val view = content.apply(app, body)
        body.addView(view, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        view.setOnClickListener {
            n.contentIntent?.let { intent -> runCatching { intent.send() }.onFailure { problem("notification tap", it) } }
            if (n.flags and Notification.FLAG_AUTO_CANCEL != 0) notifications.cancel(sbn.tag, sbn.id)
            screens.remove(Screen.SHADE)
            draw()
        }
        // The template's own expand button opens and closes it, as in the shade.
        view.findViewById<View>(app.resources.getIdentifier("expand_button", "id", "android"))?.apply {
            isClickable = true
            contentDescription = if (open) "Collapse" else "Expand"
            setOnClickListener { if (open) expanded -= key else expanded += key; draw() }
        }
        card.addView(body, FrameLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT))
        return card.apply {
            layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin = dp(8) }
        }
    }

    private fun notificationSettings(): View {
        val list = column(BACKGROUND, padding = 16)
        list.addView(text("Pooparazzi", 28f, top = 24))
        list.addView(text("App notifications", 16f, dim = true))
        list.addView(switch("Allow notifications", allowed()) { setAllowed(it); draw() })
        list.addView(text("Categories", 14f, dim = true, top = 16))
        for (channel in notifications.notificationChannels.sortedBy { it.name.toString() }) {
            list.addView(switch(channel.name.toString(), allowed() && channel.importance != NotificationManager.IMPORTANCE_NONE, enabled = allowed()) { on ->
                setImportance(channel.id, on)
                draw()
            })
        }
        return ScrollView(app).apply { setBackgroundColor(BACKGROUND); addView(list) }
    }

    private fun channelSettings(): View {
        val channel = channelShown?.let { notifications.getNotificationChannel(it) } ?: return notificationSettings()
        val list = column(BACKGROUND, padding = 16)
        list.addView(text("Pooparazzi", 16f, dim = true, top = 24))
        list.addView(text(channel.name.toString(), 28f))
        channel.description?.let { list.addView(text(it.toString(), 14f, dim = true, top = 8)) }
        list.addView(switch("Show notifications", allowed() && channel.importance != NotificationManager.IMPORTANCE_NONE, enabled = allowed()) { on ->
            setImportance(channel.id, on)
            draw()
        })
        list.addView(button("All Pooparazzi notifications", top = 16) { show(Screen.NOTIFICATION_SETTINGS) })
        return list
    }

    /** A kind (channel) turned off or on, as the user may in the system's settings (the app itself may only lower it). */
    private fun setImportance(id: String, on: Boolean) {
        val channel = notifications.getNotificationChannel(id) ?: return
        val original = originalImportance.getOrPut(id) { channel.importance.takeIf { it != NotificationManager.IMPORTANCE_NONE } ?: NotificationManager.IMPORTANCE_LOW }
        // The system's own record of the channel, as its settings change it (the app can only lower it).
        channel.importance = if (on) original else NotificationManager.IMPORTANCE_NONE
        if (!on) notifications.activeNotifications.filter { it.notification.channelId == id }.forEach { notifications.cancel(it.tag, it.id) }
    }

    private val originalImportance = mutableMapOf<String, Int>()

    // ---- The home screen and its widgets ----------------------------------------------------------------------------

    /** A widget on the home screen, by the picker's name for it, at its size in dp, with the sizes it can be resized to. */
    private class Placed(val id: Int, val name: String, val receiver: ComponentName, var size: DpSize, val sizes: List<DpSize>)

    private val placed = mutableListOf<Placed>()
    private var resizing: Placed? = null

    /**
     * Places the app's three widgets as a launcher does: bound to new ids, told their size (the widget options), and
     * asked for their content (the APPWIDGET_UPDATE broadcast to their own provider). From then on the app sends them
     * whatever it draws, and the home screen shows what it last sent. The phone's job scheduler runs the work the app
     * hands it (a redraw when a receipt goes) once it is due ([runDue]).
     */
    private fun placeWidgets() {
        // Fresh for each install: WorkManager is one per process, and the last install's would run this one's work (the
        // widgets' drawing, Glance's sessions) for an app that is gone.
        // Its clock is the phone's, as the alarms' is ([runDue]): on the step clock a job then comes due with the steps
        // (a receipt's redraw ten seconds on), not by real time before the app's own clock has reached it.
        WorkManagerTestInitHelper.initializeTestWorkManager(
            app,
            Configuration.Builder().setExecutor(Executors.newCachedThreadPool()).setClock { phoneNow() }.build(),
        )
        val picker = app.packageManager.queryBroadcastReceivers(Intent(AppWidgetManager.ACTION_APPWIDGET_UPDATE).setPackage(app.packageName), 0)
            .associate { it.loadLabel(app.packageManager).toString() to ComponentName(it.activityInfo.packageName, it.activityInfo.name) }
        fun place(receiver: Class<*>, size: DpSize, sizes: List<DpSize>) {
            val component = ComponentName(app, receiver)
            val name = picker.entries.firstOrNull { it.value == component }?.key ?: receiver.simpleName
            // Its size as its provider info gives it too (a widget of a single size draws at that one).
            val info = AppWidgetProviderInfo().apply {
                provider = component
                minWidth = dp(size.width.value)
                minHeight = dp(size.height.value)
            }
            val launcher = shadowOf(AppWidgetManager.getInstance(app))
            launcher.addInstalledProvider(info)
            val id = 100 + placed.size
            launcher.addBoundWidget(id, info)
            placed += Placed(id, name, component, size, sizes)
            resize(placed.last(), size)
        }
        place(
            LogWidgetReceiver::class.java, DpSize(358.dp, 208.dp),
            listOf(DpSize(358.dp, 208.dp), DpSize(320.dp, 180.dp), DpSize(320.dp, 130.dp), DpSize(240.dp, 180.dp), DpSize(240.dp, 130.dp), DpSize(120.dp, 100.dp)),
        )
        place(
            QuickWidgetReceiver::class.java, DpSize(260.dp, 100.dp),
            listOf(DpSize(260.dp, 100.dp), DpSize(220.dp, 100.dp), DpSize(180.dp, 100.dp), DpSize(110.dp, 100.dp)),
        )
        place(CoverWidgetReceiver::class.java, DpSize(352.dp, 339.dp), listOf(DpSize(352.dp, 339.dp)))
    }

    /** The widget at a new size, as a launcher tells the app (its options), and asked to draw itself again. */
    private fun resize(p: Placed, size: DpSize) {
        p.size = size
        val (w, h) = size.width.value.toInt() to size.height.value.toInt()
        AppWidgetManager.getInstance(app).updateAppWidgetOptions(
            p.id,
            Bundle().apply {
                putInt(AppWidgetManager.OPTION_APPWIDGET_MIN_WIDTH, w)
                putInt(AppWidgetManager.OPTION_APPWIDGET_MAX_WIDTH, w)
                putInt(AppWidgetManager.OPTION_APPWIDGET_MIN_HEIGHT, h)
                putInt(AppWidgetManager.OPTION_APPWIDGET_MAX_HEIGHT, h)
                putParcelableArrayList(AppWidgetManager.OPTION_APPWIDGET_SIZES, arrayListOf(SizeF(w.toFloat(), h.toFloat())))
            },
        )
        deliverTo(p.receiver, Intent(AppWidgetManager.ACTION_APPWIDGET_UPDATE).setComponent(p.receiver).putExtra(AppWidgetManager.EXTRA_APPWIDGET_IDS, intArrayOf(p.id)))
    }

    /**
     * The system's broadcast to one widget provider (a phone sends a widget's update to its own provider only;
     * Robolectric would hand an explicit APPWIDGET_UPDATE to every widget provider of the app).
     */
    private fun deliverTo(receiver: ComponentName, intent: Intent) {
        val instance = Class.forName(receiver.className).getDeclaredConstructor().newInstance() as BroadcastReceiver
        val result = Class.forName("org.robolectric.shadows.ShadowBroadcastPendingResult")
            .getDeclaredMethod("create", Int::class.java, String::class.java, Bundle::class.java, Boolean::class.java)
            .apply { isAccessible = true }.invoke(null, 0, null, null, false)
        BroadcastReceiver::class.java.getDeclaredMethod("setPendingResult", BroadcastReceiver.PendingResult::class.java)
            .apply { isAccessible = true }.invoke(instance, result)
        instance.onReceive(app, intent)
    }

    /** What the app last sent the home screen for [p], the layout for its size picked as a launcher picks it. */
    private fun remoteViews(p: Placed): RemoteViews? {
        val launcher = shadowOf(AppWidgetManager.getInstance(app))
        val infos = launcher.javaClass.getDeclaredField("widgetInfos").apply { isAccessible = true }.get(launcher) as Map<*, *>
        val info = infos[p.id] ?: return null
        val views = info.javaClass.getDeclaredField("lastRemoteViews").apply { isAccessible = true }.get(info) as RemoteViews? ?: return null
        return RemoteViews::class.java.getDeclaredMethod("getRemoteViewsToApply", android.content.Context::class.java, SizeF::class.java)
            .apply { isAccessible = true }.invoke(views, app, SizeF(p.size.width.value, p.size.height.value)) as RemoteViews
    }

    /** A fingerprint of what the widgets show, so the home screen is drawn again only when the app sent something new. */
    private fun widgetsSent(): List<Any?> {
        val launcher = shadowOf(AppWidgetManager.getInstance(app))
        val infos = launcher.javaClass.getDeclaredField("widgetInfos").apply { isAccessible = true }.get(launcher) as Map<*, *>
        return placed.map { p -> infos[p.id]?.let { info -> info.javaClass.getDeclaredField("lastRemoteViews").apply { isAccessible = true }.get(info) }?.let(System::identityHashCode) to p.size }
    }

    private fun widgetView(p: Placed): View {
        val frame = LongPressFrame(app) { resizing = p; draw() }
        val views = remoteViews(p)
        val content = views?.apply(app, frame) ?: text("(the app has not drawn the ${p.name} yet)", 14f)
        frame.addView(content, FrameLayout.LayoutParams(dp(p.size.width.value), dp(p.size.height.value)))
        return frame
    }

    /**
     * Runs what the app left to the phone and has come due: its alarms whose time has come (the widgets' minute tick),
     * and the scheduled work whose delay is over (a receipt that goes after ten seconds).
     */
    private var lastDue = 0L
    private var lastMinute = -1L

    fun runDue(force: Boolean = false) {
        val real = System.currentTimeMillis()
        if (!force && real - lastDue < 500) return
        lastDue = real
        val now = phoneNow()
        fireDueAlarms(app, now, problem)
        // The system's minute broadcast, as a phone sends it at each minute of its clock while the screen is on: the
        // app redraws its widgets on it (SystemSurfaces.followMinutes).
        val minute = now.floorDiv(60_000L)
        if (minute != lastMinute) {
            lastMinute = minute
            runCatching { app.sendBroadcast(Intent(Intent.ACTION_TIME_TICK)) }.onFailure { problem("the minute broadcast", it) }
        }
        val driver = WorkManagerTestInitHelper.getTestDriver(app) ?: return
        runCatching {
            WorkManager.getInstance(app).getWorkInfos(WorkQuery.fromStates(WorkInfo.State.ENQUEUED)).get()
                .filter { it.nextScheduleTimeMillis <= now }
                .forEach { driver.setInitialDelayMet(it.id) }
        }.onFailure { problem("the job scheduler", it) }
    }

    /** The widget's name as the widget picker lists it, and its size, over it on the home screen. */
    private fun widgetLabel(p: Placed) =
        text("${p.name} widget · ${p.size.width.value.toInt()} × ${p.size.height.value.toInt()}", 12f, dim = true, top = 16)

    private fun homeScreen(): View {
        val list = column(WALLPAPER, padding = 16)
        list.addView(text(DateFormat.getTimeInstance(DateFormat.SHORT).format(Date(phoneNow())), 14f, top = 4))
        for (p in placed.filter { it.receiver.className != CoverWidgetReceiver::class.java.name }) {
            list.addView(widgetLabel(p))
            list.addView(runCatching { widgetView(p) }.getOrElse { problem("widget ${p.name}", it); text("(${p.name} could not be drawn)", 14f) },
                LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin = dp(4); gravity = Gravity.CENTER_HORIZONTAL })
        }
        val icons = LinearLayout(app).apply { orientation = LinearLayout.HORIZONTAL; gravity = Gravity.CENTER }
        icons.addView(icon("💩", "Pooparazzi") { openApp(Intent(app, MainActivity::class.java).setAction(Intent.ACTION_MAIN).addCategory(Intent.CATEGORY_LAUNCHER)) })
        icons.addView(icon("✉️", "Mail") { show(Screen.MAIL) })
        if (System.getProperty("live.backup") == "on") icons.addView(icon("🗄️", "Backend") { show(Screen.BACKEND) })
        icons.addView(icon("⚙️", "Settings") { show(Screen.NOTIFICATION_SETTINGS) })
        list.addView(icons, LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin = dp(24) })
        placed.firstOrNull { it.receiver.className == CoverWidgetReceiver::class.java.name }?.let { p ->
            list.addView(widgetLabel(p))
            list.addView(runCatching { widgetView(p) }.getOrElse { problem("widget ${p.name}", it); text("(cover widget could not be drawn)", 14f) },
                LinearLayout.LayoutParams(ViewGroup.LayoutParams.WRAP_CONTENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin = dp(8); gravity = Gravity.CENTER_HORIZONTAL })
        }
        list.addView(text("Long-press a widget (in the window, a right-click) to resize it.", 12f, dim = true, top = 12))
        val home = FrameLayout(app)
        home.addView(ScrollView(app).apply {
            setBackgroundColor(WALLPAPER)
            addView(list)
            // Under the resize menu, the home screen is not read.
            if (resizing != null) importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO_HIDE_DESCENDANTS
        })
        resizing?.let { p -> home.addView(resizeMenu(p)) }
        return home
    }

    private fun resizeMenu(p: Placed): View = FrameLayout(app).apply {
        setBackgroundColor(Color.argb(150, 0, 0, 0))
        isClickable = true
        setOnClickListener { resizing = null; draw() }
        val menu = column(SURFACE, padding = 16).apply { background = rounded(SURFACE, 24f) }
        menu.addView(text("Resize the ${p.name}", 18f))
        for (size in p.sizes) {
            val label = "${size.width.value.toInt()} × ${size.height.value.toInt()}" + if (size == p.size) "  ✓" else ""
            menu.addView(button(label, top = 8) { resizing = null; resize(p, size); draw() })
        }
        addView(menu, FrameLayout.LayoutParams(dp(300), ViewGroup.LayoutParams.WRAP_CONTENT, Gravity.CENTER))
    }

    // ---- Mail and sharing -------------------------------------------------------------------------------------------

    private fun mail(): View {
        val list = column(BACKGROUND, padding = 16)
        list.addView(text("Mail", 28f, top = 24))
        val emails = runCatching { emails() }.getOrElse { problem("mail", it); emptyList() }
        val messages = sharedMessages()
        if (emails.isEmpty() && messages.isEmpty()) list.addView(text("No mail.", 16f, dim = true, top = 16))
        for (email in emails.reversed()) {
            list.addView(card("To ${email.to} · ${email.subject}", "Tap the link: ${email.link.take(60)}…") {
                val target = runCatching { followRedirect(email.link) }.getOrElse { problem("the email's link", it); null }
                if (target != null) openLink(target)
            })
        }
        for (message in messages.reversed()) {
            list.addView(card("Message shared from this phone", message) {
                Regex("https?://\\S+").find(message)?.value?.let(::openLink)
            })
        }
        list.addView(text("The sign-in emails Firebase's Authentication emulator sent, and what was shared from this phone (an invite sent to someone). Tapping one opens its link on this phone.", 12f, dim = true, top = 16))
        if (System.getProperty("live.backup") == "on") {
            list.addView(text("Another phone", 18f, top = 24))
            val address = field("parent@example.com")
            list.addView(address)
            list.addView(button("Ask for a sign-in link there", top = 8) {
                runCatching { askFromAnotherPhone(address.text.toString().trim()) }.onFailure { problem("another phone's link", it) }
                draw()
            })
            list.addView(text("Sends the sign-in email the app on another phone would ask for (the same request, to the emulator), without this phone knowing of it. Tap the address and type another to replace it.", 12f, dim = true, top = 8))
        }
        list.addView(text("A link", 18f, top = 24))
        // Empty, with the scheme only as a hint: a link typed whole would otherwise read "https://https://…".
        val url = field("").apply { hint = "https://…"; setHintTextColor(Color.GRAY) }
        list.addView(url)
        list.addView(button("Open it on this phone", top = 8) { openLink(url.text.toString().trim()) })
        list.addView(text("Opens any link typed here, as tapping it in a message would: tap the field and type the whole link, https:// included.", 12f, dim = true, top = 8))
        return ScrollView(app).apply { setBackgroundColor(BACKGROUND); addView(list) }
    }

    /**
     * The backup's backend as its owner sees it in the Firebase console: the accounts in Authentication and every
     * document in Firestore (docs/BACKEND.md › The model), read from the emulators past their rules.
     */
    private fun backend(): View {
        val list = column(BACKGROUND, padding = 16)
        list.addView(text("Backend", 28f, top = 24))
        runCatching {
            list.addView(text("Authentication › Users", 18f, top = 16))
            val accounts = JSONObject(http("POST", "http://$AUTH/identitytoolkit.googleapis.com/v1/projects/$PROJECT/accounts:query", body = "{}").second)
                .optJSONArray("userInfo")
            if (accounts == null || accounts.length() == 0) list.addView(text("No users.", 14f, dim = true, top = 4))
            else for (i in 0 until accounts.length()) accounts.getJSONObject(i).let {
                list.addView(text("${it.optString("email")} · ${it.optString("localId")}", 14f, top = 4))
            }
            list.addView(text("Firestore", 18f, top = 16))
            val shown = documents("users") + documents("families")
            if (shown.isEmpty()) list.addView(text("No documents.", 14f, dim = true, top = 4))
            for ((path, fields) in shown) {
                list.addView(text(path, 14f, top = 8))
                list.addView(text(fields.ifEmpty { "(no fields)" }, 12f, dim = true, top = 2))
            }
        }.onFailure { problem("the backend", it); list.addView(text("The emulators don't answer.", 14f, dim = true, top = 8)) }
        list.addView(text("The backup's backend on the Firebase emulators: what its owner would see in the console. It shows what is there when it opens; open it again to see it now.", 12f, dim = true, top = 16))
        return ScrollView(app).apply { setBackgroundColor(BACKGROUND); addView(list) }
    }

    /** Every document under [collection] and under its documents' collections, as path and fields. */
    private fun documents(collection: String): List<Pair<String, String>> {
        val base = "http://$FIRESTORE/v1/projects/$PROJECT/databases/(default)/documents"
        val docs = JSONObject(http("GET", "$base/$collection?pageSize=300").second).optJSONArray("documents") ?: return emptyList()
        return (0 until docs.length()).flatMap { i ->
            val doc = docs.getJSONObject(i)
            val path = doc.getString("name").substringAfter("/documents/")
            val fields = doc.optJSONObject("fields")?.let { f -> f.keys().asSequence().joinToString("\n") { "$it: ${value(f.getJSONObject(it))}" } }.orEmpty()
            val subs = JSONObject(http("POST", "$base/$path:listCollectionIds", body = "{}").second).optJSONArray("collectionIds")
            listOf(path to fields) + (0 until (subs?.length() ?: 0)).flatMap { documents("$path/${subs!!.getString(it)}") }
        }
    }

    private fun value(v: JSONObject): String = when {
        v.has("stringValue") -> "\"${v.getString("stringValue").let { if (it.length > 120) it.take(120) + "…" else it }}\""
        v.has("timestampValue") -> v.getString("timestampValue")
        v.has("integerValue") -> v.getString("integerValue")
        v.has("doubleValue") -> v.get("doubleValue").toString()
        v.has("booleanValue") -> v.get("booleanValue").toString()
        v.has("nullValue") -> "null"
        v.has("mapValue") -> v.getJSONObject("mapValue").optJSONObject("fields")?.let { f -> f.keys().asSequence().joinToString(", ", "{", "}") { "$it: ${value(f.getJSONObject(it))}" } } ?: "{}"
        else -> v.toString()
    }

    private class Email(val to: String, val subject: String, val link: String)

    /**
     * Every email this install's Mail has had, oldest first. The emulator forgets a sign-in email once its link is
     * used; a mailbox keeps it, so its link can be opened again (and the app shown a used one).
     */
    private val inbox = LinkedHashMap<String, Email>()

    private fun emails(): List<Email> {
        if (System.getProperty("live.backup") != "on") return emptyList()
        val body = http("GET", "http://$AUTH/emulator/v1/projects/$PROJECT/oobCodes").second
        val codes = JSONObject(body).getJSONArray("oobCodes")
        for (code in (0 until codes.length()).map { codes.getJSONObject(it) }) {
            val subject = when (code.optString("requestType")) {
                "EMAIL_SIGNIN" -> "Sign in to Pooparazzi"
                else -> code.optString("requestType").lowercase().replace('_', ' ')
            }
            val link = code.getString("oobLink")
            inbox.getOrPut(link) { Email(code.optString("email"), subject, link) }
        }
        return inbox.values.toList()
    }

    /** A one-line text field holding [initial], its cursor at the end. */
    private fun field(initial: String) = EditText(app).apply {
        setText(initial)
        setSingleLine()
        setTextColor(Color.WHITE)
        setSelection(initial.length)
        // Typing replaces what it holds, as a field that comes filled in does on a phone.
        setSelectAllOnFocus(true)
        inputType = android.text.InputType.TYPE_CLASS_TEXT or android.text.InputType.TYPE_TEXT_VARIATION_URI
    }

    /** The sign-in email the app asks for on another phone: Identity Toolkit's sendOobCode, with the app's link settings. */
    private fun askFromAnotherPhone(email: String) {
        val domain = checkNotNull(AppAccounts.accounts.hostingDomain) { "the app has no hosting domain" }
        val request = JSONObject()
            .put("requestType", "EMAIL_SIGNIN").put("email", email)
            .put("continueUrl", "https://$domain/signin").put("canHandleCodeInApp", true)
            .put("androidPackageName", app.packageName).put("androidInstallApp", true).put("linkDomain", domain)
        val (status, body) = http("POST", "http://$AUTH/identitytoolkit.googleapis.com/v1/accounts:sendOobCode?key=fake", body = request.toString())
        check(status < 400) { "sendOobCode answered $status: $body" }
    }

    private fun followRedirect(link: String): String {
        val (status, _, location) = http("GET", link, follow = false)
        check(status in 300..399 && location != null) { "the link did not redirect ($status)" }
        return location
    }

    private fun sharedMessages(): List<String> =
        File(dir, "shared.txt").takeIf { it.exists() }?.readLines()?.filter { it.isNotBlank() }?.map { it.replace("\\n", "\n") }.orEmpty()

    private fun shareSheet(): View {
        val list = column(SURFACE, padding = 16)
        list.addView(text("Share", 22f, top = 24))
        list.addView(text(shared, 14f, top = 12))
        list.addView(button("Send by Mail", top = 24) {
            File(dir, "shared.txt").appendText(shared.replace("\n", "\\n") + "\n")
            screens.remove(Screen.SHARE)
            if (screens.isEmpty()) openApp(null) else draw()
        })
        list.addView(text("Sent messages show in the Mail app on the home screen, where the person it was sent to opens them on their phone (this one, signed in as them).", 12f, dim = true, top = 12))
        return ScrollView(app).apply { setBackgroundColor(SURFACE); addView(list) }
    }

    // ---- Views ------------------------------------------------------------------------------------------------------

    private fun dp(value: Float): Int = (value * density).toInt()
    private fun dp(value: Int): Int = dp(value.toFloat())

    private fun column(color: Int, padding: Int) = LinearLayout(app).apply {
        orientation = LinearLayout.VERTICAL
        setBackgroundColor(color)
        setPadding(dp(padding), dp(padding), dp(padding), dp(padding))
    }

    private fun text(value: String, size: Float, dim: Boolean = false, center: Boolean = false, top: Int = 0) = TextView(app).apply {
        text = value
        setTextSize(TypedValue.COMPLEX_UNIT_SP, size)
        setTextColor(if (dim) DIM else TEXT)
        if (center) gravity = Gravity.CENTER_HORIZONTAL
        layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin = dp(top) }
    }

    private fun button(label: String, top: Int = 0, onClick: () -> Unit) = TextView(app).apply {
        text = label
        setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f)
        setTextColor(ACCENT_TEXT)
        typeface = Typeface.DEFAULT_BOLD
        gravity = Gravity.CENTER
        background = rounded(ACCENT, 24f)
        setPadding(dp(16), dp(12), dp(16), dp(12))
        isClickable = true
        setOnClickListener { onClick() }
        layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin = dp(top) }
    }

    private fun switch(label: String, on: Boolean, enabled: Boolean = true, onChange: (Boolean) -> Unit) = TextView(app).apply {
        text = label + "\n" + if (on) "On" else "Off"
        setTextSize(TypedValue.COMPLEX_UNIT_SP, 16f)
        setTextColor(if (enabled) TEXT else DIM)
        setPadding(dp(4), dp(14), dp(4), dp(14))
        contentDescription = "$label, " + (if (on) "on" else "off") + if (enabled) "" else ", disabled"
        isClickable = enabled
        if (enabled) setOnClickListener { onChange(!on) }
        setCompoundDrawablesRelativeWithIntrinsicBounds(null, null, rounded(if (on) ACCENT else CARD, 16f).apply { setSize(dp(52), dp(32)) }, null)
        layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin = dp(8) }
    }

    private fun card(title: String, body: String, onClick: () -> Unit) = column(CARD, padding = 16).apply {
        background = rounded(CARD, 20f)
        addView(text(title, 16f))
        addView(text(body, 13f, dim = true, top = 4))
        isClickable = true
        setOnClickListener { onClick() }
        layoutParams = LinearLayout.LayoutParams(ViewGroup.LayoutParams.MATCH_PARENT, ViewGroup.LayoutParams.WRAP_CONTENT).apply { topMargin = dp(12) }
    }

    private fun icon(glyph: String, label: String, onClick: () -> Unit) = LinearLayout(app).apply {
        orientation = LinearLayout.VERTICAL
        gravity = Gravity.CENTER_HORIZONTAL
        setPadding(dp(12), dp(4), dp(12), dp(4))
        addView(TextView(app).apply { text = glyph; setTextSize(TypedValue.COMPLEX_UNIT_SP, 36f); gravity = Gravity.CENTER; importantForAccessibility = View.IMPORTANT_FOR_ACCESSIBILITY_NO })
        addView(TextView(app).apply { text = label; setTextSize(TypedValue.COMPLEX_UNIT_SP, 13f); setTextColor(TEXT); gravity = Gravity.CENTER })
        contentDescription = label
        isClickable = true
        setOnClickListener { onClick() }
    }

    private fun page(title: String, body: String): View = column(BACKGROUND, padding = 16).apply {
        addView(text(title, 28f, top = 24))
        addView(text(body, 15f, top = 12))
        addView(text("Back returns to Pooparazzi.", 12f, dim = true, top = 16))
    }

    private fun rounded(color: Int, radius: Float) = GradientDrawable().apply { setColor(color); cornerRadius = radius * density }

    /** A notification in the shade: a sideways swipe clears it, unless the app made it one that can't be swiped away. */
    private class SwipeCard(context: android.content.Context, private val dismissible: Boolean, private val dismiss: () -> Unit) : FrameLayout(context) {
        private var startX = 0f
        private var swiping = false

        override fun onInterceptTouchEvent(event: MotionEvent): Boolean {
            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN -> { startX = event.rawX; swiping = false }
                MotionEvent.ACTION_MOVE -> if (kotlin.math.abs(event.rawX - startX) > 24 * resources.displayMetrics.density) swiping = true
            }
            return swiping
        }

        override fun onTouchEvent(event: MotionEvent): Boolean {
            when (event.actionMasked) {
                MotionEvent.ACTION_MOVE -> translationX = if (dismissible) event.rawX - startX else (event.rawX - startX) / 6
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> {
                    val far = kotlin.math.abs(event.rawX - startX) > width / 3
                    translationX = 0f
                    if (dismissible && far) dismiss()
                }
            }
            return true
        }
    }

    /** A notification's place in the shade: never taller than [max]. */
    private class Capped(context: android.content.Context, private val max: Int) : FrameLayout(context) {
        override fun onMeasure(widthMeasureSpec: Int, heightMeasureSpec: Int) {
            super.onMeasure(widthMeasureSpec, MeasureSpec.makeMeasureSpec(max, MeasureSpec.AT_MOST))
        }
    }

    /** A widget on the home screen: a long press (half a second, still) opens its sizes, as a launcher's does. */
    private class LongPressFrame(context: android.content.Context, private val onLongPress: () -> Unit) : FrameLayout(context) {
        private var downAt = 0L
        private var downX = 0f
        private var downY = 0f
        private var pressing = false
        /** The long press fired: the rest of this touch is the launcher's, and the widget's own press is cancelled. */
        private var fired = false
        private val longPress = Runnable { if (pressing) { pressing = false; fired = true; onLongPress() } }

        override fun onInterceptTouchEvent(event: MotionEvent): Boolean {
            when (event.actionMasked) {
                MotionEvent.ACTION_DOWN -> { downAt = event.eventTime; downX = event.x; downY = event.y; pressing = true; fired = false; postDelayed(longPress, 500) }
                MotionEvent.ACTION_MOVE -> if (kotlin.math.hypot(event.x - downX, event.y - downY) > 16 * resources.displayMetrics.density) { pressing = false; removeCallbacks(longPress) }
                MotionEvent.ACTION_UP, MotionEvent.ACTION_CANCEL -> { pressing = false; removeCallbacks(longPress) }
            }
            // After a long press the finger's lift must not tap the widget (it would open the app over the sizes).
            return fired
        }

        override fun onTouchEvent(event: MotionEvent): Boolean = fired
    }

    companion object {
        const val PROJECT = "demo-pooparazzi"
        const val AUTH = "127.0.0.1:9099"
        const val FIRESTORE = "127.0.0.1:8080"

        private val BACKGROUND = Color.rgb(0x14, 0x13, 0x18)
        private val SHADE_BACKGROUND = Color.rgb(0x10, 0x10, 0x14)
        private val WALLPAPER = Color.rgb(0x1E, 0x2A, 0x3A)
        private val SURFACE = Color.rgb(0x2B, 0x29, 0x30)
        private val CARD = Color.rgb(0x2E, 0x2C, 0x34)
        private val TEXT = Color.rgb(0xE6, 0xE1, 0xE5)
        private val DIM = Color.rgb(0xB0, 0xAA, 0xB4)
        private val ACCENT = Color.rgb(0xD0, 0xBC, 0xFF)
        private val ACCENT_TEXT = Color.rgb(0x38, 0x1E, 0x72)

        /** A request to the Firebase emulators: its status, its body and where it redirects. */
        fun http(method: String, url: String, follow: Boolean = true, body: String? = null): Triple<Int, String, String?> {
            val connection = URL(url).openConnection(java.net.Proxy.NO_PROXY) as HttpURLConnection
            connection.requestMethod = method
            connection.instanceFollowRedirects = follow
            connection.setRequestProperty("Authorization", "Bearer owner")
            if (body != null) {
                connection.doOutput = true
                connection.setRequestProperty("Content-Type", "application/json")
                connection.outputStream.use { it.write(body.toByteArray()) }
            }
            return try {
                val status = connection.responseCode
                val body = (if (status < 400) connection.inputStream else connection.errorStream)?.bufferedReader()?.readText().orEmpty()
                Triple(status, body, connection.getHeaderField("Location"))
            } finally {
                connection.disconnect()
            }
        }

        /** Every account and every document in the emulators gone: a backend as on its first day. */
        fun clearBackend() {
            http("DELETE", "http://$AUTH/emulator/v1/projects/$PROJECT/accounts")
            http("DELETE", "http://$FIRESTORE/emulator/v1/projects/$PROJECT/databases/(default)/documents")
        }
    }
}

/** The phone's time: the app's own clock (it stands still on the step clock), else the wall clock. */
private fun phoneNow(): Long = com.ffmathy.pooparazzi.core.data.ClockOverride.instance?.now() ?: System.currentTimeMillis()

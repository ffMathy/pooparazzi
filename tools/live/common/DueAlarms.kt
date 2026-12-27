package com.ffmathy.pooparazzi.live

import android.app.AlarmManager
import android.app.Application
import android.os.SystemClock
import org.robolectric.Shadows.shadowOf

/**
 * Fires the app's alarms whose time has come, as the system would; [now] is the device's wall time (the app's own clock
 * on a live device), which the app's RTC alarms are set by. The others go by the device's elapsed time.
 */
fun fireDueAlarms(app: Application, now: Long, problem: (String, Throwable) -> Unit) {
    val alarms = shadowOf(app.getSystemService(AlarmManager::class.java))
    val elapsed = SystemClock.elapsedRealtime()
    alarms.scheduledAlarms
        .filter { alarm ->
            val rtc = alarm.type == AlarmManager.RTC || alarm.type == AlarmManager.RTC_WAKEUP
            alarm.triggerAtMs <= if (rtc) now else elapsed
        }
        .forEach { runCatching { alarms.fireAlarm(it) }.onFailure { e -> problem("an alarm", e) } }
}

package app.expressiveclock.overlay

import android.content.Context
import app.expressiveclock.data.ClockSettings

/**
 * OverlayManager: Dynamic Island floating system overlay is disabled in this build.
 * Methods are maintained as safe no-ops to preserve architecture compatibility.
 */
object OverlayManager {
    fun init(context: Context) {}
    fun onAccessibilityServiceConnected(service: OverlayAccessibilityService) {}
    fun onAccessibilityServiceDisconnected() {}
    fun onForegroundWindowChanged() {}
    fun onClockActivityForegrounded() {}
    fun onAppForegroundChanged(inForeground: Boolean) {}
    fun syncOverlayState() {}
    fun hideImmediatelyForAppForeground() {}
    fun showCalibrationPreview(context: Context, settings: ClockSettings) {}
    fun updateCalibrationPreview(settings: ClockSettings) {}
    fun hideCalibrationPreview() {}
}

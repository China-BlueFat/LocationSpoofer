package com.vincenthzr.locationspoofer

import android.app.Activity
import android.os.Build
import android.view.WindowManager

/**
 * 解除地图渲染的 60Hz 刷新率上限。
 *
 * 高刷屏设备默认可能仍以 60Hz 呈现应用窗口，这里主动把当前窗口切换到
 * 设备支持的最高刷新率模式，让内嵌地图（高德 / 百度 / Google）可以跟随
 * 屏幕刷新率渲染。不支持高刷的设备会自动回退到系统默认行为。
 */
internal object MapFrameRate {
    fun unlock(activity: Activity) {
        if (Build.VERSION.SDK_INT < Build.VERSION_CODES.M) return

        val windowManager = activity.getSystemService(WindowManager::class.java) ?: return
        val display = windowManager.defaultDisplay
        val preferredMode = display.supportedModes.maxByOrNull { it.refreshRate } ?: return

        val params = activity.window.attributes
        if (params.preferredDisplayModeId == preferredMode.modeId &&
            params.preferredRefreshRate == preferredMode.refreshRate
        ) {
            return
        }
        params.preferredDisplayModeId = preferredMode.modeId
        params.preferredRefreshRate = preferredMode.refreshRate
        activity.window.attributes = params
    }
}

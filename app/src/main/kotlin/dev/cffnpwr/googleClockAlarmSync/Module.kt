package dev.cffnpwr.googleClockAlarmSync

import android.util.Log
import io.github.libxposed.api.XposedModule
import io.github.libxposed.api.XposedModuleInterface.PackageReadyParam

private const val TAG = "GoogleClockAlarmSync"

// R8による難読化後のクラス名・メソッド名
private const val ALARM_SYNC_CLASS_NAME = "lum"
private const val UI_AVAILABILITY_METHOD_NAME = "r"
private const val SERVICE_AVAILABILITY_METHOD_NAME = "s"

class Module : XposedModule() {
    override fun onPackageReady(param: PackageReadyParam) {
        runCatching {
            val alarmSyncClass = param.classLoader.loadClass(ALARM_SYNC_CLASS_NAME)
            hook(alarmSyncClass.getDeclaredMethod(UI_AVAILABILITY_METHOD_NAME)).intercept { true }
            hook(alarmSyncClass.getDeclaredMethod(SERVICE_AVAILABILITY_METHOD_NAME)).intercept { true }
        }.onFailure { e ->
            log(Log.ERROR, TAG, "Failed to hook alarm sync availability methods in ${param.packageName}", e)
        }
    }
}

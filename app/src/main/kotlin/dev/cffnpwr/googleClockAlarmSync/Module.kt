package dev.cffnpwr.googleClockAlarmSync

import android.util.Log
import io.github.libxposed.api.XposedModule
import io.github.libxposed.api.XposedModuleInterface.PackageReadyParam

class Module : XposedModule() {
    override fun onPackageReady(param: PackageReadyParam) {
        log(Log.INFO, TAG, "Hello, ${param.packageName}!")
    }

    private companion object {
        const val TAG = "GoogleClockAlarmSync"
    }
}

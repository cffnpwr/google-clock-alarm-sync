plugins {
    alias(libs.plugins.android.application)
}

val moduleVersionName = "0.1.0"

// gitの実行に失敗した場合と、終了ステータスが0以外の場合はnullを返す
fun git(vararg args: String): String? =
    runCatching {
        val exec =
            providers.exec {
                commandLine("git", *args)
                isIgnoreExitValue = true
            }
        exec.standardOutput.asText
            .get()
            .trim()
            .takeIf { exec.result.get().exitValue == 0 }
    }.getOrNull()

// コミットハッシュの短縮形。未コミットの変更がある場合は末尾に"-dirty"を付加する
// コミットハッシュを取得できない場合は"unknown"
val revision =
    git("rev-parse", "--short", "HEAD")?.let { hash ->
        if (git("status", "--porcelain").isNullOrEmpty()) hash else "$hash-dirty"
    } ?: "unknown"

base {
    // -Preleaseを指定したビルドではバージョンを、それ以外のビルドではコミットハッシュをAPKのファイル名に入れる
    val label = if (providers.gradleProperty("release").isPresent) moduleVersionName else revision
    archivesName = "google-clock-alarm-sync-$label"
}

android {
    namespace = "dev.cffnpwr.googleClockAlarmSync"
    compileSdk = 37

    defaultConfig {
        applicationId = "dev.cffnpwr.googleClockAlarmSync"
        minSdk = 26
        targetSdk = 37
        versionCode = 1
        versionName = moduleVersionName
    }

    compileOptions {
        sourceCompatibility = JavaVersion.VERSION_21
        targetCompatibility = JavaVersion.VERSION_21
    }
}

dependencies {
    compileOnly(libs.libxposed.api)
}

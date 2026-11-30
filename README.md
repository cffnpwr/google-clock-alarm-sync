# Google Clock Alarm Sync

[![GitHub License](https://img.shields.io/github/license/cffnpwr/google-clock-alarm-sync?style=flat)](./LICENSE)

An Xposed module that enables alarm sync with Wear OS smartwatches on Android smartphones other than Google Pixel.

[日本語のREADMEはこちら](./README-ja.md)

## How to install

### Prerequisites

- An Xposed-compatible framework that supports libxposed API 102 is installed
- The [Google Clock app](https://play.google.com/store/apps/details?id=com.google.android.deskclock) is installed

### Get the APK

#### Download pre-built APK

<!-- TODO: Fill in when the GitHub Releases workflow is added -->
TBD

#### Build from source

[mise](https://mise.jdx.dev/) is required to build.

```bash
git clone https://github.com/cffnpwr/google-clock-alarm-sync.git
cd google-clock-alarm-sync
mise trust
mise install
mise run setup
mise run build
```

The built APK is written to `app/build/outputs/apk/debug/google-clock-alarm-sync-<commit sha>-debug.apk`.

### Install and enable

1. Install the APK on the device

   ```bash
   adb install <path to the APK>
   ```

2. Enable "Google Clock Alarm Sync" on the module settings screen of the Xposed-compatible framework
3. Restart the Google Clock app

## License

[MIT License](./LICENSE)

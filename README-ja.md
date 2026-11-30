# Google Clock Alarm Sync

[![GitHub License](https://img.shields.io/github/license/cffnpwr/google-clock-alarm-sync?style=flat)](./LICENSE)

Google Pixel以外のAndroidスマートフォンでWear OS搭載のスマートウォッチとのアラーム同期を可能にするXposedモジュールです。

[README.md for English is available here](./README.md).

## How to install

### Prerequisites

- libxposed API 102に対応したXposed互換フレームワークがインストール済
- [Google Clockアプリ](https://play.google.com/store/apps/details?id=com.google.android.deskclock)がインストール済

### Get the APK

#### Download pre-built APK

<!-- TODO: GitHub Releasesのworkflowを追加した際に記載 -->
TBD

#### Build from source

ビルドには[mise](https://mise.jdx.dev/)が必要です。

```bash
git clone https://github.com/cffnpwr/google-clock-alarm-sync.git
cd google-clock-alarm-sync
mise trust
mise install
mise run setup
mise run build
```

ビルドしたAPKは`app/build/outputs/apk/debug/google-clock-alarm-sync-<commit sha>-debug.apk`に出力されます。

### Install and enable

1. APKを端末にインストール

   ```bash
   adb install <APKのパス>
   ```

2. Xposed互換フレームワークのモジュール設定画面で「Google Clock Alarm Sync」を有効化
3. Google Clockアプリを再起動

## License

[MIT License](./LICENSE)

# First Android debug build

The source pin is in `UPSTREAM_REVISION`. Use JDK 21, Android SDK 36, Build Tools 36.0.0, NDK 27.2.12479018 and CMake 3.22.1 (the pinned upstream build configuration). The upstream Gradle wrapper downloads its own Gradle distribution. Native submodules require substantial disk space and time.

## Dedicated application identity

- Register your own Telegram API application at https://my.telegram.org/apps.
- Create a Firebase Android app with package **io.iosgram.client.web** and download its `google-services.json`.
- Never commit the API hash, Firebase JSON, generated BuildVars, or signing key. Do not distribute unsigned or debug builds publicly.

## Local build

Export your own values privately in the shell; do not put them in the command history or commit credentials.

```bash
read -r -p 'Telegram API ID: ' IOSGRAM_API_ID
read -r -s -p 'Telegram API hash: ' IOSGRAM_API_HASH; echo
export IOSGRAM_API_ID IOSGRAM_API_HASH
export IOSGRAM_FIREBASE_JSON=/absolute/private/path/google-services.json
export ANDROID_HOME=/absolute/path/to/Android/Sdk
bash scripts/build-android.sh
```

Output (only on a successful build and signature check): `.work/apk/iosgram-debug.apk`. The local debug key is generated in `.work/iosgram-debug.keystore`; reuse it for updates. The build process prepares a disposable patched checkout with private configuration. Do not push this checkout.

## GitHub Actions

In the repository, open Settings → Secrets and variables → Actions. Add three repository secrets:

- `IOSGRAM_API_ID`: your dedicated numeric application ID.
- `IOSGRAM_API_HASH`: your dedicated application hash.
- `IOSGRAM_FIREBASE_JSON`: the complete JSON file contents for package `io.iosgram.client.web`.

The workflow checks patch application on push. When the secrets exist, it also attempts to build the private debug APK. Re-run the workflow after adding the secrets. Once the workflow is on the default branch, manual workflow dispatch is available too. Successful debug APKs appear as the `iosgram-debug` artifact; CI uses an ephemeral debug key, so uninstall the prior CI build before upgrading unless a stable key is configured later. Back up needed local data before uninstalling.

## Verification so far

- Pinned source checked out; patch reverse / forward application and whitespace checks passed.
- Shell script syntax and synthetic configuration fixture passed.
- Actual build, signature verification, installation, login, chat functionality and visual checks remain unverified.

When testing on the Samsung A17, check gestures and button navigation, keyboard, tabs, unread counts, long presses, search filters, theme switching and message delivery.

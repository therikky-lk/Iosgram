#!/usr/bin/env bash
# Personal debug APK; never run with Telegram's official build identity.
set -euo pipefail
root="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
dest="${1:-$root/.work/Telegram-Android}"
: "${IOSGRAM_API_ID:?Set your own Telegram API ID}"
: "${IOSGRAM_API_HASH:?Set your own Telegram API hash}"
: "${IOSGRAM_FIREBASE_JSON:?Set the path to your Firebase google-services.json}"
[[ "${IOSGRAM_API_ID}" =~ ^[0-9]+$ && "${IOSGRAM_API_ID}" != 4 ]] || { echo "Provide a dedicated API ID" >&2; exit 1; }
[[ "${IOSGRAM_API_HASH}" =~ ^[a-fA-F0-9]{32}$ ]] || { echo "API hash must contain 32 hexadecimal characters" >&2; exit 1; }
export ANDROID_HOME="${ANDROID_HOME:-${ANDROID_SDK_ROOT:-}}"
[[ -d "$ANDROID_HOME/platforms/android-36" && -d "$ANDROID_HOME/build-tools/36.0.0" && -d "$ANDROID_HOME/ndk/27.2.12479018" && -d "$ANDROID_HOME/cmake/3.22.1" ]] || {
    echo 'Android SDK 36, Build Tools 36.0.0, NDK 27.2.12479018 and CMake 3.22.1 are required.' >&2; exit 1;
}
[[ -f "$IOSGRAM_FIREBASE_JSON" ]] || { echo "Firebase JSON not found" >&2; exit 1; }
if [[ ! -e "$dest" ]]; then
    bash "$root/scripts/prepare-upstream.sh" "$dest"
fi
[[ "$(git -C "$dest" rev-parse HEAD)" == "$(tr -d '[:space:]' < "$root/UPSTREAM_REVISION")" ]] || { echo "Wrong source revision" >&2; exit 1; }
git -C "$dest" apply --reverse --check "$root/patches/0001-classic-navigation.patch"
python3 "$root/scripts/configure-build.py" "$dest"
# A local key outside the prepared checkout allows subsequent builds to update the same installation.
key="${IOSGRAM_DEBUG_KEYSTORE:-$root/.work/iosgram-debug.keystore}"
if [[ ! -e "$key" ]]; then
    mkdir -p "$(dirname "$key")"
    keytool -genkeypair -keystore "$key" -storepass android -keypass android \
      -alias androidkey -keyalg RSA -keysize 2048 -validity 3650 -dname 'CN=iOSgram local debug'
fi
cp "$key" "$dest/TMessagesProj/config/release.keystore"
git -C "$dest" submodule update --init --recursive --depth 1 --jobs 4
cd "$dest"
./gradlew --no-daemon -PAPP_PACKAGE=io.iosgram.client -PRELEASE_KEY_ALIAS=androidkey \
    -PRELEASE_STORE_PASSWORD=android -PRELEASE_KEY_PASSWORD=android \
    :TMessagesProj_AppStandalone:assembleAfatDebug
mkdir -p "$root/.work/apk"
mapfile -t apks < <(find TMessagesProj_AppStandalone/build/outputs/apk/afat/debug -type f -name '*.apk')
[[ "${#apks[@]}" -eq 1 ]] || { echo "Expected exactly one standalone APK; found ${#apks[@]}" >&2; exit 1; }
cp "${apks[0]}" "$root/.work/apk/iosgram-debug.apk"
"$ANDROID_HOME/build-tools/36.0.0/apksigner" verify "$root/.work/apk/iosgram-debug.apk"
echo "APK: $root/.work/apk/iosgram-debug.apk"

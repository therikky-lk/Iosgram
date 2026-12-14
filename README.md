# iOSgram — Android client starter

**iOSgram** is a working codename for an unofficial Android client based on Telegram's public Android source, with a visual direction inspired by **iOS 18**.

This repository is a **starter overlay and design workspace**, not a complete Telegram checkout and not a release APK yet. It contains:
- a project brief and implementation roadmap;
- a reusable `ios18-android-ui` Agent Skill;
- an initial Android Views design-token class;
- an isolated bottom-tab-bar component;
- a copy script for placing the Java files into a local Telegram source checkout.

## Upstream source

- Canonical repository: <https://github.com/TelegramMessenger/Telegram-Android>
- Protocol/API docs: <https://core.telegram.org/api>
- Telegram API ID instructions: <https://core.telegram.org/api/obtaining_api_id>
- Security guidelines: <https://core.telegram.org/mtproto/security_guidelines>

The upstream project currently uses Java-based Android UI components. This starter therefore uses **Android Views / Java** for the first UI layer; it does not introduce Jetpack Compose into the Telegram application.

## Design direction

- Target: iOS 18 visual language, adapted to Android.
- Explicitly **not** iOS 26 / Liquid Glass.
- Light theme: grouped iOS-style surfaces, restrained separators, blue accent.
- Dark theme: true AMOLED black canvas with elevated charcoal surfaces.
- Smooth but restrained motion; no gratuitous blur, glow, gradients, or “AI-looking” decoration.
- Android back navigation, accessibility, touch targets, and system insets must continue to behave correctly.

## Current status

| Area | Status |
|---|---|
| Project brief and roadmap | Prepared |
| iOS 18 design skill | Prepared |
| Color / spacing / motion tokens | Initial implementation |
| Bottom tab bar component | Initial isolated component |
| Main Telegram navigation integration | Not started |
| Chat list redesign | Not started |
| Conversation redesign | Not started |
| Settings / profile redesign | Not started |
| APK build and device validation | Not started |

The first Java components are intentionally isolated. They are **not wired into `LaunchActivity` yet**; integration must be done after inspecting the current navigation and fragment lifecycle in the exact upstream revision being used.

## Get the upstream source

```bash
git clone --recursive --shallow-submodules \
  https://github.com/TelegramMessenger/Telegram-Android.git Telegram-Android
```

The upstream README lists Android Studio 2025.1.4, Android NDK 27.2.12479018, and Android SDK 36 for its current build instructions. Re-check the upstream README before every build because these requirements can change.

## Apply the starter overlay

From this repository:

```bash
./scripts/apply-overlay.sh ../Telegram-Android
```

This copies the isolated Java files into:

```text
Telegram-Android/TMessagesProj/src/main/java/org/telegram/ui/ios18/
```

Then open the Telegram source checkout in Android Studio and integrate the component deliberately. The script does not modify existing Telegram files.

## Important upstream requirements

Before creating or distributing an APK:
1. Obtain your **own** Telegram API ID and hash.
2. Use your own package/application identifiers, Firebase configuration, and signing key.
3. Do not present the client as an official Telegram app. Use a distinct app name and logo.
4. Preserve upstream copyright and license notices.
5. Publish the corresponding source code and comply with the upstream GPL-2.0-or-later licensing terms.
6. Never commit API secrets, signing passwords, private keys, or production Firebase credentials.

See `docs/LICENSING_AND_IDENTITY.md` before publishing anything.

## Repository layout

```text
.
├── .agents/skills/ios18-android-ui/   # reusable Agent Skill
├── docs/                              # design, architecture, roadmap
├── patches/ios18-ui/                  # isolated Java UI components
├── scripts/apply-overlay.sh
└── AGENTS.md                          # durable coding instructions
```

## Naming

`iOSgram` is only a working codename. Before public release, choose a distinct name, check trademark conflicts, and do not use Telegram's official logo.

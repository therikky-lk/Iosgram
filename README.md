# iOSgram — Android client starter

**iOSgram** is a working codename for an unofficial Android client based on Telegram's public Android source, with a visual direction inspired by **iOS 18**.

This repository contains the design workspace and a reproducible integration patch for Telegram Android. The first integrated milestone changes the actual main tabs and dialog search rather than drawing a mock UI. It is not a complete APK or an independent reimplementation of Telegram.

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

## Current status — 0.3.0 integration preview

| Area | Status |
|---|---|
| Design skill and UI primitives | Prepared |
| Main navigation | Implemented in upstream source; build/device unverified |
| Dialog search field | Implemented in upstream source; build/device unverified |
| Liquid Glass | Disabled in shared lite-mode flags; build/device unverified |
| Launcher name and original mark | Implemented; build/device unverified |
| Chat rows, conversations, settings, profile | Planned |
| APK build | Blocked by SDK and dedicated application configuration |

## Prepare actual source

The pinned Telegram revision is recorded in `UPSTREAM_REVISION` (Telegram 13.4.6 at the time of this patch). From this repository:

```bash
bash scripts/prepare-upstream.sh
```

This checks out that exact upstream revision in `.work/Telegram-Android`, verifies and applies `patches/0001-classic-navigation.patch`. The real navigation, unread counts, long-press menus, account switching and search listeners remain upstream code. Runtime behavior is not yet verified.

The previous `scripts/apply-overlay.sh` remains available for isolated component experiments, not required for this integration.

## Build a first private test APK

See [build instructions](docs/BUILD_ANDROID.md). The debug build uses the package `io.iosgram.client.web` and an independent signing key. Keep personal credentials outside source control. The GitHub Actions workflow verifies patch applicability and is configured to build a debug APK once credentials are available.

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
├── UPSTREAM_REVISION                  # exact source revision
├── patches/0001-classic-navigation.patch
├── patches/ios18-ui/                  # isolated Java UI components
├── scripts/                           # checkout, configuration and build
└── AGENTS.md                          # durable coding instructions
```

## Naming

`iOSgram` is only a working codename. Before public release, choose a distinct name, check trademark conflicts, and do not use Telegram's official logo.

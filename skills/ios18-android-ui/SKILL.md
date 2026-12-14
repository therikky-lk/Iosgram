---
name: ios18-android-ui
description: Design, implement, review, and refine Android app interfaces using a faithful iOS 18 visual language adapted to native Android. Use for Telegram-based Android client screens, chat lists, conversations, bottom tabs, settings, profiles, sheets, menus, typography, color systems, motion, and visual QA. Explicitly avoid iOS 26 Liquid Glass styling.
---

# iOS 18 Android UI Skill

## Mission

Create a polished Android interface that feels like a carefully adapted iOS 18 app rather than a cheap iPhone skin. The reference is the visual language of iOS 18: typography hierarchy, grouped surfaces, restrained separators, familiar navigation, carefully shaped controls, and smooth transitions.

This is an Android implementation. Preserve Android navigation, accessibility, insets, keyboard behavior, and native performance.

## Non-negotiable visual direction

- Match **iOS 18**, not iOS 26.
- Do not use Liquid Glass, oversized translucent glass panels, excessive blur, neon glows, random gradients, or generic AI dashboard styling.
- Use blur sparingly and only where it improves hierarchy, such as a transient menu or floating surface.
- Prefer solid, layered surfaces for the main chat list and settings.
- Keep the interface dense enough for a real messenger. Do not waste vertical space.
- Use consistent geometry, spacing, icon weight, and typography across every screen.
- Reproduce the visual system consistently; do not make each screen look like a separate design concept.

## Platform and source constraints

For the Telegram Android source:
- Prefer the existing Java / Android Views implementation.
- Do not introduce Jetpack Compose into the production client without an explicit architecture decision.
- Reuse the app's existing theme, drawable, animation, and navigation infrastructure.
- Do not change protocol, storage, session, notification, media, or call behavior during a visual-only task.
- Inspect the exact source revision before relying on class names or integration points.
- Never claim the feature works until it is wired to the real screen and manually verified.

## Design tokens

Use `docs/DESIGN_SYSTEM.md` as the source of truth. Initial reference values:

### Light
- Main background: `#F2F2F7`
- Primary surface: `#FFFFFF`
- Secondary grouped surface: `#E5E5EA`
- Primary text: `#000000`
- Secondary text: `#8E8E93`
- Accent blue: `#007AFF`
- Separator: black at approximately 12% opacity

### Dark AMOLED
- Main background: `#000000`
- Primary surface: `#1C1C1E`
- Secondary surface: `#2C2C2E`
- Primary text: `#FFFFFF`
- Secondary text: `#8E8E93`
- Accent blue: `#0A84FF`
- Separator: white at approximately 18% opacity

These are starting tokens, not a claim of pixel-perfect Apple system colors. Validate them against real iOS 18 references and adjust deliberately.

## Typography

- Use Android `sp` and respect system font scaling.
- Prefer the Android system sans-serif family. Do not package SF Pro unless the license explicitly permits app redistribution.
- Keep a clear hierarchy: large screen title, compact section title, readable body, secondary metadata.
- Avoid tiny labels. Important actions must remain legible at larger font scales.
- Use medium/semibold weights sparingly; do not make every label bold.

Suggested starting sizes in `sp`:
- Large title: 32–34
- Screen title: 22–24
- Section title: 17–20
- Body: 16–17
- Secondary: 14–15
- Caption: 12–13
- Tab label / compact metadata: 10–12, only when still readable

## Geometry and spacing

- Use a 4 dp spacing grid.
- Standard horizontal page inset: 16 dp.
- Group spacing: 20–28 dp.
- Compact row height: 48–56 dp; message rows can be taller as content requires.
- Card radius: 12–16 dp.
- Chat bubble radius: 16–20 dp, with a slightly tighter sender-side corner only when it improves grouping.
- Sheet radius: 16–22 dp at the top.
- Buttons: 10–14 dp radius.
- Keep separators subtle and aligned to content, not always full-bleed.

## Navigation

- A four-tab bottom bar is the starting direction: Chats, Contacts, Calls, Settings.
- Keep icon and label alignment consistent.
- Selected state uses the accent color; unselected state uses secondary text.
- The bar must respect the Android navigation/gesture inset and never cover the last list item.
- Back navigation remains Android-correct. Do not trap or override system back gestures.
- Preserve deep links and existing fragment navigation.

## Chat list

- Prioritize avatar, title, preview, timestamp, unread state, mute/pin indicators.
- Align text baselines and trailing metadata carefully.
- Use restrained separators and grouped backgrounds.
- Search should be easy to reach and should not jump during scroll.
- Verify long names, long previews, unread counts, archived chats, folders, pinned chats, empty and loading states.

## Conversation screen

- Keep the message list readable and compact.
- Distinguish incoming and outgoing bubbles through tone and alignment, not excessive gradients.
- Preserve Telegram-specific states: edited, forwarded, replies, reactions, media, voice messages, pinned messages, service messages, and delivery/read status.
- The composer must remain usable with the keyboard, attachments, voice recording, and multi-line text.
- Context menus should be visually calm, accessible, and dismissible with outside tap and Android back.

## Sheets and menus

- Prefer solid surfaces with subtle elevation and a restrained translucent treatment only when appropriate.
- Use consistent row heights, icon sizes, corner radii, and destructive-action color.
- Ensure menu contents are scrollable when needed and are not clipped by system bars.
- Avoid blur if it causes frame drops or unreadable text.

## Motion

Starting timing guidance:
- Press / selection feedback: 100–160 ms
- Small control transitions: 160–220 ms
- Screen transitions: 220–320 ms
- Sheet entrance / exit: 240–340 ms

Use easing that settles smoothly. Keep motion interruptible and lifecycle-safe. Avoid long, springy overshoot. Never animate layout properties every frame when a translation or alpha transition is sufficient.

## Accessibility and Android behavior

- Minimum practical touch target: 48 dp.
- Provide meaningful content descriptions for icon-only actions.
- Preserve TalkBack order and selected states.
- Respect font scale, display size, contrast, and reduced-animation preferences where available.
- Handle status/navigation bars, cutouts, gesture navigation, IME, and predictive back.
- Do not copy iOS gestures where they conflict with Android expectations.

## Visual QA checklist

For every changed screen:
1. Compare against a real iOS 18 reference, not a vague memory of iOS.
2. Check light and dark AMOLED modes.
3. Check at compact and standard phone widths.
4. Check 100% and larger font scale.
5. Check long chat names, long messages, unread badges, empty/loading/error states.
6. Test every visible button, menu, swipe, and navigation path.
7. Check keyboard, system bars, edge-to-edge insets, and Android back.
8. Check scrolling and animation smoothness on a real device.
9. Record screenshots and list any remaining differences.
10. Mark anything not built or tested as **not verified**.

## Delivery discipline

Make small, reviewable changes. Explain which files changed, which interactions were verified, what was built, and what remains. Never describe a mockup, isolated component, or unbuilt patch as a finished Telegram client.

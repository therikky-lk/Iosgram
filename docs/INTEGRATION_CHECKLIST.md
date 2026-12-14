# Integration checklist

This is a safe order for integrating the starter into an exact Telegram Android checkout.

## Before changing source
- [ ] Record upstream commit SHA and build variant.
- [ ] Build and install untouched upstream source.
- [ ] Capture baseline screenshots on compact and standard phone viewports.
- [ ] Identify the active navigation host, tab/drawer implementation, fragment stack, and system inset owner.
- [ ] Confirm whether the upstream revision already has an optional tab UI; avoid duplicate navigation.

## Navigation integration
- [ ] Add `Ios18TabBarView` to the real root layout at the correct lifecycle point.
- [ ] Map each tab to an existing Telegram destination or a deliberate new destination.
- [ ] Preserve fragment state and back-stack semantics.
- [ ] Preserve deep links, notification routing, saved messages, folders, archived chats, and account switching.
- [ ] Apply bottom system-bar / gesture insets exactly once.
- [ ] Verify tablet and multi-window layouts.

## Chat list integration
- [ ] Keep Telegram's existing RecyclerView and adapter.
- [ ] Adapt row binding only after reviewing the current adapter.
- [ ] Keep avatar loading, presence, pin/mute, unread counts, drafts, typing, reactions, and accessibility connected to real model state.
- [ ] Verify folders, archive, pinned order, selection mode, swipe actions, long-press menu, and search.

## Conversation integration
- [ ] Keep Telegram's `ChatMessageCell` for production message rendering unless a complete replacement is separately designed and tested.
- [ ] Keep media, stickers, voice, polls, replies, forwards, edits, reactions, service messages, and delivery states intact.
- [ ] Integrate composer visuals with existing draft and send controllers.
- [ ] Keep attachment, voice-recording, bot, and scheduled-message behavior wired to existing handlers.

## Settings integration
- [ ] Map each settings row to a real existing action/controller.
- [ ] Keep account, privacy, notification, data/storage, devices, language, and appearance settings intact.
- [ ] Verify destructive actions, confirmations, permission prompts, and navigation.

## Verification
- [ ] Build debug variant.
- [ ] Install on a physical Android device.
- [ ] Test light and dark AMOLED.
- [ ] Test compact and standard widths, font scale, TalkBack, keyboard, gesture navigation, and system bars.
- [ ] Test every visible action.
- [ ] Profile scrolling and animation frame pacing.
- [ ] Record screenshots and update `docs/ROADMAP.md` with only verified status.

# Roadmap

Status legend: `planned` · `in progress` · `implemented` · `verified` · `blocked`

## Phase 0 — source and build baseline
- [ ] Fork or clone the current official Android source.
- [ ] Record the exact upstream commit.
- [ ] Create a clean debug build before UI edits.
- [ ] Register a dedicated Telegram API application and obtain its own API ID/hash.
- [ ] Configure a unique package ID, Firebase app, and local signing setup.
- [ ] Confirm the app logs in and receives messages before redesign work.

## Phase 1 — visual foundation
- [x] Define iOS 18 visual direction and anti-goals.
- [x] Add initial light / dark AMOLED design tokens.
- [x] Add isolated bottom-tab-bar component
- [x] Add chat-row, message-bubble, settings-row/section, and composer primitives.
- [ ] Integrate tokens with the upstream theme system.
- [ ] Validate colors against actual iOS 18 screenshots.
- [ ] Add icon assets and dark-mode switching to the real navigation layer.

## Phase 2 — primary navigation and chat list
- [ ] Replace or adapt the current main navigation with Chats / Contacts / Calls / Settings tabs.
- [ ] Preserve fragment state and back-stack behavior.
- [ ] Redesign chat rows, search, archive, folders, pinned and unread states.
- [ ] Verify all row actions, context menus, and long-press behavior.

## Phase 3 — conversation
- [ ] Redesign incoming and outgoing bubbles.
- [ ] Redesign composer and attachment entry points.
- [ ] Redesign context menus and message actions.
- [ ] Verify replies, forwards, edits, reactions, media, voice, polls, service messages, and delivery state.

## Phase 4 — secondary screens
- [ ] Settings groups and sub-pages.
- [ ] User and group profiles.
- [ ] Contact details and call history.
- [ ] Search, media viewer, sheets, alerts, and permission prompts.

## Phase 5 — motion and polish
- [ ] Calibrate transitions and haptics.
- [ ] Check keyboard and system-bar insets.
- [ ] Check font scaling and TalkBack.
- [ ] Profile scroll performance and animation frame pacing.
- [ ] Test light mode and AMOLED mode on physical Android devices.

## Phase 6 — release readiness
- [ ] Run clean release build.
- [ ] Verify signing and update behavior.
- [ ] Verify privacy/security configuration.
- [ ] Publish complete corresponding source code and license notices.
- [ ] Prepare an explicitly unofficial app identity and store listing.

## Current truth
Starter docs, design skill, token class, and isolated Java UI primitives are prepared. The Telegram source has not yet been forked or modified; none of the components is wired into the app; no APK has been built or tested.

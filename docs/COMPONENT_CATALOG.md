# Component catalog

## Navigation
### `Ios18TabBarView`
Four-tab visual component: Chats, Contacts, Calls, Settings.
- Callback: `setOnTabSelectedListener`.
- Selection can be restored using `setSelectedTab`.
- Host must map each tab to the correct Telegram fragment/navigation destination.
- Host must apply system bottom insets; the component does not guess the window layout.

## Chat list
### `Ios18ChatRowView`
Reusable row intended to be created/bound by Telegram's existing RecyclerView adapter.
- `bind(title, preview, time, unreadCount, muted, verified, initials)`
- `setDarkMode(boolean)`
- `setAvatarDrawable(Drawable)`
- Does not load remote avatars or own chat actions. Continue using Telegram image loading and click/long-click handlers.

## Conversation
### `Ios18MessageBubbleView`
Simple text bubble primitive.
- `bind(message, time, outgoing, darkMode)`
- Not a replacement for Telegram's `ChatMessageCell`. Media, reactions, forwarding, replies, edit state, delivery state and accessibility must remain in Telegram's real message cell.

### `Ios18ConversationComposerView`
Visual composer shell.
- `getInputView()` for existing draft/IME integration.
- `setOnSendListener` callback.
- The callback must be wired to Telegram's existing send pipeline. It does not send messages on its own.
- Attachment and voice actions are not implemented yet.

## Settings
### `Ios18SettingsRowView`
One settings row with icon, title, optional value, and optional chevron.
- `bind(title, iconText, value, showChevron)`
- `setIconColor`, `setDestructive`, `setDarkMode`
- Host supplies the actual action or toggle.

### `Ios18SettingsSectionView`
Grouped settings surface with title and inset separators.
- `addRow(Ios18SettingsRowView)`
- `setDarkMode(boolean)`

## Integration guardrails
- Keep the existing Telegram RecyclerView adapter and `ChatMessageCell` for data-heavy production screens.
- Do not use the sample composer to bypass `SendMessagesHelper`.
- Do not replace Telegram settings controllers with decorative rows.
- Do not mark any component as integrated until it is attached to the real fragment and verified on a device.

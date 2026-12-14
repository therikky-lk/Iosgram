# Isolated iOS 18 UI overlay

These are starter presentation primitives for the Telegram Android source. They use standard Android Views and Java.

## Components
- `Ios18Tokens.java` — light/dark AMOLED colors, sizing, motion constants, rounded surfaces.
- `Ios18TabBarView.java` — standalone four-tab bottom bar with drawn icons and accessible click targets.
- `Ios18ChatRowView.java` — reusable chat row intended for Telegram's existing RecyclerView adapter.
- `Ios18MessageBubbleView.java` — basic text-bubble presentation primitive.
- `Ios18SettingsRowView.java` and `Ios18SettingsSectionView.java` — grouped settings components.
- `Ios18ConversationComposerView.java` — composer visual primitive with a callback; it does not send through Telegram by itself.

## Not included yet
- No integration into `LaunchActivity` or Telegram fragment navigation.
- No production RecyclerView adapter changes.
- No media/reply/reaction/forwarding message-cell integration.
- No real attachment picker, voice recording, or SendMessagesHelper wiring.
- No APK build or device verification.

Use these components as integration building blocks. Preserve Telegram's existing controllers and message cells for all protocol-backed behavior.

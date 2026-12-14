# Upstream source map

The upstream repository is `TelegramMessenger/Telegram-Android` (the public Android source repository).

## Confirmed entry points

- `TMessagesProj/src/main/java/org/telegram/ui/LaunchActivity.java`
  - Main Android activity and top-level navigation host.
  - Owns the root layout and navigation stacks; inspect the current `onCreate` / layout setup before adding a bottom navigation layer.
- `TMessagesProj/src/main/java/org/telegram/ui/DialogsActivity.java`
  - Main dialogs / chat-list screen.
- `TMessagesProj/src/main/java/org/telegram/ui/ActionBar/ActionBar.java`
  - Existing action-bar rendering and transitions. Current source already contains blur/glass-related drawing paths and adaptive background behavior; do not blindly add a second blur framework.
- `TMessagesProj/src/main/java/org/telegram/ui/ActionBar/Theme.java`
  - Existing theme and color infrastructure. Integrate the new visual tokens here or through the existing theme APIs after inspecting the exact revision.

## Integration rule

Do not patch `LaunchActivity` based only on this map. Inspect the full current layout and fragment lifecycle, identify how the existing tabs / drawer / navigation are wired, then add the new tab bar without breaking deep links, notifications, back-stack restoration, tablets, or multi-window behavior.

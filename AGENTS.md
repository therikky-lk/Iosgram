# AGENTS.md — iOSgram development rules

## Product goal
Build an unofficial Android messaging client based on the public Telegram Android source. Preserve Telegram protocol, account, chat, media, call, notification, and security behavior while redesigning the presentation layer around an iOS 18 visual language.

## Hard constraints
- Target **iOS 18**, not iOS 26. Do not introduce Liquid Glass styling.
- Keep the main Telegram application on its existing Java / Android Views architecture unless a separate, reviewed decision approves another UI technology.
- Do not rewrite MTProto, account/session management, message storage, media handling, notifications, or call logic as part of a visual task.
- Do not claim a screen is complete because a class or button exists. Verify actual interaction and state.
- Do not add fake data or placeholder actions to production screens.
- Preserve Android system back behavior, predictive back where supported, keyboard/IME behavior, edge-to-edge insets, accessibility semantics, and touch targets.
- Use the existing Telegram theme/color infrastructure when integrating tokens. Avoid creating a parallel theme engine.
- Keep animations interruptible, lifecycle-safe, and cheap to render. Prefer transforms/alpha over repeated layout passes.
- Do not bundle Apple proprietary fonts or assets unless their license explicitly permits the intended distribution. Prefer Android system sans-serif with iOS-like hierarchy and metrics.
- Keep API IDs, API hashes, Firebase credentials, signing keys, and passwords out of Git.

## Workflow
1. Inspect the exact upstream commit and relevant screen classes before editing.
2. Record the current behavior and identify the smallest safe integration point.
3. Implement one screen or component at a time.
4. Build the affected variant and run focused tests when available.
5. Capture before/after screenshots on at least one compact and one standard phone viewport.
6. Check light mode, dark AMOLED mode, font scaling, long names, empty states, loading states, and accessibility.
7. Update `docs/ROADMAP.md` and note what was actually tested.

## Definition of done
A UI task is done only when the component is wired into the real screen, all advertised actions work, state survives navigation correctly, the layout handles insets and font scaling, and the change has been built and manually checked. Mark unverified behavior as unverified.

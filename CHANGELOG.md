# Changelog

## 0.3.0 — classic navigation integration preview
- Pinned Telegram Android source at `4a0740dc2a41e53bbb563eee9dafdcf3999bb8d7`.
- Integrated a solid full-width tab surface, selected-tab marker and restrained dialog search into the real upstream classes.
- Disabled Liquid Glass flags and removed its toggle; retained existing navigation callbacks.
- Added separate launcher identity, checkout script, build configuration and CI workflow.
- Verified patch application and configuration script on a synthetic fixture; no Android build, login or screenshots verified.

## 0.2.0 — UI component starter
- Added chat-list row presentation primitive.
- Added basic incoming/outgoing text bubble primitive.
- Added grouped settings row and section primitives.
- Added a composer shell with a send callback.
- Documented component integration boundaries and Telegram behavior that must remain in upstream controllers.
- No upstream Telegram files modified; no build or device verification performed.

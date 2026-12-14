# iOS 18-inspired design system for Android

> Version 0.1 — initial tokens. These values are a starting point for visual calibration, not an assertion that they are Apple's exact system tokens.

## Design principles

1. **Familiar, not fake-native.** Borrow iOS 18 hierarchy and surface language while preserving Android behavior.
2. **AMOLED-first dark mode.** Use true black for the root canvas and elevated charcoal for interactive surfaces.
3. **Low-noise surfaces.** Avoid heavy gradients, glowing outlines, and decorative blur.
4. **Messenger density.** Keep chat rows and conversation controls compact and scannable.
5. **One system.** The same spacing, radii, typography, and motion rules apply across chats, conversation, settings, profiles, sheets, and menus.

## Color tokens

| Token | Light | Dark AMOLED |
|---|---:|---:|
| `background` | `#F2F2F7` | `#000000` |
| `surface` | `#FFFFFF` | `#1C1C1E` |
| `surfaceSecondary` | `#E5E5EA` | `#2C2C2E` |
| `textPrimary` | `#000000` | `#FFFFFF` |
| `textSecondary` | `#8E8E93` | `#8E8E93` |
| `accent` | `#007AFF` | `#0A84FF` |
| `separator` | `#1F000000` | `#2EFFFFFF` |
| `bubbleIncoming` | `#E9E9EB` | `#262629` |
| `bubbleOutgoing` | `#007AFF` | `#0A84FF` |
| `destructive` | `#FF3B30` | `#FF453A` |
| `success` | `#34C759` | `#30D158` |

## Typography

Use Android `sp` with the system sans-serif font. Do not bundle Apple SF fonts without a redistribution license.

| Role | Starting size |
|---|---:|
| Large title | 34 sp |
| Screen title | 24 sp |
| Section title | 18 sp |
| Body | 16 sp |
| Secondary | 14 sp |
| Caption | 12 sp |
| Compact tab label | 11 sp |

Use regular weight for most body text, medium for selected labels and section titles, and semibold only for hierarchy.

## Spacing

- Base unit: 4 dp
- Page inset: 16 dp
- Dense row vertical padding: 8–12 dp
- Group gap: 20–28 dp
- Icon-to-label gap: 4–6 dp
- Separator inset: align with the leading text edge where possible

## Shape

| Component | Radius |
|---|---:|
| Buttons | 10–14 dp |
| Cards / grouped surfaces | 12–16 dp |
| Chat bubbles | 16–20 dp |
| Bottom sheets | 16–22 dp |
| Small badges | 8–10 dp |

## Motion

| Interaction | Duration |
|---|---:|
| Tap / selection | 100–160 ms |
| Small control | 160–220 ms |
| Screen transition | 220–320 ms |
| Sheet transition | 240–340 ms |

Prefer smooth ease-out curves, interruptible transitions, and alpha/translation over repeated relayout.

## Bottom tabs

Initial tabs: **Chats · Contacts · Calls · Settings**.

- 4 equal-width targets.
- Icon above label.
- Selected icon and label use the accent color.
- Unselected items use secondary text.
- 48 dp minimum touch target.
- Respect system gesture/navigation inset.
- Do not use a floating glass capsule as the default tab bar.

## Reference boundary

This project targets iOS 18. Do not introduce iOS 26 Liquid Glass styling. Blur is an optional transient effect, not the foundation of the interface.

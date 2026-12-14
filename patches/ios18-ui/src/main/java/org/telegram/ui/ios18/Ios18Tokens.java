/*
 * iOSgram starter overlay.
 * Copyright (C) 2026 iOSgram contributors.
 * SPDX-License-Identifier: GPL-2.0-or-later
 */
package org.telegram.ui.ios18;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;

public final class Ios18Tokens {
    private Ios18Tokens() {}

    public static final int LIGHT_BACKGROUND = 0xFFF2F2F7;
    public static final int LIGHT_SURFACE = 0xFFFFFFFF;
    public static final int LIGHT_SURFACE_SECONDARY = 0xFFE5E5EA;
    public static final int LIGHT_TEXT_PRIMARY = 0xFF000000;
    public static final int LIGHT_TEXT_SECONDARY = 0xFF8E8E93;
    public static final int LIGHT_ACCENT = 0xFF007AFF;
    public static final int LIGHT_SEPARATOR = 0x1F000000;
    public static final int LIGHT_BUBBLE_INCOMING = 0xFFE9E9EB;
    public static final int LIGHT_BUBBLE_OUTGOING = 0xFF007AFF;

    public static final int DARK_BACKGROUND = 0xFF000000;
    public static final int DARK_SURFACE = 0xFF1C1C1E;
    public static final int DARK_SURFACE_SECONDARY = 0xFF2C2C2E;
    public static final int DARK_TEXT_PRIMARY = 0xFFFFFFFF;
    public static final int DARK_TEXT_SECONDARY = 0xFF8E8E93;
    public static final int DARK_ACCENT = 0xFF0A84FF;
    public static final int DARK_SEPARATOR = 0x2EFFFFFF;
    public static final int DARK_BUBBLE_INCOMING = 0xFF262629;
    public static final int DARK_BUBBLE_OUTGOING = 0xFF0A84FF;

    public static final float PAGE_INSET_DP = 16f;
    public static final float CARD_RADIUS_DP = 14f;
    public static final float CHAT_BUBBLE_RADIUS_DP = 18f;
    public static final float SHEET_RADIUS_DP = 20f;
    public static final float TAB_BAR_HEIGHT_DP = 64f;

    public static final long TAP_FEEDBACK_MS = 140L;
    public static final long CONTROL_TRANSITION_MS = 190L;
    public static final long SCREEN_TRANSITION_MS = 280L;
    public static final long SHEET_TRANSITION_MS = 300L;

    public static int background(boolean dark) {
        return dark ? DARK_BACKGROUND : LIGHT_BACKGROUND;
    }

    public static int surface(boolean dark) {
        return dark ? DARK_SURFACE : LIGHT_SURFACE;
    }

    public static int surfaceSecondary(boolean dark) {
        return dark ? DARK_SURFACE_SECONDARY : LIGHT_SURFACE_SECONDARY;
    }

    public static int textPrimary(boolean dark) {
        return dark ? DARK_TEXT_PRIMARY : LIGHT_TEXT_PRIMARY;
    }

    public static int textSecondary(boolean dark) {
        return dark ? DARK_TEXT_SECONDARY : LIGHT_TEXT_SECONDARY;
    }

    public static int accent(boolean dark) {
        return dark ? DARK_ACCENT : LIGHT_ACCENT;
    }

    public static int separator(boolean dark) {
        return dark ? DARK_SEPARATOR : LIGHT_SEPARATOR;
    }

    public static int incomingBubble(boolean dark) {
        return dark ? DARK_BUBBLE_INCOMING : LIGHT_BUBBLE_INCOMING;
    }

    public static int outgoingBubble(boolean dark) {
        return dark ? DARK_BUBBLE_OUTGOING : LIGHT_BUBBLE_OUTGOING;
    }

    public static int dp(Context context, float value) {
        return Math.round(value * context.getResources().getDisplayMetrics().density);
    }

    public static GradientDrawable roundedSurface(Context context, boolean dark, float radiusDp) {
        GradientDrawable drawable = new GradientDrawable();
        drawable.setColor(surface(dark));
        drawable.setCornerRadius(dp(context, radiusDp));
        return drawable;
    }
}

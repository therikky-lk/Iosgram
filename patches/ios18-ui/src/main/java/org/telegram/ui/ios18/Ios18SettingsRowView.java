/*
 * iOSgram starter overlay.
 * Copyright (C) 2026 iOSgram contributors.
 * SPDX-License-Identifier: GPL-2.0-or-later
 */
package org.telegram.ui.ios18;

import android.content.Context;
import android.graphics.Color;
import android.graphics.Typeface;
import android.graphics.drawable.GradientDrawable;
import android.view.Gravity;
import android.widget.LinearLayout;
import android.widget.TextView;

/** Grouped-settings row. The host screen supplies the actual action or toggle. */
public final class Ios18SettingsRowView extends LinearLayout {
    private final TextView iconView;
    private final TextView titleView;
    private final TextView valueView;
    private final TextView chevronView;
    private boolean darkMode;
    private boolean destructive;

    public Ios18SettingsRowView(Context context) {
        super(context);
        setOrientation(HORIZONTAL);
        setGravity(Gravity.CENTER_VERTICAL);
        setMinimumHeight(Ios18Tokens.dp(context, 52));
        setPadding(Ios18Tokens.dp(context, 14), Ios18Tokens.dp(context, 7),
                Ios18Tokens.dp(context, 14), Ios18Tokens.dp(context, 7));
        setFocusable(true);
        setClickable(true);

        iconView = new TextView(context);
        iconView.setTextSize(15);
        iconView.setGravity(Gravity.CENTER);
        iconView.setTextColor(Color.WHITE);
        LayoutParams iconParams = new LayoutParams(
                Ios18Tokens.dp(context, 28), Ios18Tokens.dp(context, 28));
        iconParams.rightMargin = Ios18Tokens.dp(context, 12);
        addView(iconView, iconParams);

        titleView = new TextView(context);
        titleView.setTextSize(16);
        titleView.setSingleLine(true);
        addView(titleView, new LayoutParams(0, LayoutParams.WRAP_CONTENT, 1f));

        valueView = new TextView(context);
        valueView.setTextSize(14);
        valueView.setSingleLine(true);
        LayoutParams valueParams = new LayoutParams(
                LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT);
        valueParams.leftMargin = Ios18Tokens.dp(context, 8);
        addView(valueView, valueParams);

        chevronView = new TextView(context);
        chevronView.setText("›");
        chevronView.setTextSize(24);
        chevronView.setGravity(Gravity.CENTER);
        LayoutParams chevronParams = new LayoutParams(
                Ios18Tokens.dp(context, 16), LayoutParams.WRAP_CONTENT);
        chevronParams.leftMargin = Ios18Tokens.dp(context, 4);
        addView(chevronView, chevronParams);

        setDarkMode(false);
    }

    public void bind(String title, String iconText, String value, boolean showChevron) {
        titleView.setText(title == null ? "" : title);
        iconView.setText(iconText == null ? "" : iconText);
        valueView.setText(value == null ? "" : value);
        valueView.setVisibility(value == null || value.isEmpty() ? GONE : VISIBLE);
        chevronView.setVisibility(showChevron ? VISIBLE : GONE);
        setContentDescription(title == null ? "" : title);
    }

    public void setIconColor(int color) {
        GradientDrawable d = new GradientDrawable();
        d.setCornerRadius(Ios18Tokens.dp(getContext(), 7));
        d.setColor(color);
        iconView.setBackground(d);
    }

    public void setDestructive(boolean destructive) {
        this.destructive = destructive;
        updateColors();
    }

    public void setDarkMode(boolean darkMode) {
        this.darkMode = darkMode;
        updateColors();
    }

    private void updateColors() {
        titleView.setTextColor(destructive ? (darkMode ? 0xFFFF453A : 0xFFFF3B30)
                : Ios18Tokens.textPrimary(darkMode));
        valueView.setTextColor(Ios18Tokens.textSecondary(darkMode));
        chevronView.setTextColor(Ios18Tokens.textSecondary(darkMode));
        if (iconView.getBackground() == null) {
            setIconColor(destructive ? 0xFFFF3B30 : Ios18Tokens.accent(darkMode));
        }
    }
}

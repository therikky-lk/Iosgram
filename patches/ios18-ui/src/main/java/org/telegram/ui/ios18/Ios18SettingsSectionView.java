/*
 * iOSgram starter overlay.
 * Copyright (C) 2026 iOSgram contributors.
 * SPDX-License-Identifier: GPL-2.0-or-later
 */
package org.telegram.ui.ios18;

import android.content.Context;
import android.graphics.drawable.GradientDrawable;
import android.view.View;
import android.widget.LinearLayout;
import android.widget.TextView;

/** A titled grouped-settings card with inset separators. */
public final class Ios18SettingsSectionView extends LinearLayout {
    private final TextView heading;
    private final LinearLayout rows;
    private boolean darkMode;

    public Ios18SettingsSectionView(Context context, String title) {
        super(context);
        setOrientation(VERTICAL);

        heading = new TextView(context);
        heading.setText(title == null ? "" : title);
        heading.setTextSize(13);
        heading.setAllCaps(true);
        heading.setPadding(Ios18Tokens.dp(context, 16), 0,
                Ios18Tokens.dp(context, 16), Ios18Tokens.dp(context, 8));
        addView(heading, new LayoutParams(
                LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT));

        rows = new LinearLayout(context);
        rows.setOrientation(VERTICAL);
        addView(rows, new LayoutParams(
                LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT));
        updateAppearance();
    }

    public void addRow(Ios18SettingsRowView row) {
        if (rows.getChildCount() > 0) {
            View separator = new View(getContext());
            LayoutParams params = new LayoutParams(
                    LayoutParams.MATCH_PARENT, Ios18Tokens.dp(getContext(), 1));
            params.leftMargin = Ios18Tokens.dp(getContext(), 54);
            separator.setBackgroundColor(Ios18Tokens.separator(darkMode));
            rows.addView(separator, params);
        }
        row.setDarkMode(darkMode);
        rows.addView(row, new LayoutParams(
                LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT));
    }

    public void setDarkMode(boolean darkMode) {
        this.darkMode = darkMode;
        updateAppearance();
        for (int i = 0; i < rows.getChildCount(); i++) {
            View child = rows.getChildAt(i);
            if (child instanceof Ios18SettingsRowView) {
                ((Ios18SettingsRowView) child).setDarkMode(darkMode);
            } else {
                child.setBackgroundColor(Ios18Tokens.separator(darkMode));
            }
        }
    }

    private void updateAppearance() {
        heading.setTextColor(Ios18Tokens.textSecondary(darkMode));
        GradientDrawable card = new GradientDrawable();
        card.setColor(Ios18Tokens.surface(darkMode));
        card.setCornerRadius(Ios18Tokens.dp(getContext(), Ios18Tokens.CARD_RADIUS_DP));
        rows.setBackground(card);
        setBackgroundColor(Ios18Tokens.background(darkMode));
    }
}

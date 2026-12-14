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
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.view.Gravity;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.LinearLayout;
import android.widget.TextView;

/**
 * Compact, reusable chat-list row. Use inside Telegram's existing virtualized
 * RecyclerView adapter; do not replace the production adapter with a ScrollView.
 */
public final class Ios18ChatRowView extends LinearLayout {
    private final FrameLayout avatarFrame;
    private final TextView avatarText;
    private final TextView titleView;
    private final TextView timeView;
    private final TextView previewView;
    private final TextView unreadView;
    private final View separator;
    private boolean darkMode;

    public Ios18ChatRowView(Context context) {
        super(context);
        setOrientation(HORIZONTAL);
        setGravity(Gravity.CENTER_VERTICAL);
        setPadding(Ios18Tokens.dp(context, 16), Ios18Tokens.dp(context, 9),
                Ios18Tokens.dp(context, 16), Ios18Tokens.dp(context, 9));
        setMinimumHeight(Ios18Tokens.dp(context, 72));
        setBackgroundResource(android.R.drawable.list_selector_background);
        setFocusable(true);
        setClickable(true);

        avatarFrame = new FrameLayout(context);
        LayoutParams avatarParams = new LayoutParams(
                Ios18Tokens.dp(context, 50), Ios18Tokens.dp(context, 50));
        avatarParams.rightMargin = Ios18Tokens.dp(context, 12);
        addView(avatarFrame, avatarParams);

        avatarText = new TextView(context);
        avatarText.setGravity(Gravity.CENTER);
        avatarText.setTextSize(17);
        avatarText.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        avatarFrame.addView(avatarText, new FrameLayout.LayoutParams(
                LayoutParams.MATCH_PARENT, LayoutParams.MATCH_PARENT));

        LinearLayout textColumn = new LinearLayout(context);
        textColumn.setOrientation(VERTICAL);
        textColumn.setGravity(Gravity.CENTER_VERTICAL);
        addView(textColumn, new LayoutParams(0, LayoutParams.WRAP_CONTENT, 1f));

        LinearLayout titleLine = new LinearLayout(context);
        titleLine.setOrientation(HORIZONTAL);
        titleLine.setGravity(Gravity.CENTER_VERTICAL);
        textColumn.addView(titleLine, new LayoutParams(
                LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT));

        titleView = new TextView(context);
        titleView.setTextSize(16);
        titleView.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        titleView.setSingleLine(true);
        titleView.setEllipsize(TextUtils.TruncateAt.END);
        titleLine.addView(titleView, new LayoutParams(0, LayoutParams.WRAP_CONTENT, 1f));

        timeView = new TextView(context);
        timeView.setTextSize(12);
        timeView.setSingleLine(true);
        LayoutParams timeParams = new LayoutParams(
                LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT);
        timeParams.leftMargin = Ios18Tokens.dp(context, 8);
        titleLine.addView(timeView, timeParams);

        LinearLayout previewLine = new LinearLayout(context);
        previewLine.setOrientation(HORIZONTAL);
        previewLine.setGravity(Gravity.CENTER_VERTICAL);
        LayoutParams previewLineParams = new LayoutParams(
                LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT);
        previewLineParams.topMargin = Ios18Tokens.dp(context, 4);
        textColumn.addView(previewLine, previewLineParams);

        previewView = new TextView(context);
        previewView.setTextSize(14);
        previewView.setSingleLine(true);
        previewView.setEllipsize(TextUtils.TruncateAt.END);
        previewLine.addView(previewView, new LayoutParams(0, LayoutParams.WRAP_CONTENT, 1f));

        unreadView = new TextView(context);
        unreadView.setTextSize(11);
        unreadView.setTypeface(Typeface.DEFAULT, Typeface.BOLD);
        unreadView.setGravity(Gravity.CENTER);
        unreadView.setMinWidth(Ios18Tokens.dp(context, 20));
        unreadView.setPadding(Ios18Tokens.dp(context, 6), Ios18Tokens.dp(context, 2),
                Ios18Tokens.dp(context, 6), Ios18Tokens.dp(context, 2));
        previewLine.addView(unreadView, new LayoutParams(
                LayoutParams.WRAP_CONTENT, Ios18Tokens.dp(context, 19)));

        separator = new View(context);
        LayoutParams separatorParams = new LayoutParams(
                LayoutParams.MATCH_PARENT, Ios18Tokens.dp(context, 1));
        separatorParams.leftMargin = Ios18Tokens.dp(context, 62);
        addView(separator, separatorParams);

        // The separator is overlaid at the bottom edge so row height remains stable.
        separator.setVisibility(GONE);
        setDarkMode(false);
    }

    public void bind(String title, String preview, String time, int unreadCount,
                     boolean muted, boolean verified, String initials) {
        titleView.setText(title == null ? "" : title);
        previewView.setText(preview == null ? "" : preview);
        timeView.setText(time == null ? "" : time);
        avatarText.setText(initials == null || initials.isEmpty()
                ? makeInitials(title) : initials);
        avatarFrame.setBackground(circleAvatar(title));
        unreadView.setText(unreadCount > 99 ? "99+" : String.valueOf(unreadCount));
        unreadView.setVisibility(unreadCount > 0 ? VISIBLE : GONE);
        unreadView.setBackground(pill(unreadCount > 0));
        titleView.setAlpha(muted ? 0.78f : 1f);
        timeView.setAlpha(muted ? 0.78f : 1f);
        setContentDescription(buildDescription(title, preview, unreadCount, muted));
    }

    public void setDarkMode(boolean darkMode) {
        this.darkMode = darkMode;
        titleView.setTextColor(Ios18Tokens.textPrimary(darkMode));
        timeView.setTextColor(Ios18Tokens.textSecondary(darkMode));
        previewView.setTextColor(Ios18Tokens.textSecondary(darkMode));
        separator.setBackgroundColor(Ios18Tokens.separator(darkMode));
        unreadView.setTextColor(Color.WHITE);
        unreadView.setBackground(pill(true));
        setBackgroundColor(Color.TRANSPARENT);
    }

    public void setAvatarDrawable(Drawable drawable) {
        avatarFrame.setBackground(drawable);
        avatarText.setVisibility(drawable == null ? VISIBLE : GONE);
    }

    private GradientDrawable circleAvatar(String key) {
        int[] colors = darkMode
                ? new int[] {0xFF3A506B, 0xFF5B496F, 0xFF3F665D, 0xFF6B5146}
                : new int[] {0xFF7895B2, 0xFF9B82B5, 0xFF70A394, 0xFFB18A72};
        int index = Math.abs(key == null ? 0 : key.hashCode()) % colors.length;
        GradientDrawable d = new GradientDrawable();
        d.setShape(GradientDrawable.OVAL);
        d.setColor(colors[index]);
        return d;
    }

    private GradientDrawable pill(boolean active) {
        GradientDrawable d = new GradientDrawable();
        d.setShape(GradientDrawable.RECTANGLE);
        d.setCornerRadius(Ios18Tokens.dp(getContext(), 10));
        d.setColor(active ? Ios18Tokens.accent(darkMode) : Ios18Tokens.surfaceSecondary(darkMode));
        return d;
    }

    private String makeInitials(String title) {
        if (title == null || title.trim().isEmpty()) return "?";
        String[] parts = title.trim().split("\\s+");
        if (parts.length == 1) return parts[0].substring(0, 1).toUpperCase();
        return (parts[0].substring(0, 1) + parts[1].substring(0, 1)).toUpperCase();
    }

    private String buildDescription(String title, String preview, int unread, boolean muted) {
        StringBuilder b = new StringBuilder();
        if (title != null) b.append(title);
        if (preview != null && !preview.isEmpty()) b.append(". ").append(preview);
        if (unread > 0) b.append(". ").append(unread).append(" unread messages");
        if (muted) b.append(". Muted");
        return b.toString();
    }
}

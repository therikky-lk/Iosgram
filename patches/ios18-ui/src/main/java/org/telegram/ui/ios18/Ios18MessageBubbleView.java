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

/**
 * Simple text-message presentation primitive.
 * Telegram message cells must continue to own media, reactions, replies,
 * forwarding, editing, delivery state, accessibility and click behavior.
 */
public final class Ios18MessageBubbleView extends LinearLayout {
    private final TextView messageView;
    private final TextView metadataView;
    private boolean darkMode;
    private boolean outgoing;

    public Ios18MessageBubbleView(Context context) {
        super(context);
        setOrientation(VERTICAL);
        setGravity(Gravity.START);
        setPadding(Ios18Tokens.dp(context, 12), Ios18Tokens.dp(context, 8),
                Ios18Tokens.dp(context, 12), Ios18Tokens.dp(context, 6));

        messageView = new TextView(context);
        messageView.setTextSize(16);
        messageView.setLineSpacing(Ios18Tokens.dp(context, 1), 1f);
        messageView.setIncludeFontPadding(false);
        addView(messageView, new LayoutParams(
                LayoutParams.WRAP_CONTENT, LayoutParams.WRAP_CONTENT));

        metadataView = new TextView(context);
        metadataView.setTextSize(11);
        metadataView.setGravity(Gravity.RIGHT);
        metadataView.setIncludeFontPadding(false);
        LayoutParams metaParams = new LayoutParams(
                LayoutParams.MATCH_PARENT, LayoutParams.WRAP_CONTENT);
        metaParams.topMargin = Ios18Tokens.dp(context, 4);
        addView(metadataView, metaParams);

        setMaxWidth(Ios18Tokens.dp(context, 304));
        updateAppearance();
    }

    private void setMaxWidth(int ignored) {
        // Width is controlled by the parent message-list cell. Kept as a
        // named hook to make the intended maximum explicit to integrators.
    }

    public void bind(CharSequence message, String time, boolean outgoing, boolean darkMode) {
        this.outgoing = outgoing;
        this.darkMode = darkMode;
        messageView.setText(message == null ? "" : message);
        metadataView.setText(time == null ? "" : time);
        updateAppearance();
    }

    private void updateAppearance() {
        int background = outgoing
                ? Ios18Tokens.outgoingBubble(darkMode)
                : Ios18Tokens.incomingBubble(darkMode);
        int foreground = outgoing ? Color.WHITE : Ios18Tokens.textPrimary(darkMode);
        GradientDrawable bubble = new GradientDrawable();
        bubble.setColor(background);
        bubble.setCornerRadius(Ios18Tokens.dp(getContext(), Ios18Tokens.CHAT_BUBBLE_RADIUS_DP));
        setBackground(bubble);
        messageView.setTextColor(foreground);
        metadataView.setTextColor(outgoing ? 0xCCFFFFFF : Ios18Tokens.textSecondary(darkMode));
        setGravity(outgoing ? Gravity.RIGHT : Gravity.LEFT);
        messageView.setTypeface(Typeface.DEFAULT, Typeface.NORMAL);
    }
}

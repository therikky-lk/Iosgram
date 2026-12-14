/*
 * iOSgram starter overlay.
 * Copyright (C) 2026 iOSgram contributors.
 * SPDX-License-Identifier: GPL-2.0-or-later
 */
package org.telegram.ui.ios18;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.text.InputType;
import android.view.Gravity;
import android.view.inputmethod.EditorInfo;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;

/**
 * Visual composer primitive only. Wire send, attachment, voice, bot and draft
 * behavior to Telegram's existing SendMessagesHelper / chat UI controllers.
 */
public final class Ios18ConversationComposerView extends LinearLayout {
    public interface OnSendListener {
        void onSend(String text);
    }

    private final TextView attachButton;
    private final EditText input;
    private final TextView sendButton;
    private OnSendListener sendListener;
    private boolean darkMode;

    public Ios18ConversationComposerView(Context context) {
        super(context);
        setOrientation(HORIZONTAL);
        setGravity(Gravity.BOTTOM | Gravity.CENTER_VERTICAL);
        setPadding(Ios18Tokens.dp(context, 10), Ios18Tokens.dp(context, 7),
                Ios18Tokens.dp(context, 10), Ios18Tokens.dp(context, 7));

        attachButton = new TextView(context);
        attachButton.setText("+");
        attachButton.setTextSize(27);
        attachButton.setGravity(Gravity.CENTER);
        attachButton.setContentDescription("Attach media");
        addView(attachButton, new LayoutParams(
                Ios18Tokens.dp(context, 40), Ios18Tokens.dp(context, 42)));

        input = new EditText(context);
        input.setTextSize(16);
        input.setSingleLine(false);
        input.setMaxLines(5);
        input.setMinHeight(Ios18Tokens.dp(context, 40));
        input.setPadding(Ios18Tokens.dp(context, 12), Ios18Tokens.dp(context, 8),
                Ios18Tokens.dp(context, 12), Ios18Tokens.dp(context, 8));
        input.setHint("Message");
        input.setInputType(InputType.TYPE_CLASS_TEXT | InputType.TYPE_TEXT_FLAG_CAP_SENTENCES
                | InputType.TYPE_TEXT_FLAG_MULTI_LINE);
        input.setImeOptions(EditorInfo.IME_ACTION_NONE);
        LayoutParams inputParams = new LayoutParams(0, LayoutParams.WRAP_CONTENT, 1f);
        inputParams.leftMargin = Ios18Tokens.dp(context, 5);
        inputParams.rightMargin = Ios18Tokens.dp(context, 5);
        addView(input, inputParams);

        sendButton = new TextView(context);
        sendButton.setText("↑");
        sendButton.setTextSize(23);
        sendButton.setTypeface(null, android.graphics.Typeface.BOLD);
        sendButton.setGravity(Gravity.CENTER);
        sendButton.setContentDescription("Send message");
        addView(sendButton, new LayoutParams(
                Ios18Tokens.dp(context, 40), Ios18Tokens.dp(context, 42)));

        sendButton.setOnClickListener(v -> sendCurrentText());
        input.setOnEditorActionListener((v, actionId, event) -> {
            if (actionId == EditorInfo.IME_ACTION_SEND) {
                sendCurrentText();
                return true;
            }
            return false;
        });
        updateAppearance();
    }

    public EditText getInputView() {
        return input;
    }

    public void setOnSendListener(OnSendListener listener) {
        sendListener = listener;
    }

    public void setDarkMode(boolean darkMode) {
        this.darkMode = darkMode;
        updateAppearance();
    }

    private void sendCurrentText() {
        String value = input.getText() == null ? "" : input.getText().toString().trim();
        if (value.isEmpty() || sendListener == null) {
            return;
        }
        sendListener.onSend(value);
        input.setText("");
    }

    private void updateAppearance() {
        int background = Ios18Tokens.surface(darkMode);
        int foreground = Ios18Tokens.textPrimary(darkMode);
        int accent = Ios18Tokens.accent(darkMode);
        setBackgroundColor(Ios18Tokens.background(darkMode));
        attachButton.setTextColor(accent);
        sendButton.setTextColor(Color.WHITE);
        GradientDrawable send = new GradientDrawable();
        send.setShape(GradientDrawable.OVAL);
        send.setColor(accent);
        sendButton.setBackground(send);
        input.setTextColor(foreground);
        input.setHintTextColor(Ios18Tokens.textSecondary(darkMode));
        GradientDrawable field = new GradientDrawable();
        field.setColor(background);
        field.setCornerRadius(Ios18Tokens.dp(getContext(), 18));
        field.setStroke(Ios18Tokens.dp(getContext(), 1), Ios18Tokens.separator(darkMode));
        input.setBackground(field);
    }
}

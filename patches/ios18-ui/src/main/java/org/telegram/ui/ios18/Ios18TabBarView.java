/*
 * iOSgram starter overlay.
 * Copyright (C) 2026 iOSgram contributors.
 * SPDX-License-Identifier: GPL-2.0-or-later
 */
package org.telegram.ui.ios18;

import android.content.Context;
import android.graphics.Canvas;
import android.graphics.Paint;
import android.graphics.Path;
import android.graphics.RectF;
import android.graphics.drawable.ColorDrawable;
import android.view.Gravity;
import android.view.View;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

/**
 * An isolated iOS 18-inspired bottom tab bar.
 *
 * Integration is intentionally left to the host app so navigation destinations
 * can be connected to Telegram's real fragment stack without guessing.
 */
public final class Ios18TabBarView extends LinearLayout {
    public enum Tab {
        CHATS("Chats"),
        CONTACTS("Contacts"),
        CALLS("Calls"),
        SETTINGS("Settings");

        final String label;

        Tab(String label) {
            this.label = label;
        }
    }

    public interface OnTabSelectedListener {
        void onTabSelected(Tab tab);
    }

    private final List<TabItem> tabItems = new ArrayList<>();
    private View separator;
    private LinearLayout tabsRow;
    private Tab selectedTab = Tab.CHATS;
    private boolean darkMode;
    private OnTabSelectedListener listener;

    public Ios18TabBarView(Context context) {
        super(context);
        init();
    }

    private void init() {
        setOrientation(VERTICAL);
        setClipChildren(false);
        setClipToPadding(false);
        setBackground(new ColorDrawable(Ios18Tokens.surface(false)));

        separator = new View(getContext());
        separator.setBackgroundColor(Ios18Tokens.separator(false));
        addView(separator, new LayoutParams(LayoutParams.MATCH_PARENT, Math.max(1, Ios18Tokens.dp(getContext(), 1f))));

        tabsRow = new LinearLayout(getContext());
        tabsRow.setOrientation(HORIZONTAL);
        tabsRow.setGravity(Gravity.CENTER);
        addView(tabsRow, new LayoutParams(LayoutParams.MATCH_PARENT, Ios18Tokens.dp(getContext(), Ios18Tokens.TAB_BAR_HEIGHT_DP)));

        for (Tab tab : Tab.values()) {
            addTab(tab);
        }
        updateColorsAndSelection();
    }

    private void addTab(final Tab tab) {
        final LinearLayout item = new LinearLayout(getContext());
        item.setOrientation(VERTICAL);
        item.setGravity(Gravity.CENTER);
        item.setPadding(0, Ios18Tokens.dp(getContext(), 6f), 0, Ios18Tokens.dp(getContext(), 4f));
        item.setFocusable(true);
        item.setClickable(true);
        item.setContentDescription(tab.label);
        item.setOnClickListener(new OnClickListener() {
            @Override
            public void onClick(View view) {
                setSelectedTab(tab, true);
            }
        });

        TabGlyph glyph = new TabGlyph(getContext(), tab);
        LayoutParams iconParams = new LayoutParams(
                Ios18Tokens.dp(getContext(), 24f),
                Ios18Tokens.dp(getContext(), 24f)
        );
        item.addView(glyph, iconParams);

        TextView label = new TextView(getContext());
        label.setText(tab.label);
        label.setTextSize(10.5f);
        label.setGravity(Gravity.CENTER);
        label.setIncludeFontPadding(false);
        LayoutParams labelParams = new LayoutParams(
                LayoutParams.WRAP_CONTENT,
                Ios18Tokens.dp(getContext(), 16f)
        );
        labelParams.topMargin = Ios18Tokens.dp(getContext(), 3f);
        item.addView(label, labelParams);

        LayoutParams itemParams = new LayoutParams(0, LayoutParams.MATCH_PARENT, 1f);
        tabsRow.addView(item, itemParams);
        tabItems.add(new TabItem(tab, item, glyph, label));
    }

    public void setOnTabSelectedListener(OnTabSelectedListener listener) {
        this.listener = listener;
    }

    public Tab getSelectedTab() {
        return selectedTab;
    }

    public void setSelectedTab(Tab tab) {
        setSelectedTab(tab, false);
    }

    public void setSelectedTab(Tab tab, boolean notify) {
        if (tab == null) {
            return;
        }
        boolean changed = selectedTab != tab;
        selectedTab = tab;
        updateColorsAndSelection();
        if (notify && changed && listener != null) {
            listener.onTabSelected(tab);
        }
    }

    public void setDarkMode(boolean darkMode) {
        if (this.darkMode == darkMode) {
            return;
        }
        this.darkMode = darkMode;
        updateColorsAndSelection();
    }

    private void updateColorsAndSelection() {
        if (tabsRow == null) {
            return;
        }
        setBackground(new ColorDrawable(Ios18Tokens.surface(darkMode)));
        if (separator != null) {
            separator.setBackgroundColor(Ios18Tokens.separator(darkMode));
        }
        for (TabItem tabItem : tabItems) {
            boolean selected = tabItem.tab == selectedTab;
            int color = selected ? Ios18Tokens.accent(darkMode) : Ios18Tokens.textSecondary(darkMode);
            tabItem.item.setSelected(selected);
            tabItem.glyph.setSelected(selected);
            tabItem.glyph.setTintColor(color);
            tabItem.label.setTextColor(color);
        }
        invalidate();
    }

    private static final class TabItem {
        final Tab tab;
        final LinearLayout item;
        final TabGlyph glyph;
        final TextView label;

        TabItem(Tab tab, LinearLayout item, TabGlyph glyph, TextView label) {
            this.tab = tab;
            this.item = item;
            this.glyph = glyph;
            this.label = label;
        }
    }

    private static final class TabGlyph extends View {
        private final Tab tab;
        private final Paint paint = new Paint(Paint.ANTI_ALIAS_FLAG);
        private final Path path = new Path();
        private final RectF rect = new RectF();
        private int tintColor = 0xFF8E8E93;
        private boolean selected;

        TabGlyph(Context context, Tab tab) {
            super(context);
            this.tab = tab;
            setImportantForAccessibility(IMPORTANT_FOR_ACCESSIBILITY_NO);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(1.8f);
            paint.setStrokeCap(Paint.Cap.ROUND);
            paint.setStrokeJoin(Paint.Join.ROUND);
        }

        void setTintColor(int color) {
            tintColor = color;
            invalidate();
        }

        void setSelected(boolean selected) {
            this.selected = selected;
            invalidate();
        }

        @Override
        protected void onDraw(Canvas canvas) {
            super.onDraw(canvas);
            float scale = Math.min(getWidth(), getHeight()) / 24f;
            canvas.save();
            canvas.translate((getWidth() - 24f * scale) / 2f, (getHeight() - 24f * scale) / 2f);
            canvas.scale(scale, scale);

            paint.setColor(tintColor);
            paint.setStyle(Paint.Style.STROKE);
            paint.setStrokeWidth(selected ? 2.0f : 1.75f);

            switch (tab) {
                case CHATS:
                    drawChats(canvas);
                    break;
                case CONTACTS:
                    drawContacts(canvas);
                    break;
                case CALLS:
                    drawCalls(canvas);
                    break;
                case SETTINGS:
                    drawSettings(canvas);
                    break;
            }
            canvas.restore();
        }

        private void drawChats(Canvas canvas) {
            path.reset();
            path.moveTo(5f, 4.5f);
            path.quadTo(3f, 4.5f, 3f, 6.5f);
            path.lineTo(3f, 16f);
            path.quadTo(3f, 18f, 5f, 18f);
            path.lineTo(8f, 18f);
            path.lineTo(8f, 21f);
            path.lineTo(12f, 18f);
            path.lineTo(19f, 18f);
            path.quadTo(21f, 18f, 21f, 16f);
            path.lineTo(21f, 6.5f);
            path.quadTo(21f, 4.5f, 19f, 4.5f);
            path.close();
            canvas.drawPath(path, paint);
            canvas.drawLine(7f, 9f, 17f, 9f, paint);
            canvas.drawLine(7f, 13f, 14f, 13f, paint);
        }

        private void drawContacts(Canvas canvas) {
            canvas.drawCircle(9f, 8f, 3f, paint);
            canvas.drawCircle(17f, 9f, 2.3f, paint);
            rect.set(3.5f, 13f, 14.5f, 22f);
            canvas.drawArc(rect, 180f, 180f, false, paint);
            rect.set(13.5f, 14f, 21.5f, 21.5f);
            canvas.drawArc(rect, 190f, 160f, false, paint);
        }

        private void drawCalls(Canvas canvas) {
            path.reset();
            path.moveTo(7f, 3.5f);
            path.cubicTo(5.8f, 3.5f, 4.5f, 4.8f, 4.8f, 6.2f);
            path.cubicTo(6f, 12.5f, 11.5f, 18f, 17.8f, 19.2f);
            path.cubicTo(19.2f, 19.5f, 20.5f, 18.2f, 20.5f, 17f);
            path.lineTo(20.5f, 14.5f);
            path.lineTo(15.8f, 12.8f);
            path.lineTo(14.2f, 15f);
            path.cubicTo(11.8f, 13.8f, 10.2f, 12.2f, 9f, 9.8f);
            path.lineTo(11.2f, 8.2f);
            path.lineTo(9.5f, 3.5f);
            path.close();
            canvas.drawPath(path, paint);
        }

        private void drawSettings(Canvas canvas) {
            canvas.drawCircle(12f, 12f, 3.2f, paint);
            for (int i = 0; i < 8; i++) {
                double angle = Math.PI * 2d * i / 8d;
                float x1 = 12f + (float) Math.cos(angle) * 5.2f;
                float y1 = 12f + (float) Math.sin(angle) * 5.2f;
                float x2 = 12f + (float) Math.cos(angle) * 8.3f;
                float y2 = 12f + (float) Math.sin(angle) * 8.3f;
                canvas.drawLine(x1, y1, x2, y2, paint);
            }
            canvas.drawCircle(12f, 12f, 9.3f, paint);
        }
    }
}

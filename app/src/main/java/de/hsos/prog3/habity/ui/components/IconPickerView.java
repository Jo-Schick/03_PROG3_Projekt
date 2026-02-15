/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.ui.components;

import android.content.Context;
import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.AttributeSet;
import android.util.TypedValue;
import android.widget.HorizontalScrollView;
import android.widget.ImageView;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;

import de.hsos.prog3.habity.domain.HabitIcon;
import de.hsos.prog3.habity.util.UiUtil;

public class IconPickerView extends HorizontalScrollView {

    private final LinearLayout container;
    private OnIconSelectedListener listener;
    private HabitIcon selectedIcon;

    public IconPickerView(Context context) {
        this(context, null);
    }

    public IconPickerView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);

        setHorizontalScrollBarEnabled(false);

        container = new LinearLayout(context);
        container.setOrientation(LinearLayout.HORIZONTAL);
        addView(container);

        build();
    }

    private void build() {

        for (HabitIcon icon : HabitIcon.values()) {

            ImageView iv = new ImageView(getContext());

            int size = UiUtil.dp(getContext(), 48);
            int margin = UiUtil.dp(getContext(), 6);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(size, size);
            params.setMargins(margin, 0, margin, 0);

            iv.setLayoutParams(params);
            iv.setImageResource(icon.getResId());

            int padding = UiUtil.dp(getContext(), 10);
            iv.setPadding(padding, padding, padding, padding);

            GradientDrawable bg = new GradientDrawable();
            bg.setShape(GradientDrawable.RECTANGLE);
            bg.setCornerRadius(UiUtil.dp(getContext(), 8));

            TypedValue tv = new TypedValue();
            getContext().getTheme().resolveAttribute(com.google.android.material.R.attr.colorOutline, tv, true);

            bg.setColor(tv.data);

            int strokeWidth = UiUtil.dp(getContext(), 3);
            bg.setStroke(strokeWidth, Color.TRANSPARENT);

            iv.setBackground(bg);

            iv.setOnClickListener(v -> {
                selectedIcon = icon;
                updateSelection();
                if (listener != null) {
                    listener.onIconSelected(icon);
                }
            });

            container.addView(iv);
        }
    }

    private void updateSelection() {

        int strokeWidth = UiUtil.dp(getContext(), 3);

        TypedValue tv = new TypedValue();
        getContext().getTheme().resolveAttribute(com.google.android.material.R.attr.colorOnSurface, tv, true);
        int strokeColor = tv.data;

        for (int i = 0; i < container.getChildCount(); i++) {

            ImageView child = (ImageView) container.getChildAt(i);
            GradientDrawable bg = (GradientDrawable) child.getBackground();

            HabitIcon icon = HabitIcon.values()[i];

            if (icon == selectedIcon) {
                bg.setStroke(strokeWidth, strokeColor);
            } else {
                bg.setStroke(strokeWidth, Color.TRANSPARENT);
            }
        }
    }

    public void setOnIconSelectedListener(OnIconSelectedListener listener) {
        this.listener = listener;
    }

    public void setSelectedIcon(HabitIcon icon) {
        this.selectedIcon = icon;
        updateSelection();
    }

    public interface OnIconSelectedListener {
        void onIconSelected(HabitIcon icon);
    }
}
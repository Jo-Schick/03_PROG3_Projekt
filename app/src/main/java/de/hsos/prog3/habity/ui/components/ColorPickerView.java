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
import android.view.View;
import android.widget.HorizontalScrollView;
import android.widget.LinearLayout;

import androidx.annotation.Nullable;

import de.hsos.prog3.habity.domain.HabitColor;
import de.hsos.prog3.habity.util.UiUtil;

public class ColorPickerView extends HorizontalScrollView {

    private final LinearLayout container;
    private OnColorSelectedListener listener;
    private HabitColor selectedColor;

    public ColorPickerView(Context context) {
        this(context, null);
    }

    public ColorPickerView(Context context, @Nullable AttributeSet attrs) {
        super(context, attrs);

        setHorizontalScrollBarEnabled(false);

        container = new LinearLayout(context);
        container.setOrientation(LinearLayout.HORIZONTAL);
        addView(container);

        build();
    }

    private void build() {

        for (HabitColor color : HabitColor.values()) {

            View circle = new View(getContext());

            int size = UiUtil.dp(getContext(), 40);
            int margin = UiUtil.dp(getContext(), 6);

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(size, size);
            params.setMargins(margin, 0, margin, 0);

            circle.setLayoutParams(params);

            int strokeWidth = UiUtil.dp(getContext(), 3);

            GradientDrawable bg = new GradientDrawable();
            bg.setShape(GradientDrawable.RECTANGLE);
            bg.setCornerRadius(UiUtil.dp(getContext(), 10));
            bg.setColor(Color.parseColor(color.getHex()));
            bg.setStroke(strokeWidth, Color.TRANSPARENT);

            circle.setBackground(bg);

            circle.setOnClickListener(v -> {
                selectedColor = color;
                updateSelection();
                if (listener != null) {
                    listener.onColorSelected(color);
                }
            });

            container.addView(circle);
        }
    }

    private void updateSelection() {

        int strokeWidth = UiUtil.dp(getContext(), 3);

        TypedValue tv = new TypedValue();
        getContext().getTheme().resolveAttribute(com.google.android.material.R.attr.colorOnSurface, tv, true);
        int strokeColor = tv.data;

        for (int i = 0; i < container.getChildCount(); i++) {

            View child = container.getChildAt(i);
            GradientDrawable bg = (GradientDrawable) child.getBackground();

            HabitColor color = HabitColor.values()[i];

            if (color == selectedColor) {
                bg.setStroke(strokeWidth, strokeColor);
            } else {
                bg.setStroke(strokeWidth, Color.TRANSPARENT);
            }
        }
    }

    public void setSelectedColor(HabitColor color) {
        this.selectedColor = color;
        updateSelection();
    }

    public void setOnColorSelectedListener(OnColorSelectedListener listener) {
        this.listener = listener;
    }

    public interface OnColorSelectedListener {
        void onColorSelected(HabitColor color);
    }
}
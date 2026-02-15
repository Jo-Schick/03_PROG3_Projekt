/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.ui.habitlist;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

import de.hsos.prog3.habity.R;
import de.hsos.prog3.habity.data.entity.ProgressEntity;
import de.hsos.prog3.habity.util.UiUtil;

public class ListAdapter extends RecyclerView.Adapter<ListAdapter.HabitViewHolder> {

    private final List<ListUiModel> habits = new ArrayList<>();
    private OnHabitListener listener;

    public void setOnHabitListener(OnHabitListener listener) {
        this.listener = listener;
    }

    public void setHabits(List<ListUiModel> newHabits) {
        habits.clear();
        habits.addAll(newHabits);
        notifyDataSetChanged();
    }

    @NonNull
    @Override
    public HabitViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        return new HabitViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.list_card, parent, false));
    }

    @Override
    public void onBindViewHolder(@NonNull HabitViewHolder holder, int position) {
        holder.bind(habits.get(position));
    }

    @Override
    public int getItemCount() {
        return habits.size();
    }

    public interface OnHabitListener {
        void onHabitCheckClicked(long habitId);

        void onHabitClicked(long habitId);
    }

    class HabitViewHolder extends RecyclerView.ViewHolder {

        TextView title;
        ImageView icon;
        ImageButton checkButton;
        GridLayout grid;
        LinearLayout segments;

        HabitViewHolder(@NonNull View itemView) {
            super(itemView);
            title = itemView.findViewById(R.id.tv_title);
            icon = itemView.findViewById(R.id.iv_icon);
            checkButton = itemView.findViewById(R.id.btn_check);
            grid = itemView.findViewById(R.id.progress_grid);
            segments = itemView.findViewById(R.id.progress_segments);
        }

        void bind(ListUiModel ui) {

            title.setText(ui.title);

            buildIcons(ui);
            buildSegments(ui);
            fillGrid(ui);

            checkButton.setOnClickListener(v -> {

                if (listener != null) {
                    listener.onHabitCheckClicked(ui.id);
                }
            });

            itemView.setOnClickListener(v -> {
                if (listener != null) {
                    listener.onHabitClicked(ui.id);
                }
            });

        }

        void buildIcons(ListUiModel ui) {
            if (ui.iconRes != 0) {
                icon.setImageResource(ui.iconRes);
            }

            GradientDrawable iconBg = new GradientDrawable();
            iconBg.setShape(GradientDrawable.RECTANGLE);
            iconBg.setCornerRadius(UiUtil.dp(itemView.getContext(), 10));
            iconBg.setColor(Color.parseColor(ui.color));
            iconBg.setAlpha(140);

            icon.setBackground(iconBg);
        }

        void buildSegments(ListUiModel ui) {

            segments.removeAllViews();

            for (int i = 0; i < ui.targetPerDay; i++) {

                View bar = new View(itemView.getContext());

                LinearLayout.LayoutParams p = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT, 1f);
                p.setMargins(4, 0, 4, 0);
                bar.setLayoutParams(p);

                GradientDrawable bg = new GradientDrawable();
                bg.setCornerRadius(UiUtil.dp(itemView.getContext(), 4));

                if (i < ui.todayCount) {
                    bg.setColor(Color.parseColor(ui.color));
                } else {
                    TypedValue tv = new TypedValue();
                    itemView.getContext().getTheme().resolveAttribute(com.google.android.material.R.attr.colorOutline, tv, true);
                    bg.setColor(tv.data);
                }

                bar.setBackground(bg);
                segments.addView(bar);
            }
        }

        void fillGrid(ListUiModel ui) {

            grid.removeAllViews();

            int availableWidth = grid.getWidth();
            if (availableWidth == 0) {
                grid.post(() -> fillGrid(ui));
                return;
            }

            int cellSize = UiUtil.dp(itemView.getContext(), 12);
            int spacing = UiUtil.dp(itemView.getContext(), 3);

            int columns = Math.max(1, availableWidth / (cellSize + spacing));
            int rows = 5;
            int totalCells = columns * rows;

            grid.setColumnCount(columns);
            grid.setRowCount(rows);

            LocalDate today = LocalDate.now();

            for (int i = 0; i < totalCells; i++) {

                int row = i / columns;
                int col = i % columns;

                int daysFromToday = (columns - 1 - col) * rows + (rows - 1 - row);

                LocalDate date = today.minusDays(daysFromToday);

                ProgressEntity progress = ui.progressMap.get(date);

                float ratio = 0f;

                if (progress != null && progress.targetAtThatDay > 0) {
                    ratio = Math.min(1f, (float) progress.count / progress.targetAtThatDay);
                }

                GradientDrawable bg = new GradientDrawable();
                bg.setCornerRadius(cellSize / 3f);

                if (ratio == 0f) {
                    TypedValue tv = new TypedValue();
                    itemView.getContext().getTheme().resolveAttribute(com.google.android.material.R.attr.colorOutline, tv, true);
                    bg.setColor(tv.data);
                } else {
                    int baseColor = Color.parseColor(ui.color);
                    int alpha = (int) (255 * ratio);

                    bg.setColor(Color.argb(alpha, Color.red(baseColor), Color.green(baseColor), Color.blue(baseColor)));
                }

                View square = new View(itemView.getContext());

                GridLayout.LayoutParams p = new GridLayout.LayoutParams(GridLayout.spec(GridLayout.UNDEFINED, 1f), GridLayout.spec(GridLayout.UNDEFINED, 1f));

                p.width = cellSize;
                p.height = cellSize;
                p.setMargins(spacing / 2, spacing / 2, spacing / 2, spacing / 2);

                square.setLayoutParams(p);
                square.setBackground(bg);

                grid.addView(square);
            }
        }
    }
}
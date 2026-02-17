/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.ui.detail;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.os.Bundle;
import android.view.Gravity;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.GridLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import java.time.DayOfWeek;
import java.time.LocalDate;
import java.time.YearMonth;
import java.util.Map;

import de.hsos.prog3.habity.R;
import de.hsos.prog3.habity.data.entity.ProgressEntity;
import de.hsos.prog3.habity.domain.Habit;
import de.hsos.prog3.habity.ui.edit.EditFragment;
import de.hsos.prog3.habity.util.UiUtil;

/**
 * Fragment zur Anzeige einer einzelnen Gewohnheit
 * mit Tages-, Wochen- und Monatsübersicht.
 */
public class DetailFragment extends Fragment {

    private static final String ARG_ID = "habit_id";
    private DetailViewModel viewModel;
    private ImageView ivIcon;
    private TextView tvTitle;
    private ImageButton btnEdit;
    private LinearLayout segments;
    private GridLayout weeklyGrid;
    private GridLayout monthlyHeader;
    private GridLayout monthlyGrid;

    /**
     * Erstellt eine neue Instanz des DetailFragments.
     *
     * @param id ID der Gewohnheit
     * @return neue Fragment-Instanz
     */
    public static DetailFragment newInstance(long id) {
        DetailFragment f = new DetailFragment();
        Bundle b = new Bundle();
        b.putLong(ARG_ID, id);
        f.setArguments(b);
        return f;
    }

    /**
     * Initialisiert Layout, ViewModel und UI-Elemente.
     *
     * @param inflater  LayoutInflater
     * @param container Parent-Container
     * @param savedInstanceState gespeicherter Zustand
     * @return erzeugte View
     */
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_detail, container, false);

        long habitId = getArguments().getLong(ARG_ID);

        viewModel = new ViewModelProvider(this, new DetailViewModelFactory(requireContext(), habitId)).get(DetailViewModel.class);

        ivIcon = view.findViewById(R.id.iv_icon);
        tvTitle = view.findViewById(R.id.tv_title);
        btnEdit = view.findViewById(R.id.btn_edit);
        segments = view.findViewById(R.id.progress_segments);
        weeklyGrid = view.findViewById(R.id.weekly_grid);
        monthlyHeader = view.findViewById(R.id.monthly_header);
        monthlyGrid = view.findViewById(R.id.monthly_grid);

        observe();

        btnEdit.setOnClickListener(v -> {

            requireActivity().getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, EditFragment.newInstance(habitId)).addToBackStack("edit").commit();
        });

        return view;
    }

    /**
     * Registriert Observer für Habit- und Fortschrittsdaten.
     */
    private void observe() {

        viewModel.getHabit().observe(getViewLifecycleOwner(), habit -> {
            if (habit == null) return;

            tvTitle.setText(habit.getTitle());
            styleIcon(habit);
        });

        viewModel.getProgressMap().observe(getViewLifecycleOwner(), map -> {
            Habit habit = viewModel.getHabit().getValue();
            if (habit == null) return;

            buildTodaySegments(habit, map);
            buildWeekly(habit, map);
            buildMonthly(habit, map);
        });
    }

    /**
     * Baut die Segmentanzeige für den heutigen Fortschritt.
     *
     * @param habit Gewohnheit
     * @param map   Fortschrittsdaten
     */
    private void buildTodaySegments(Habit habit, Map<LocalDate, ProgressEntity> map) {

        segments.removeAllViews();

        LocalDate today = LocalDate.now();

        int todayCount = 0;

        ProgressEntity p = map.get(today);
        if (p != null) {
            todayCount = p.count;
        }

        for (int i = 0; i < habit.getTargetPerDay(); i++) {

            View bar = new View(requireContext());

            LinearLayout.LayoutParams lp = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT, 1f);

            lp.setMargins(UiUtil.dp(requireContext(), 4), 0, UiUtil.dp(requireContext(), 4), 0);
            bar.setLayoutParams(lp);

            GradientDrawable bg = new GradientDrawable();
            bg.setCornerRadius(UiUtil.dp(requireContext(), 4));

            if (i < todayCount) {
                bg.setColor(Color.parseColor(habit.getColor().getHex()));
            } else {
                bg.setColor(Color.GRAY);
            }

            bar.setBackground(bg);
            segments.addView(bar);
        }
    }

    /**
     * Erstellt die Wochenübersicht als Grid.
     *
     * @param habit Gewohnheit
     * @param map   Fortschrittsdaten
     */
    private void buildWeekly(Habit habit, Map<LocalDate, ProgressEntity> map) {

        weeklyGrid.removeAllViews();

        int columns = 7;
        int rows = habit.getTargetPerDay() + 1;

        weeklyGrid.setColumnCount(columns);
        weeklyGrid.setRowCount(rows);

        LocalDate today = LocalDate.now();
        LocalDate monday = today.with(DayOfWeek.MONDAY);

        String[] weekdays = {"Mo", "Di", "Mi", "Do", "Fr", "Sa", "So"};

        for (int col = 0; col < columns; col++) {

            LocalDate date = monday.plusDays(col);

            TextView label = new TextView(requireContext());
            label.setText(weekdays[col]);
            label.setGravity(Gravity.CENTER);
            label.setTextSize(14f);

            GridLayout.LayoutParams labelParams = new GridLayout.LayoutParams(GridLayout.spec(0),
                    GridLayout.spec(col, 1f));

            labelParams.width = 0;
            labelParams.height = ViewGroup.LayoutParams.WRAP_CONTENT;
            labelParams.setMargins(0, 0, 0, UiUtil.dp(requireContext(), 6));

            label.setLayoutParams(labelParams);

            if (date.equals(today)) {
                label.setPaintFlags(label.getPaintFlags() | android.graphics.Paint.UNDERLINE_TEXT_FLAG);
            }

            weeklyGrid.addView(label);

            int count = 0;
            ProgressEntity p = map.get(date);
            if (p != null) count = p.count;

            for (int row = 0; row < habit.getTargetPerDay(); row++) {

                boolean active = (habit.getTargetPerDay() - 1 - row) < count;

                View square = new View(requireContext());

                GridLayout.LayoutParams lp = new GridLayout.LayoutParams(GridLayout.spec(row + 1),
                        GridLayout.spec(col, 1f));

                lp.width = 0;
                lp.height = UiUtil.dp(requireContext(), 24);
                lp.setMargins(UiUtil.dp(requireContext(), 6), UiUtil.dp(requireContext(), 2), UiUtil.dp(requireContext(), 6), UiUtil.dp(requireContext(), 2));

                square.setLayoutParams(lp);

                GradientDrawable bg = new GradientDrawable();
                bg.setCornerRadius(UiUtil.dp(requireContext(), 4));

                if (active) {
                    bg.setColor(Color.parseColor(habit.getColor().getHex()));
                } else {
                    bg.setColor(Color.GRAY);
                }

                square.setBackground(bg);
                weeklyGrid.addView(square);
            }
        }
    }

    /**
     * Erstellt die Monatsübersicht als Kalender-Raster.
     *
     * @param habit Gewohnheit
     * @param map   Fortschrittsdaten
     */
    private void buildMonthly(Habit habit, Map<LocalDate, ProgressEntity> map) {

        monthlyGrid.removeAllViews();
        monthlyHeader.removeAllViews();

        int columns = 7;
        monthlyGrid.setColumnCount(columns);
        monthlyHeader.setColumnCount(columns);

        LocalDate today = LocalDate.now();
        YearMonth ym = YearMonth.from(today);

        LocalDate first = ym.atDay(1);
        int length = ym.lengthOfMonth();

        int offset = first.getDayOfWeek().getValue() - 1;

        int total = offset + length;
        int rows = (int) Math.ceil(total / 7.0);

        monthlyGrid.setRowCount(rows);

        String[] weekdays = {"Mo", "Di", "Mi", "Do", "Fr", "Sa", "So"};

        for (int col = 0; col < columns; col++) {

            TextView tv = new TextView(requireContext());
            tv.setText(weekdays[col]);
            tv.setGravity(Gravity.CENTER);
            tv.setTextSize(16f);

            GridLayout.LayoutParams lp = new GridLayout.LayoutParams(GridLayout.spec(0), GridLayout.spec(col, 1f));

            lp.width = 0;
            lp.height = ViewGroup.LayoutParams.WRAP_CONTENT;

            tv.setLayoutParams(lp);

            monthlyHeader.addView(tv);
        }

        monthlyGrid.post(() -> {

            int availableWidth = monthlyGrid.getWidth();
            int spacing = UiUtil.dp(requireContext(), 2) * 2;
            int cellSize = (availableWidth - (columns * spacing)) / columns;

            for (int i = 0; i < rows * 7; i++) {

                View cell = new View(requireContext());

                GridLayout.LayoutParams lp = new GridLayout.LayoutParams(GridLayout.spec(i / 7), GridLayout.spec(i % 7));

                lp.width = cellSize;
                lp.height = cellSize;
                lp.setMargins(UiUtil.dp(requireContext(), 2), UiUtil.dp(requireContext(), 2), UiUtil.dp(requireContext(), 2), UiUtil.dp(requireContext(), 2));

                cell.setLayoutParams(lp);

                if (i < offset || i >= offset + length) {
                    cell.setAlpha(0f);
                    monthlyGrid.addView(cell);
                    continue;
                }

                int day = i - offset + 1;
                LocalDate date = ym.atDay(day);

                float ratio = 0f;

                ProgressEntity p = map.get(date);
                if (p != null && p.targetAtThatDay > 0) {
                    ratio = Math.min(1f, (float) p.count / p.targetAtThatDay);
                }

                GradientDrawable bg = new GradientDrawable();
                bg.setCornerRadius(UiUtil.dp(requireContext(), 4));

                if (ratio == 0f) {
                    bg.setColor(Color.GRAY);
                } else {
                    int base = Color.parseColor(habit.getColor().getHex());
                    int alpha = (int) (255 * ratio);

                    bg.setColor(Color.argb(alpha, Color.red(base), Color.green(base), Color.blue(base)));
                }

                cell.setBackground(bg);

                monthlyGrid.addView(cell);
            }
        });
    }

    /**
     * Setzt Icon und Hintergrundfarbe der Gewohnheit.
     *
     * @param habit Gewohnheit
     */
    private void styleIcon(Habit habit) {

        ivIcon.setImageResource(habit.getIcon().getResId());

        GradientDrawable iconBg = new GradientDrawable();
        iconBg.setShape(GradientDrawable.RECTANGLE);
        iconBg.setCornerRadius(UiUtil.dp(requireContext(), 10));
        iconBg.setColor(Color.parseColor(habit.getColor().getHex()));
        iconBg.setAlpha(140);

        ivIcon.setBackground(iconBg);
    }

    /**
     * Lädt die Daten beim Zurückkehren zum Fragment neu.
     */
    @Override
    public void onResume() {
        super.onResume();
        viewModel.reload();
    }
}
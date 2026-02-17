package de.hsos.prog3.habity.ui.habitlist;

import android.graphics.Color;
import android.graphics.drawable.GradientDrawable;
import android.util.TypedValue;
import android.view.View;
import android.widget.GridLayout;
import android.widget.ImageButton;
import android.widget.ImageView;
import android.widget.LinearLayout;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.time.LocalDate;

import de.hsos.prog3.habity.R;
import de.hsos.prog3.habity.data.entity.ProgressEntity;
import de.hsos.prog3.habity.util.UiUtil;

/**
 * ViewHolder für ein einzelnes Habit in der Listenansicht.
 */
class HabitViewHolder extends RecyclerView.ViewHolder {

    TextView title;
    ImageView icon;
    ImageButton checkButton;
    GridLayout grid;
    LinearLayout segments;

    HabitViewHolder(View itemView) {
        super(itemView);
        title = itemView.findViewById(R.id.tv_title);
        icon = itemView.findViewById(R.id.iv_icon);
        checkButton = itemView.findViewById(R.id.btn_check);
        grid = itemView.findViewById(R.id.progress_grid);
        segments = itemView.findViewById(R.id.progress_segments);
    }

    /**
     * Befüllt die Karte mit Daten und setzt Click-Listener.
     *
     * @param ui Datenmodell für die Anzeige
     * @param listener Listener für Klick-Events
     */
    void bind(ListUiModel ui, ListAdapter.OnHabitListener listener) {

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

    /**
     * Setzt Icon und Hintergrundfarbe.
     *
     * @param ui Datenmodell für die Anzeige
     */
    void buildIcons(ListUiModel ui) {
        icon.setImageResource(ui.iconRes);

        GradientDrawable iconBg = new GradientDrawable();
        iconBg.setCornerRadius(UiUtil.dp(itemView.getContext(), 10));
        iconBg.setColor(Color.parseColor(ui.color));

        icon.setBackground(iconBg);
    }

    /**
     * Baut die segmentierte Tagesanzeige.
     *
     * @param ui Datenmodell für die Anzeige
     */
    void buildSegments(ListUiModel ui) {

        segments.removeAllViews();

        for (int i = 0; i < ui.targetPerDay; i++) {

            View bar = new View(itemView.getContext());

            LinearLayout.LayoutParams params = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.MATCH_PARENT, 1f);
            params.setMargins(4, 0, 4, 0);
            bar.setLayoutParams(params);

            GradientDrawable background = new GradientDrawable();
            background.setCornerRadius(UiUtil.dp(itemView.getContext(), 4));

            if (i < ui.todayCount) {
                background.setColor(Color.parseColor(ui.color));
            } else {
                TypedValue tv = new TypedValue();
                itemView.getContext().getTheme().resolveAttribute(com.google.android.material.R.attr.colorOutline, tv, true);
                background.setColor(tv.data);
            }

            bar.setBackground(background);
            segments.addView(bar);
        }
    }

    /**
     * Erstellt das Fortschrittsraster der letzten Tage.
     *
     * @param ui Datenmodell für die Anzeige
     */
    void fillGrid(ListUiModel ui) {

        grid.removeAllViews();

        if (grid.getWidth() == 0) {
            grid.post(() -> fillGrid(ui));
            return;
        }

        int availableWidth = grid.getWidth();

        int cellSize = UiUtil.dp(itemView.getContext(), 12);
        int spacing = UiUtil.dp(itemView.getContext(), 3);

        int columns = availableWidth / (cellSize + spacing);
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
                ratio = (float) progress.count / progress.targetAtThatDay;
            }

            GradientDrawable background = new GradientDrawable();
            background.setCornerRadius(UiUtil.dp(itemView.getContext(), 4));

            if (ratio == 0f) {
                TypedValue tv = new TypedValue();
                itemView.getContext().getTheme().resolveAttribute(com.google.android.material.R.attr.colorOutline, tv, true);
                background.setColor(tv.data);
            } else {
                int baseColor = Color.parseColor(ui.color);
                int alpha = (int) (255 * ratio);

                background.setColor(Color.argb(alpha, Color.red(baseColor), Color.green(baseColor), Color.blue(baseColor)));
            }

            View square = new View(itemView.getContext());
            GridLayout.LayoutParams params = new GridLayout.LayoutParams(GridLayout.spec(GridLayout.UNDEFINED, 1f), GridLayout.spec(GridLayout.UNDEFINED, 1f));

            params.width = cellSize;
            params.height = cellSize;
            params.setMargins(spacing / 2, spacing / 2, spacing / 2, spacing / 2);

            square.setLayoutParams(params);
            square.setBackground(background);

            grid.addView(square);
        }
    }
}

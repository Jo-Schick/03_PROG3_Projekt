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

import android.view.LayoutInflater;
import android.view.ViewGroup;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import de.hsos.prog3.habity.R;

public class ListAdapter extends RecyclerView.Adapter<HabitViewHolder> {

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

    @Override
    public HabitViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new HabitViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.list_card, parent, false));
    }

    @Override
    public void onBindViewHolder(HabitViewHolder holder, int position) {
        holder.bind(habits.get(position), listener);
    }

    @Override
    public int getItemCount() {
        return habits.size();
    }

    public interface OnHabitListener {
        void onHabitCheckClicked(long habitId);

        void onHabitClicked(long habitId);
    }
}
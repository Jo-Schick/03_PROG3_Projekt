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

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

import de.hsos.prog3.habity.R;

/**
 * Adapter für die RecyclerView der Listenansicht.
 * Verwaltet und bindet die Habit-Daten.
 */
public class ListAdapter extends RecyclerView.Adapter<HabitViewHolder> {

    private final List<ListUiModel> habits = new ArrayList<>();
    private OnHabitListener listener;

    /**
     * Setzt den Listener für Klick-Events.
     *
     * @param listener Listener für Habit-Aktionen
     */
    public void setOnHabitListener(OnHabitListener listener) {
        this.listener = listener;
    }

    /**
     * Aktualisiert die angezeigten Habits.
     *
     * @param newHabits neue Liste der UI-Modelle
     */
    public void setHabits(List<ListUiModel> newHabits) {
        habits.clear();
        habits.addAll(newHabits);
        notifyDataSetChanged();
    }

    /**
     * Erstellt einen neuen ViewHolder.
     *
     * @param parent   übergeordnete ViewGroup
     * @param viewType Typ des Views
     * @return neuer HabitViewHolder
     */
    @Override
    public HabitViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {
        return new HabitViewHolder(LayoutInflater.from(parent.getContext()).inflate(R.layout.list_card, parent, false));
    }

    /**
     * Bindet die Daten an den ViewHolder.
     *
     * @param holder   ViewHolder der Position
     * @param position Position in der Liste
     */
    @Override
    public void onBindViewHolder(HabitViewHolder holder, int position) {
        holder.bind(habits.get(position), listener);
    }

    /**
     * Gibt die Anzahl der Elemente zurück.
     *
     * @return Anzahl der Habits
     */
    @Override
    public int getItemCount() {
        return habits.size();
    }

    public interface OnHabitListener {
        void onHabitCheckClicked(long habitId);

        void onHabitClicked(long habitId);
    }
}
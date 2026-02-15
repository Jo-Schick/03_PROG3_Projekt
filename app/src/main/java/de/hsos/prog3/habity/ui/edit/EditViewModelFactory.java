/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.ui.edit;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import de.hsos.prog3.habity.data.db.HabityDatabaseProvider;
import de.hsos.prog3.habity.data.repository.HabitRepository;

public class EditViewModelFactory implements ViewModelProvider.Factory {

    private final Context context;
    private final long habitId;

    public EditViewModelFactory(Context context, long habitId) {
        this.context = context.getApplicationContext();
        this.habitId = habitId;
    }

    @NonNull
    @Override
    @SuppressWarnings("unchecked")
    public <T extends ViewModel> T create(@NonNull Class<T> modelClass) {

        HabitRepository repository = new HabitRepository(
                HabityDatabaseProvider
                        .getInstance(context)
                        .habitDao(),
                HabityDatabaseProvider
                        .getInstance(context)
                        .progressDao()
        );

        return (T) new EditViewModel(repository, habitId);
    }
}
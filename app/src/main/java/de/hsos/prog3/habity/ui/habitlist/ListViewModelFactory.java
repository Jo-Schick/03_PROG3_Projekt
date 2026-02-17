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

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import de.hsos.prog3.habity.data.db.HabityDatabaseProvider;
import de.hsos.prog3.habity.data.repository.HabitRepository;
import de.hsos.prog3.habity.data.repository.SettingsRepository;

/**
 * Factory zum Erstellen eines ListViewModel.
 */
public class ListViewModelFactory implements ViewModelProvider.Factory {

    private final Context appContext;

    public ListViewModelFactory(Context context) {
        this.appContext = context.getApplicationContext();
    }

    /**
     * Erstellt ein neues ListViewModel mit Repository-Instanzen.
     *
     * @param modelClass Klasse des gewünschten ViewModels
     * @return neues ListViewModel
     */
    @Override
    public <T extends ViewModel> T create(Class<T> modelClass) {

        if (!modelClass.isAssignableFrom(ListViewModel.class)) {
            throw new IllegalArgumentException("Unknown ViewModel class: " + modelClass);
        }

        HabitRepository habitRepository = new HabitRepository(HabityDatabaseProvider.getInstance(appContext).habitDao(), HabityDatabaseProvider.getInstance(appContext).progressDao());

        SettingsRepository settingsRepository = new SettingsRepository(appContext);

        return (T) new ListViewModel(habitRepository, settingsRepository);
    }
}
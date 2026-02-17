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

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import de.hsos.prog3.habity.data.db.HabityDatabaseProvider;
import de.hsos.prog3.habity.data.repository.HabitRepository;

/**
 * Factory zum Erstellen eines DetailViewModels.
 */
public class DetailViewModelFactory implements ViewModelProvider.Factory {

    private final Context context;
    private final long habitId;

    /**
     * Erstellt die Factory.
     *
     * @param context Context der Anwendung
     * @param habitId ID der Gewohnheit
     */
    public DetailViewModelFactory(Context context, long habitId) {
        this.context = context.getApplicationContext();
        this.habitId = habitId;
    }

    /**
     * Erzeugt ein DetailViewModel.
     *
     * @param modelClass angeforderte ViewModel-Klasse
     * @return neues DetailViewModel
     */
    @Override
    public <T extends ViewModel> T create(Class<T> modelClass) {

        HabitRepository repository = new HabitRepository(HabityDatabaseProvider.getInstance(context).habitDao(), HabityDatabaseProvider.getInstance(context).progressDao());

        return (T) new DetailViewModel(repository, habitId);
    }
}
/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.ui.create;

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import de.hsos.prog3.habity.data.db.HabityDatabaseProvider;
import de.hsos.prog3.habity.data.repository.HabitRepository;

/**
 * Factory zum Erstellen eines CreateViewModels
 * mit zugehörigem Repository.
 */
public class CreateViewModelFactory implements ViewModelProvider.Factory {

    private final Context context;

    public CreateViewModelFactory(Context context) {
        this.context = context.getApplicationContext();
    }

    /**
     * Erstellt eine neue Instanz des CreateViewModels.
     *
     * @param modelClass gewünschte ViewModel-Klasse
     * @param <T>        Typ des ViewModels
     * @return neue ViewModel-Instanz
     */
    @Override
    public <T extends ViewModel> T create(Class<T> modelClass) {

        HabitRepository repository = new HabitRepository(HabityDatabaseProvider.getInstance(context).habitDao(), HabityDatabaseProvider.getInstance(context).progressDao());

        return (T) new CreateViewModel(repository);
    }
}
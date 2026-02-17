/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.ui.settings;

import android.content.Context;

import androidx.lifecycle.ViewModel;
import androidx.lifecycle.ViewModelProvider;

import de.hsos.prog3.habity.data.repository.SettingsRepository;

/**
 * Factory zum Erstellen eines SettingsViewModel.
 */
public class SettingsViewModelFactory implements ViewModelProvider.Factory {

    private final Context context;

    public SettingsViewModelFactory(Context context) {
        this.context = context;
    }

    /**
     * Erstellt eine neue ViewModel-Instanz.
     *
     * @param modelClass Klasse des ViewModels
     * @return neue ViewModel-Instanz
     */
    @Override
    public <T extends ViewModel> T create(Class<T> modelClass) {
        SettingsRepository repository = new SettingsRepository(context);
        return (T) new SettingsViewModel(repository);
    }
}
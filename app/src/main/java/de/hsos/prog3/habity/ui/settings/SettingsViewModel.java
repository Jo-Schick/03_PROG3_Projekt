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

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;
import androidx.lifecycle.ViewModel;

import de.hsos.prog3.habity.data.repository.SettingsRepository;

/**
 * ViewModel für die Einstellungen.
 */
public class SettingsViewModel extends ViewModel {

    private final SettingsRepository repository;

    /**
     * Konstruktor.
     *
     * @param repository SettingsRepository
     */
    public SettingsViewModel(SettingsRepository repository) {
        this.repository = repository;
    }

    /**
     * Speichert Name, Sprache und Theme
     * und wendet sie an.
     *
     * @param name     Benutzername
     * @param language Sprache
     * @param theme    Theme
     */
    public void saveSettings(String name, String language, String theme) {

        repository.saveName(name);
        repository.saveLanguage(language);
        repository.saveTheme(theme);

        applyTheme(theme);
        applyLanguage(language);
    }

    public String getName() {
        return repository.getName();
    }

    public String getLanguage() {
        return repository.getLanguage();
    }

    public String getTheme() {
        return repository.getTheme();
    }

    /**
     * Setzt das Theme.
     *
     * @param theme Theme-Wert
     */
    private void applyTheme(String theme) {

        switch (theme) {
            case "DARK":
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                break;

            case "LIGHT":
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                break;

            default:
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
        }
    }

    /**
     * Setzt die Sprache.
     *
     * @param language Sprach-Wert
     */
    private void applyLanguage(String language) {

        String tag;

        switch (language) {
            case "GERMAN":
                tag = "de";
                break;

            case "ENGLISH":
                tag = "en";
                break;

            default:
                tag = "";
        }

        LocaleListCompat locales = LocaleListCompat.forLanguageTags(tag);

        AppCompatDelegate.setApplicationLocales(locales);
    }
}
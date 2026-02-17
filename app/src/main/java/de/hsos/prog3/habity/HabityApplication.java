/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity;

import android.app.Application;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;

import de.hsos.prog3.habity.data.repository.SettingsRepository;

/**
 * Application-Klasse der App.
 * Wendet beim Start gespeicherte Einstellungen an.
 */
public class HabityApplication extends Application {

    /**
     * Wird beim Start der App aufgerufen.
     */
    @Override
    public void onCreate() {
        super.onCreate();
        applySavedSettings();
    }

    /**
     * Lädt gespeicherte Theme- und Spracheinstellungen
     * und wendet sie an.
     */
    private void applySavedSettings() {

        SettingsRepository repository = new SettingsRepository(this);

        String theme = repository.getTheme();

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

        String language = repository.getLanguage();

        if ("SYSTEM".equals(language) || language == null) {
            AppCompatDelegate.setApplicationLocales(LocaleListCompat.getEmptyLocaleList());
        } else {
            AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(language));
        }
    }
}
/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.data.repository;

import android.content.Context;
import android.content.SharedPreferences;

/**
 * Speichert und liest Einstellungen über SharedPreferences.
 */
public class SettingsRepository {

    private static final String PREFS = "habity_settings";

    private static final String KEY_NAME = "name";
    private static final String KEY_LANGUAGE = "language";
    private static final String KEY_THEME = "theme";

    private final SharedPreferences prefs;

    private SharedPreferences.OnSharedPreferenceChangeListener listener;

    /**
     * Erstellt das Repository mit Zugriff auf SharedPreferences.
     *
     * @param context App-Kontext
     */
    public SettingsRepository(Context context) {
        prefs = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE);
    }

    /**
     * Speichert den Namen.
     *
     * @param name Benutzername
     */
    public void saveName(String name) {
        prefs.edit().putString(KEY_NAME, name).apply();
    }

    public String getName() {
        return prefs.getString(KEY_NAME, "");
    }

    /**
     * Speichert die Sprache.
     *
     * @param lang Sprachcode
     */
    public void saveLanguage(String lang) {
        prefs.edit().putString(KEY_LANGUAGE, lang).apply();
    }

    public String getLanguage() {
        return prefs.getString(KEY_LANGUAGE, "SYSTEM");
    }

    /**
     * Speichert das Theme.
     *
     * @param theme Theme-Name
     */
    public void saveTheme(String theme) {
        prefs.edit().putString(KEY_THEME, theme).apply();
    }

    public String getTheme() {
        return prefs.getString(KEY_THEME, "SYSTEM");
    }

    /**
     * Registriert einen Listener für Namensänderungen.
     *
     * @param onNameChanged Callback bei Änderung
     */
    public void registerNameListener(Runnable onNameChanged) {

        listener = (sharedPreferences, key) -> {
            if (KEY_NAME.equals(key)) {
                onNameChanged.run();
            }
        };

        prefs.registerOnSharedPreferenceChangeListener(listener);
    }

    /**
     * Entfernt den registrierten Listener.
     */
    public void unregisterListener() {
        if (listener != null) {
            prefs.unregisterOnSharedPreferenceChangeListener(listener);
        }
    }

}
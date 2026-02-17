/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.domain;

/**
 * Definiert die verfügbaren Farben für ein Habit.
 */
public enum HabitColor {
    RED("#F44336"),
    PINK("#E91E63"),
    PURPLE("#9C27B0"),
    INDIGO("#3F51B5"),
    BLUE("#2196F3"),
    TEAL("#009688"),
    GREEN("#4CAF50"),
    ORANGE("#FF9800");

    private final String hex;

    HabitColor(String hex) {
        this.hex = hex;
    }

    /**
     * Gibt die passende Farbe anhand eines Hex-Wertes zurück.
     *
     * @param hex Hex-Farbwert
     * @return passende HabitColor
     */
    public static HabitColor fromHex(String hex) {
        for (HabitColor c : values()) {
            if (c.hex.equalsIgnoreCase(hex)) {
                return c;
            }
        }
        return GREEN;
    }

    public String getHex() {
        return hex;
    }
}
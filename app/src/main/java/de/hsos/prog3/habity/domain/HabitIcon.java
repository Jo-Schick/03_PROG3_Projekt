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

import de.hsos.prog3.habity.R;

/**
 * Definiert die verfügbaren Icons für ein Habit.
 */
public enum HabitIcon {
    BLANK(R.drawable.ic_habit_blank),
    BIKE(R.drawable.ic_habit_bike),
    CLEANING(R.drawable.ic_habit_cleaning),
    FORK_SPOON(R.drawable.ic_habit_fork_spoon),
    LAPTOP(R.drawable.ic_habit_laptop),
    MEDICATION(R.drawable.ic_habit_medication),
    MONEY(R.drawable.ic_habit_money),
    READING(R.drawable.ic_habit_reading),
    STEPS(R.drawable.ic_habit_steps),
    STYLUS(R.drawable.ic_habit_stylus_note),
    TRASH(R.drawable.ic_habit_trash),
    WATER(R.drawable.ic_habit_water);

    private final int resId;

    HabitIcon(int resId) {
        this.resId = resId;
    }

    /**
     * Gibt das passende Icon anhand der Resource-ID zurück.
     *
     * @param resId Resource-ID des Icons
     * @return passende HabitIcon
     */
    public static HabitIcon fromRes(int resId) {
        for (HabitIcon icon : values()) {
            if (icon.resId == resId) {
                return icon;
            }
        }
        return BLANK;
    }

    public int getResId() {
        return resId;
    }
}
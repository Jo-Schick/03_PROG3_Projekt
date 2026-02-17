/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.data.converters;

import androidx.room.TypeConverter;

import java.time.LocalDate;

/**
 * Konverter für LocalDate, damit Room das Datum speichern kann.
 */
public class DateConverter {
    /**
     * Wandelt ein LocalDate in einen String um.
     *
     * @param date Datum
     * @return String-Darstellung des Datums
     */
    @TypeConverter
    public static String fromLocalDate(LocalDate date) {
        return date == null ? null : date.toString();
    }

    /**
     * Wandelt einen String in ein LocalDate um.
     *
     * @param value gespeicherter String
     * @return LocalDate-Objekt
     */
    @TypeConverter
    public static LocalDate toLocalDate(String value) {
        return value == null ? null : LocalDate.parse(value);
    }
}

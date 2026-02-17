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

import java.time.LocalDate;
import java.util.Map;

import de.hsos.prog3.habity.data.entity.ProgressEntity;

/**
 * UI-Modell für die Listenansicht.
 * Enthält alle Daten, die für die Darstellung eines Habits benötigt werden.
 */
public class ListUiModel {

    public final long id;
    public final String title;
    public final int iconRes;
    public final String color;

    public final int todayCount;
    public final int targetPerDay;

    public final Map<LocalDate, ProgressEntity> progressMap;

    /**
     * Erstellt ein neues UI-Modell.
     *
     * @param id            ID des Habits
     * @param title         Titel der Gewohnheit
     * @param iconRes       Ressourcen-ID des Icons
     * @param color         Farbwert als String
     * @param todayCount    Anzahl der heutigen Einträge
     * @param targetPerDay  Ziel pro Tag
     * @param progressMap   Map mit Fortschritten pro Datum
     */
    public ListUiModel(long id, String title, int iconRes, String color, int todayCount, int targetPerDay, Map<LocalDate, ProgressEntity> progressMap) {
        this.id = id;
        this.title = title;
        this.iconRes = iconRes;
        this.color = color;
        this.todayCount = todayCount;
        this.targetPerDay = targetPerDay;
        this.progressMap = progressMap;
    }
}
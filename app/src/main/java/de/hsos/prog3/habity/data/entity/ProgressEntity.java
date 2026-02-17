/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

import java.time.LocalDate;

/**
 * Repräsentiert den täglichen Fortschritt einer Gewohnheit.
 * Entspricht der Tabelle "habit_progress".
 */
@Entity(tableName = "habit_progress")
public class ProgressEntity {

    @PrimaryKey(autoGenerate = true)
    public long id;
    public long habitId;    // Fremdschlüssel
    public LocalDate date;
    public int count;
    public int targetAtThatDay;
}

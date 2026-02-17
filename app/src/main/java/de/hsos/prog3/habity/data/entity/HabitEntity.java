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

/**
 * Repräsentiert eine Gewohnheit in der Datenbank.
 * Entspricht der Tabelle "habits".
 */
@Entity(tableName = "habits")
public class HabitEntity {

    @PrimaryKey(autoGenerate = true)
    public long id;
    public String title;
    public int targetPerDay;
    public int iconRes;
    public String color;
}

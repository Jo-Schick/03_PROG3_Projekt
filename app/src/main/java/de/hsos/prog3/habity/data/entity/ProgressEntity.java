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
import androidx.room.ForeignKey;
import androidx.room.Index;
import androidx.room.PrimaryKey;

import java.time.LocalDate;


@Entity(tableName = "habit_progress", foreignKeys = @ForeignKey(entity = HabitEntity.class, parentColumns = "id", childColumns = "habitId", onDelete = ForeignKey.CASCADE), indices = {@Index(value = {"habitId", "date"}, unique = true)})
public class ProgressEntity {

    @PrimaryKey(autoGenerate = true)
    public long id;

    public long habitId;

    public LocalDate date;

    public int count;

    public int targetAtThatDay;

}

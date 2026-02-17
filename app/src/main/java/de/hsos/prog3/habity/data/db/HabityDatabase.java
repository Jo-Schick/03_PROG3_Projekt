/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.data.db;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import de.hsos.prog3.habity.data.converters.DateConverter;
import de.hsos.prog3.habity.data.dao.HabitDao;
import de.hsos.prog3.habity.data.dao.ProgressDao;
import de.hsos.prog3.habity.data.entity.HabitEntity;
import de.hsos.prog3.habity.data.entity.ProgressEntity;

/**
 * Room-Datenbank der App.
 * Enthält die Tabellen für Habits und Fortschritte.
 */
@TypeConverters({DateConverter.class})
@Database(entities = {HabitEntity.class, ProgressEntity.class}, version = 1, exportSchema = false)
public abstract class HabityDatabase extends RoomDatabase {

    /**
     * Liefert das DAO für Gewohnheiten.
     *
     * @return HabitDao
     */
    public abstract HabitDao habitDao();

    /**
     * Liefert das DAO für Fortschritte.
     *
     * @return ProgressDao
     */
    public abstract ProgressDao progressDao();

}

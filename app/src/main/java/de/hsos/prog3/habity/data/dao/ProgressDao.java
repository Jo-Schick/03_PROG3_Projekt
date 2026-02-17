/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.time.LocalDate;
import java.util.List;

import de.hsos.prog3.habity.data.entity.ProgressEntity;

/**
 * DAO für Zugriffe auf die Tabelle habit_progress.
 */
@Dao
public interface ProgressDao {

    /**
     * Fügt einen neuen Fortschrittseintrag ein.
     *
     * @param progress zu speichernder Fortschritt
     * @return generierte ID
     */
    @Insert
    long insert(ProgressEntity progress);

    /**
     * Aktualisiert einen bestehenden Fortschrittseintrag.
     *
     * @param progress aktualisierter Fortschritt
     */
    @Update
    void update(ProgressEntity progress);

    /**
     * Lädt den Fortschritt einer Gewohnheit für ein bestimmtes Datum.
     *
     * @param habitId ID der Gewohnheit
     * @param date Datum
     * @return ProgressEntity für diesen Tag
     */
    @Query("SELECT * FROM habit_progress WHERE habitId = :habitId AND date = :date")
    ProgressEntity getProgressForDay(long habitId, LocalDate date);

    /**
     * Lädt alle Fortschrittseinträge einer Gewohnheit.
     *
     * @param habitId ID der Gewohnheit
     * @return Liste aller ProgressEntity
     */
    @Query("SELECT * FROM habit_progress WHERE habitId = :habitId")
    List<ProgressEntity> getAllForHabit(long habitId);

}

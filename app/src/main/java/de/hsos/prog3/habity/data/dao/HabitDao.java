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

import java.util.List;

import de.hsos.prog3.habity.data.entity.HabitEntity;

/**
 * DAO für Zugriffe auf die Tabelle habits.
 */
@Dao
public interface HabitDao {

    /**
     * Fügt eine neue Gewohnheit ein.
     *
     * @param habit zu speichernde Gewohnheit
     * @return generierte ID
     */
    @Insert
    long insert(HabitEntity habit);

    /**
     * Aktualisiert eine bestehende Gewohnheit.
     *
     * @param habit aktualisierte Gewohnheit
     */
    @Update
    void update(HabitEntity habit);

    /**
     * Lädt alle gespeicherten Gewohnheiten.
     *
     * @return Liste aller HabitEntity
     */
    @Query("SELECT * FROM habits")
    List<HabitEntity> getAllHabits();

    /**
     * Lädt eine Gewohnheit anhand ihrer ID.
     *
     * @param id ID der Gewohnheit
     * @return passende HabitEntity
     */
    @Query("SELECT * FROM habits WHERE id = :id")
    HabitEntity getHabitById(long id);
}

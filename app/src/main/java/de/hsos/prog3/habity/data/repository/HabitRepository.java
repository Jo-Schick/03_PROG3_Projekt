/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.data.repository;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

import de.hsos.prog3.habity.data.dao.HabitDao;
import de.hsos.prog3.habity.data.dao.ProgressDao;
import de.hsos.prog3.habity.data.entity.HabitEntity;
import de.hsos.prog3.habity.data.entity.ProgressEntity;
import de.hsos.prog3.habity.data.mapper.HabitMapper;
import de.hsos.prog3.habity.domain.Habit;

/**
 * Verwaltet Habits und Fortschritt über die DAOs.
 */
public class HabitRepository {

    private final HabitDao habitDao;
    private final ProgressDao progressDao;

    /**
     * Erstellt das Repository mit DAOs.
     *
     * @param habitDao    DAO für Habits
     * @param progressDao DAO für Fortschritt
     */
    public HabitRepository(HabitDao habitDao, ProgressDao progressDao) {
        this.habitDao = habitDao;
        this.progressDao = progressDao;
    }

    /**
     * Gibt das heutige Datum zurück.
     *
     * @return aktuelles Datum
     */
    private LocalDate today() {
        return LocalDate.now();
    }

    /**
     * Erhöht den Fortschritt für heute oder legt ihn neu an.
     *
     * @param habitId ID des Habits
     */
    public void addCheck(long habitId) {

        LocalDate date = today();

        ProgressEntity progress = progressDao.getProgressForDay(habitId, date);

        if (progress == null) {
            progress = new ProgressEntity();
            progress.habitId = habitId;
            progress.date = date;

            Habit habit = getHabitById(habitId);
            progress.count = 1;
            progress.targetAtThatDay = habit.getTargetPerDay();

            progressDao.insert(progress);
        } else {
            progress.count++;
            progressDao.update(progress);
        }
    }

    /**
     * Gibt die heutige Anzahl für ein Habit zurück.
     *
     * @param habitId ID des Habits
     * @return Anzahl für heute
     */
    public int getTodayCount(long habitId) {

        ProgressEntity progress = progressDao.getProgressForDay(habitId, today());

        return progress == null ? 0 : progress.count;
    }

    /**
     * Legt ein neues Habit an.
     *
     * @param title        Titel
     * @param targetPerDay Ziel pro Tag
     * @param iconRes      Icon-Resource
     * @param color        Farbe als Hex
     */
    public void createHabit(String title, int targetPerDay, int iconRes, String color) {
        HabitEntity entity = new HabitEntity();
        entity.title = title;
        entity.targetPerDay = targetPerDay;
        entity.iconRes = iconRes;
        entity.color = color;

        habitDao.insert(entity);
    }

    /**
     * Lädt alle Habits als Domain-Objekte.
     *
     * @return Liste aller Habits
     */
    public List<Habit> getAllHabits() {

        List<HabitEntity> entities = habitDao.getAllHabits();

        List<Habit> result = new ArrayList<>();

        for (HabitEntity e : entities) {
            result.add(HabitMapper.toDomain(e));
        }

        return result;
    }

    /**
     * Lädt ein Habit anhand der ID.
     *
     * @param habitId ID des Habits
     * @return Habit oder null
     */
    public Habit getHabitById(long habitId) {
        HabitEntity entity = habitDao.getHabitById(habitId);
        return entity == null ? null : HabitMapper.toDomain(entity);
    }

    /**
     * Lädt alle Progress-Einträge eines Habits als Map nach Datum.
     *
     * @param habitId ID des Habits
     * @return Map mit Datum als Schlüssel
     */
    public Map<LocalDate, ProgressEntity> getProgressByDate(long habitId) {
        List<ProgressEntity> all = progressDao.getAllForHabit(habitId);
        Map<LocalDate, ProgressEntity> map = new HashMap<>();

        for (ProgressEntity p : all) {
            map.put(p.date, p);
        }

        return map;
    }

    /**
     * Aktualisiert ein bestehendes Habit.
     *
     * @param id           ID des Habits
     * @param title        neuer Titel
     * @param targetPerDay neues Ziel
     * @param iconRes      neues Icon
     * @param color        neue Farbe
     */
    public void updateHabit(long id, String title, int targetPerDay, int iconRes, String color) {

        HabitEntity entity = habitDao.getHabitById(id);

        if (entity == null) return;

        entity.title = title;
        entity.targetPerDay = targetPerDay;
        entity.iconRes = iconRes;
        entity.color = color;

        habitDao.update(entity);
    }

}
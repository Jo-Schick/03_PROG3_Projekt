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

public class HabitRepository {

    private final HabitDao habitDao;
    private final ProgressDao progressDao;

    public HabitRepository(HabitDao habitDao, ProgressDao progressDao) {
        this.habitDao = habitDao;
        this.progressDao = progressDao;
    }

    private LocalDate today() {
        return LocalDate.now();
    }

    public void addCheck(long habitId) {

        LocalDate date = today();

        ProgressEntity progress = progressDao.getForDay(habitId, date);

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

    public int getTodayCount(long habitId) {

        ProgressEntity progress = progressDao.getForDay(habitId, today());

        return progress == null ? 0 : progress.count;
    }

    public void createHabit(String title, int targetPerDay, int iconRes, String color) {
        HabitEntity entity = new HabitEntity();
        entity.title = title;
        entity.targetPerDay = targetPerDay;
        entity.iconRes = iconRes;
        entity.color = color;
        entity.active = true;

        habitDao.insert(entity);
    }

    public List<Habit> getAllHabits() {

        List<HabitEntity> entities = habitDao.getAllActive();

        List<Habit> result = new ArrayList<>();

        for (HabitEntity e : entities) {
            result.add(HabitMapper.toDomain(e));
        }

        return result;
    }

    public Habit getHabitById(long habitId) {
        HabitEntity entity = habitDao.getById(habitId);
        return entity == null ? null : HabitMapper.toDomain(entity);
    }

    public Map<LocalDate, ProgressEntity> getProgressByDate(long habitId) {
        List<ProgressEntity> all = progressDao.getAllForHabit(habitId);
        Map<LocalDate, ProgressEntity> map = new HashMap<>();

        for (ProgressEntity p : all) {
            map.put(p.date, p);
        }

        return map;
    }

    public void updateHabit(long id, String title, int targetPerDay, int iconRes, String color) {

        HabitEntity entity = habitDao.getById(id);

        if (entity == null) return;

        entity.title = title;
        entity.targetPerDay = targetPerDay;
        entity.iconRes = iconRes;
        entity.color = color;

        habitDao.update(entity);
    }

}
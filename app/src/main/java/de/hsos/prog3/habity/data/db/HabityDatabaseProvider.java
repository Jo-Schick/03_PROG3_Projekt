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

import android.content.Context;

import androidx.annotation.NonNull;
import androidx.room.Room;
import androidx.room.RoomDatabase;
import androidx.sqlite.db.SupportSQLiteDatabase;

import java.time.LocalDate;

import de.hsos.prog3.habity.data.dao.HabitDao;
import de.hsos.prog3.habity.data.dao.ProgressDao;
import de.hsos.prog3.habity.data.entity.HabitEntity;
import de.hsos.prog3.habity.data.entity.ProgressEntity;
import de.hsos.prog3.habity.domain.HabitColor;
import de.hsos.prog3.habity.domain.HabitIcon;

/**
 * Stellt eine Singleton-Instanz der Datenbank bereit
 * und fügt bei der ersten Erstellung Demo-Daten ein.
 */
public class HabityDatabaseProvider {

    private static HabityDatabase INSTANCE;

    /**
     * Gibt die Datenbank-Instanz zurück.
     *
     * @param context Context der Anwendung
     * @return HabityDatabase-Instanz
     */
    public static synchronized HabityDatabase getInstance(Context context) {
        if (INSTANCE == null) {
            INSTANCE = Room.databaseBuilder(context.getApplicationContext(), HabityDatabase.class, "habity.db").addCallback(new RoomDatabase.Callback() {
                @Override
                public void onCreate(@NonNull SupportSQLiteDatabase db) {
                    super.onCreate(db);
                    insertDemoData(INSTANCE);
                }
            }).build();
        }
        return INSTANCE;
    }

    /**
     * Fügt Demo-Daten nach dem ersten Erstellen der Datenbank ein.
     *
     * @param db Datenbankinstanz
     */
    private static void insertDemoData(HabityDatabase db) {

        new Thread(() -> {

            HabitDao habitDao = db.habitDao();
            ProgressDao progressDao = db.progressDao();

            fillLastYear(habitDao, progressDao);
            //fillLastDays(habitDao, progressDao);

        }).start();
    }

    /**
     * Erstellt zwei Beispiel-Habits und füllt sie
     * mit zufälligen Fortschritten für das letzte Jahr.
     *
     * @param habitDao DAO für Habits
     * @param progressDao DAO für Fortschritte
     */
    private static void fillLastYear(HabitDao habitDao, ProgressDao progressDao) {
        LocalDate today = LocalDate.now();
        HabitEntity dummyHabit01 = new HabitEntity();
        dummyHabit01.title = "Wasser trinken";
        dummyHabit01.targetPerDay = 3;
        dummyHabit01.iconRes = HabitIcon.WATER.getResId();
        dummyHabit01.color = HabitColor.BLUE.getHex();
        long dummyHabit01Id = habitDao.insert(dummyHabit01);

        HabitEntity dummyHabit02 = new HabitEntity();
        dummyHabit02.title = "Obst essen";
        dummyHabit02.targetPerDay = 4;
        dummyHabit02.iconRes = HabitIcon.FORK_SPOON.getResId();
        dummyHabit02.color = HabitColor.GREEN.getHex();
        long dummyHabit02Id = habitDao.insert(dummyHabit02);

        for (int i = 1; i < 365; i++) {
            insertProgress(progressDao, dummyHabit01Id, today.minusDays(i), (int) (Math.random() * 5), 5);
            insertProgress(progressDao, dummyHabit02Id, today.minusDays(i), (int) (Math.random() * 9), 8);
        }
    }

    /**
     * Erstellt mehrere Beispiel-Habits
     * und fügt vordefinierte Fortschritte für einzelne Tage ein.
     *
     * @param habitDao DAO für Habits
     * @param progressDao DAO für Fortschritte
     */
    private static void fillLastDays(HabitDao habitDao, ProgressDao progressDao) {
        HabitEntity dummyHabit01 = new HabitEntity();
        dummyHabit01.title = "Spaziergang";
        dummyHabit01.targetPerDay = 1;
        dummyHabit01.iconRes = HabitIcon.STEPS.getResId();
        dummyHabit01.color = HabitColor.GREEN.getHex();
        long dummyHabit01Id = habitDao.insert(dummyHabit01);

        HabitEntity dummyHabit02 = new HabitEntity();
        dummyHabit02.title = "Obst essen";
        dummyHabit02.targetPerDay = 2;
        dummyHabit02.iconRes = HabitIcon.FORK_SPOON.getResId();
        dummyHabit02.color = HabitColor.ORANGE.getHex();
        long dummyHabit02Id = habitDao.insert(dummyHabit02);

        HabitEntity dummyHabit03 = new HabitEntity();
        dummyHabit03.title = "Sport machen";
        dummyHabit03.targetPerDay = 3;
        dummyHabit03.iconRes = HabitIcon.BIKE.getResId();
        dummyHabit03.color = HabitColor.PURPLE.getHex();
        long dummyHabit03Id = habitDao.insert(dummyHabit03);

        HabitEntity dummyHabit04 = new HabitEntity();
        dummyHabit04.title = "Lernen";
        dummyHabit04.targetPerDay = 4;
        dummyHabit04.iconRes = HabitIcon.BLANK.getResId();
        dummyHabit04.color = HabitColor.BLUE.getHex();
        long dummyHabit04Id = habitDao.insert(dummyHabit04);

        LocalDate[] days = {LocalDate.of(2026, 2, 7), LocalDate.of(2026, 2, 8), LocalDate.of(2026, 2, 11), LocalDate.of(2026, 2, 12)};

        insertProgress(progressDao, dummyHabit01Id, days[0], 1, 1);

        insertProgress(progressDao, dummyHabit02Id, days[0], 1, 2);
        insertProgress(progressDao, dummyHabit02Id, days[1], 2, 2);

        insertProgress(progressDao, dummyHabit03Id, days[0], 1, 3);
        insertProgress(progressDao, dummyHabit03Id, days[1], 2, 3);
        insertProgress(progressDao, dummyHabit03Id, days[2], 3, 3);

        insertProgress(progressDao, dummyHabit04Id, days[0], 1, 4);
        insertProgress(progressDao, dummyHabit04Id, days[1], 2, 4);
        insertProgress(progressDao, dummyHabit04Id, days[2], 3, 4);
        insertProgress(progressDao, dummyHabit04Id, days[3], 4, 4);
    }

    /**
     * Fügt einen Fortschrittseintrag für ein Habit ein.
     *
     * @param dao ProgressDao
     * @param habitId ID der Gewohnheit
     * @param date Datum
     * @param count Anzahl an diesem Tag
     * @param targetAtThatDay Ziel an diesem Tag
     */
    private static void insertProgress(ProgressDao dao, long habitId, LocalDate date, int count, int targetAtThatDay) {
        ProgressEntity p = new ProgressEntity();
        p.habitId = habitId;
        p.date = date;
        p.count = count;
        p.targetAtThatDay = targetAtThatDay;
        dao.insert(p);
    }

}
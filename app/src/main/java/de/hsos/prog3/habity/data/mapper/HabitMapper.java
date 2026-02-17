/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.data.mapper;

import de.hsos.prog3.habity.data.entity.HabitEntity;
import de.hsos.prog3.habity.domain.Habit;
import de.hsos.prog3.habity.domain.HabitColor;
import de.hsos.prog3.habity.domain.HabitIcon;

/**
 * Wandelt zwischen HabitEntity und Habit um.
 */
public class HabitMapper {

    /**
     * Konvertiert eine HabitEntity in ein Domain-Objekt.
     *
     * @param habitEntity Entity aus der Datenbank
     * @return Habit als Domain-Objekt
     */
    public static Habit toDomain(HabitEntity habitEntity) {
        return new Habit(habitEntity.id, habitEntity.title, habitEntity.targetPerDay, HabitIcon.fromRes(habitEntity.iconRes), HabitColor.fromHex(habitEntity.color));
    }

    /**
     * Konvertiert ein Domain-Objekt in eine HabitEntity.
     *
     * @param habit Habit aus der Domain-Schicht
     * @return HabitEntity für die Datenbank
     */
    public static HabitEntity toEntity(Habit habit) {
        HabitEntity habitEntity = new HabitEntity();
        habitEntity.id = habit.getId();
        habitEntity.title = habit.getTitle();
        habitEntity.targetPerDay = habit.getTargetPerDay();
        habitEntity.iconRes = habit.getIcon().getResId();
        habitEntity.color = habit.getColor().getHex();
        return habitEntity;
    }
}

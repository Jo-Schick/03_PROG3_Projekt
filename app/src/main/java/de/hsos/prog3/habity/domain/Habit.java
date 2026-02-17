/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.domain;

/**
 * Repräsentiert eine Gewohnheit im Domain-Modell.
 */
public class Habit {

    private final long id;
    private final String title;
    private final int targetPerDay;
    private final HabitIcon icon;
    private final HabitColor color;

    /**
     * Erstellt ein neues Habit.
     *
     * @param id           ID des Habits
     * @param title        Titel der Gewohnheit
     * @param targetPerDay Ziel pro Tag
     * @param icon         gewähltes Icon
     * @param color        gewählte Farbe
     */
    public Habit(long id, String title, int targetPerDay, HabitIcon icon, HabitColor color) {
        this.id = id;
        this.title = title;
        this.targetPerDay = targetPerDay;
        this.icon = icon;
        this.color = color;
    }

    public long getId() {
        return id;
    }

    public String getTitle() {
        return title;
    }

    public int getTargetPerDay() {
        return targetPerDay;
    }

    public HabitIcon getIcon() {
        return icon;
    }

    public HabitColor getColor() {
        return color;
    }
}
package de.hsos.prog3.habity.domain;

public class Habit {

    private final long id;
    private final String title;
    private final int targetPerDay;
    private final HabitIcon icon;
    private final HabitColor color;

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
package de.hsos.prog3.habity.data.entity;

import androidx.room.Entity;
import androidx.room.PrimaryKey;

@Entity(tableName = "habits")
public class HabitEntity {

    @PrimaryKey(autoGenerate = true)
    public long id;
    public String title;
    public int targetPerDay;

    public int iconRes;
    public String color;

    public boolean active = true;

}

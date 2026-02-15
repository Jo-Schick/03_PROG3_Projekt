package de.hsos.prog3.habity.data.db;

import androidx.room.Database;
import androidx.room.RoomDatabase;
import androidx.room.TypeConverters;

import de.hsos.prog3.habity.data.converters.DateConverter;
import de.hsos.prog3.habity.data.dao.HabitDao;
import de.hsos.prog3.habity.data.dao.ProgressDao;
import de.hsos.prog3.habity.data.entity.HabitEntity;
import de.hsos.prog3.habity.data.entity.ProgressEntity;

@TypeConverters({DateConverter.class})
@Database(entities = {HabitEntity.class, ProgressEntity.class}, version = 1, exportSchema = false)
public abstract class HabityDatabase extends RoomDatabase {

    public abstract HabitDao habitDao();

    public abstract ProgressDao progressDao();

}

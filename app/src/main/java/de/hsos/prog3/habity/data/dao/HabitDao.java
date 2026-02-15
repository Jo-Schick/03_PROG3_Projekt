package de.hsos.prog3.habity.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.util.List;

import de.hsos.prog3.habity.data.entity.HabitEntity;

@Dao
public interface HabitDao {

    @Insert
    long insert(HabitEntity habit);

    @Update
    void update(HabitEntity habit);

    @Query("SELECT * FROM habits WHERE active = 1")
    List<HabitEntity> getAllActive();

    @Query("SELECT * FROM habits WHERE id = :id")
    HabitEntity getById(long id);

}

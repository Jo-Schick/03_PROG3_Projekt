package de.hsos.prog3.habity.data.dao;

import androidx.room.Dao;
import androidx.room.Insert;
import androidx.room.Query;
import androidx.room.Update;

import java.time.LocalDate;
import java.util.List;

import de.hsos.prog3.habity.data.entity.ProgressEntity;

@Dao
public interface ProgressDao {

    @Insert
    long insert(ProgressEntity progress);

    @Update
    void update(ProgressEntity progress);

    @Query("SELECT * FROM habit_progress WHERE habitId = :habitId AND date = :date")
    ProgressEntity getForDay(long habitId, LocalDate date);

    @Query("SELECT * FROM habit_progress WHERE habitId = :habitId")
    List<ProgressEntity> getAllForHabit(long habitId);

}

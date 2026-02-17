/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.ui.detail;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.time.LocalDate;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import de.hsos.prog3.habity.data.entity.ProgressEntity;
import de.hsos.prog3.habity.data.repository.HabitRepository;
import de.hsos.prog3.habity.domain.Habit;

/**
 * ViewModel für die Detailansicht einer Gewohnheit.
 * Lädt Habit und zugehörige Fortschrittsdaten.
 */
public class DetailViewModel extends ViewModel {

    private final HabitRepository repository;
    private final long habitId;

    private final MutableLiveData<Habit> habit = new MutableLiveData<>();
    private final MutableLiveData<Map<LocalDate, ProgressEntity>> progressMap = new MutableLiveData<>();

    private final ExecutorService io = Executors.newSingleThreadExecutor();

    /**
     * Erstellt das ViewModel und lädt die Daten.
     *
     * @param repository Repository für Datenzugriff
     * @param habitId    ID der Gewohnheit
     */
    public DetailViewModel(HabitRepository repository, long habitId) {
        this.repository = repository;
        this.habitId = habitId;
        loadHabit();
    }

    public LiveData<Habit> getHabit() {
        return habit;
    }

    public LiveData<Map<LocalDate, ProgressEntity>> getProgressMap() {
        return progressMap;
    }

    /**
     * Lädt Habit und Fortschrittsdaten aus dem Repository.
     */
    private void loadHabit() {
        io.execute(() -> {
            Habit h = repository.getHabitById(habitId);
            Map<LocalDate, ProgressEntity> map = repository.getProgressByDate(habitId);

            habit.postValue(h);
            progressMap.postValue(map);
        });
    }

    /**
     * Lädt die Daten erneut.
     */
    public void reload() {
        loadHabit();
    }
}
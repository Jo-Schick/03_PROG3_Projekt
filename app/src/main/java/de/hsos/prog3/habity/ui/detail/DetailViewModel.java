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

public class DetailViewModel extends ViewModel {

    private final HabitRepository repository;
    private final long habitId;

    private final MutableLiveData<Habit> habit = new MutableLiveData<>();
    private final MutableLiveData<Map<LocalDate, ProgressEntity>> progressMap = new MutableLiveData<>();
    private final MutableLiveData<String> toastMessage = new MutableLiveData<>();

    private final ExecutorService io = Executors.newSingleThreadExecutor();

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

    public LiveData<String> getToastMessage() {
        return toastMessage;
    }

    public void onCheckClicked() {
        io.execute(() -> {
            repository.addCheck(habitId);
            loadHabit();
        });
    }

    private void loadHabit() {
        io.execute(() -> {
            Habit h = repository.getHabitById(habitId);
            Map<LocalDate, ProgressEntity> map = repository.getProgressByDate(habitId);

            habit.postValue(h);
            progressMap.postValue(map);
        });
    }

    public void reload() {
        loadHabit();
    }
}
/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.ui.habitlist;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import de.hsos.prog3.habity.data.entity.ProgressEntity;
import de.hsos.prog3.habity.data.repository.HabitRepository;
import de.hsos.prog3.habity.data.repository.SettingsRepository;
import de.hsos.prog3.habity.domain.Habit;

public class ListViewModel extends ViewModel {

    private final HabitRepository habitRepository;
    private final SettingsRepository settingsRepository;

    private final MutableLiveData<List<ListUiModel>> habits = new MutableLiveData<>();

    private final MutableLiveData<String> toastMessage = new MutableLiveData<>();
    private final MutableLiveData<String> name = new MutableLiveData<>();

    private final ExecutorService io = Executors.newSingleThreadExecutor();

    public ListViewModel(HabitRepository habitRepository, SettingsRepository settingsRepository) {
        this.habitRepository = habitRepository;
        this.settingsRepository = settingsRepository;

        loadName();
        loadHabits();

        settingsRepository.registerNameListener(this::loadName);
    }

    public LiveData<String> getName() {
        return name;
    }

    public LiveData<String> getToastMessage() {
        return toastMessage;
    }

    public LiveData<List<ListUiModel>> getHabits() {
        return habits;
    }

    private void loadName() {

        String savedName = settingsRepository.getName();

        if (savedName == null || savedName.isBlank()) {
            name.setValue(null);
        } else {
            name.setValue(savedName);
        }
    }

    public void onCheckHabit(long habitId) {
        io.execute(() -> {

            Habit habit = habitRepository.getHabitById(habitId);
            if (habit == null) {
                toastMessage.postValue("Habit nicht gefunden");
                return;
            }

            int todayCount = habitRepository.getTodayCount(habitId);
            int target = habit.getTargetPerDay();

            // Bereits erledigt: keine weitere Erledigung anlegen
            if (todayCount >= target) {
                toastMessage.postValue("Habit für heute bereits erledigt");
                return;
            }

            habitRepository.addCheck(habitId);

            int newCount = todayCount + 1;

            if (newCount == target) {
                toastMessage.postValue("Habit für heute erledigt");
            } else {
                toastMessage.postValue("Erfolgreich eingetragen (" + newCount + "/" + target + ")");
            }

            loadHabits();
        });
    }

    private void loadHabits() {
        io.execute(() -> {

            List<Habit> domainHabits = habitRepository.getAllHabits();
            List<ListUiModel> uiModels = new ArrayList<>();

            for (Habit h : domainHabits) {

                int today = habitRepository.getTodayCount(h.getId());
                Map<LocalDate, ProgressEntity> progressMap =
                        habitRepository.getProgressByDate(h.getId());

                uiModels.add(new ListUiModel(h.getId(), h.getTitle(), h.getIcon().getResId(), h.getColor().getHex(), today, h.getTargetPerDay(), progressMap));
            }

            habits.postValue(uiModels);
        });

    }

    @Override
    protected void onCleared() {
        super.onCleared();
        settingsRepository.unregisterListener();
    }

    public void reload() {
        loadHabits();
    }
}
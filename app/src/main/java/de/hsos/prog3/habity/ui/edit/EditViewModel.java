/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.ui.edit;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

import de.hsos.prog3.habity.data.repository.HabitRepository;
import de.hsos.prog3.habity.domain.Habit;

/**
 * ViewModel für den Bearbeiten-Screen einer Gewohnheit.
 */
public class EditViewModel extends ViewModel {

    private final HabitRepository repository;
    private final long habitId;

    private final MutableLiveData<Habit> habit = new MutableLiveData<>();
    private final MutableLiveData<Boolean> saveSuccess = new MutableLiveData<>();
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();

    private final ExecutorService io = Executors.newSingleThreadExecutor();

    public EditViewModel(HabitRepository repository, long habitId) {
        this.repository = repository;
        this.habitId = habitId;

        loadHabit();
    }

    public LiveData<Habit> getHabit() {
        return habit;
    }

    public LiveData<Boolean> getSaveSuccess() {
        return saveSuccess;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    /**
     * Lädt die Gewohnheit anhand der ID.
     */
    private void loadHabit() {
        io.execute(() -> {
            Habit h = repository.getHabitById(habitId);

            if (h == null) {
                errorMessage.postValue("Habit nicht gefunden");
            } else {
                habit.postValue(h);
            }
        });
    }

    /**
     * Aktualisiert die Gewohnheit nach Validierung.
     *
     * @param title neuer Titel
     * @param targetPerDay neues Tagesziel
     * @param iconRes Ressourcen-ID des Icons
     * @param color Farbwert als Hex-String
     */
    public void updateHabit(String title, int targetPerDay, int iconRes, String color) {
        io.execute(() -> {

            if (title == null || title.isBlank()) {
                errorMessage.postValue("Titel darf nicht leer sein");
                return;
            }

            if (targetPerDay <= 0) {
                errorMessage.postValue("Frequenz muss > 0 sein");
                return;
            }

            repository.updateHabit(habitId, title, targetPerDay, iconRes, color);

            saveSuccess.postValue(true);
        });
    }
}
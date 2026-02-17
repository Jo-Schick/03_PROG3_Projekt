/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.ui.create;

import androidx.lifecycle.LiveData;
import androidx.lifecycle.MutableLiveData;
import androidx.lifecycle.ViewModel;

import java.util.concurrent.Executors;

import de.hsos.prog3.habity.data.repository.HabitRepository;
import de.hsos.prog3.habity.domain.HabitColor;
import de.hsos.prog3.habity.domain.HabitIcon;

/**
 * ViewModel für das Erstellen neuer Gewohnheiten.
 * Verarbeitet Eingaben und speichert neue Habits.
 */
public class CreateViewModel extends ViewModel {

    private final HabitRepository repository;

    private final MutableLiveData<Boolean> saveSuccess = new MutableLiveData<>();
    private final MutableLiveData<String> errorMessage = new MutableLiveData<>();

    public CreateViewModel(HabitRepository repository) {
        this.repository = repository;
    }

    public LiveData<Boolean> getSaveSuccess() {
        return saveSuccess;
    }

    public LiveData<String> getErrorMessage() {
        return errorMessage;
    }

    /**
     * Erstellt ein neues Habit nach Validierung
     * der Eingabewerte.
     *
     * @param title        Titel der Gewohnheit
     * @param targetPerDay Ziel pro Tag
     * @param icon         gewähltes Icon
     * @param color        gewählte Farbe
     */
    public void createHabit(String title, int targetPerDay, HabitIcon icon, HabitColor color) {

        if (targetPerDay <= 0) {
            errorMessage.setValue("Frequenz muss größer als 0 sein");
            return;
        } else if (targetPerDay > 24) {
            errorMessage.setValue("Frequenz muss kleiner als 24 sein");
            return;
        }

        Executors.newSingleThreadExecutor().execute(() -> {

            repository.createHabit(title, targetPerDay, icon.getResId(), color.getHex());

            saveSuccess.postValue(true);
        });
    }
}
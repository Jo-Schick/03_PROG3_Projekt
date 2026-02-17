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

import android.os.Bundle;
import android.text.TextUtils;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.Toast;

import androidx.annotation.NonNull;
import androidx.annotation.Nullable;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import de.hsos.prog3.habity.R;
import de.hsos.prog3.habity.domain.HabitColor;
import de.hsos.prog3.habity.domain.HabitIcon;
import de.hsos.prog3.habity.ui.components.ColorPickerView;
import de.hsos.prog3.habity.ui.components.IconPickerView;

/**
 * Fragment zum Erstellen einer neuen Gewohnheit.
 * Enthält Eingabefelder sowie Farb- und Icon-Auswahl.
 */
public class CreateFragment extends Fragment {

    private CreateViewModel viewModel;

    private EditText etGoal;
    private EditText etFrequency;

    private HabitColor selectedColor = HabitColor.RED;
    private HabitIcon selectedIcon = HabitIcon.BLANK;

    /**
     * Erstellt die View und initialisiert
     * alle UI-Elemente und Listener.
     *
     * @param inflater           LayoutInflater
     * @param container          Parent-Container
     * @param savedInstanceState gespeicherter Zustand
     * @return erzeugte View
     */
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_create, container, false);

        viewModel = new ViewModelProvider(this, new CreateViewModelFactory(requireContext())).get(CreateViewModel.class);

        etGoal = view.findViewById(R.id.et_goal);
        etFrequency = view.findViewById(R.id.et_frequency);

        Button btnSave = view.findViewById(R.id.btn_save);

        btnSave.setOnClickListener(v -> saveHabit());

        ColorPickerView colorPicker = view.findViewById(R.id.color_picker);
        IconPickerView iconPicker = view.findViewById(R.id.icon_picker);

        colorPicker.setSelectedColor(selectedColor);
        iconPicker.setSelectedIcon(selectedIcon);

        colorPicker.setOnColorSelectedListener(color -> selectedColor = color);
        iconPicker.setOnIconSelectedListener(icon -> selectedIcon = icon);

        observeViewModel();

        return view;
    }

    /**
     * Beobachtet LiveData aus dem ViewModel
     * für Erfolg und Fehlermeldungen.
     */
    private void observeViewModel() {

        viewModel.getSaveSuccess().observe(getViewLifecycleOwner(), success -> {

            if (Boolean.TRUE.equals(success)) {

                Toast.makeText(requireContext(), getString(R.string.saved), Toast.LENGTH_SHORT).show();

                requireActivity().getSupportFragmentManager().popBackStack();
            }
        });

        viewModel.getErrorMessage().observe(getViewLifecycleOwner(), message -> {
            if (message != null) {
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
            }
        });
    }

    /**
     * Liest die Eingaben aus und startet
     * das Erstellen eines neuen Habits.
     */
    private void saveHabit() {

        String goal = etGoal.getText().toString().trim();
        String freqString = etFrequency.getText().toString().trim();

        if (TextUtils.isEmpty(goal) || TextUtils.isEmpty(freqString)) {
            Toast.makeText(requireContext(), getString(R.string.please_fill_all_fields), Toast.LENGTH_SHORT).show();
            return;
        }

        int frequency;

        try {
            frequency = Integer.parseInt(freqString);
        } catch (NumberFormatException e) {
            Toast.makeText(requireContext(), getString(R.string.invalid_number), Toast.LENGTH_SHORT).show();
            return;
        }

        viewModel.createHabit(goal, frequency, selectedIcon, selectedColor);
    }
}
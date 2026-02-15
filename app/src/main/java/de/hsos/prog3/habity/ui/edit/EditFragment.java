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
import de.hsos.prog3.habity.domain.Habit;
import de.hsos.prog3.habity.domain.HabitColor;
import de.hsos.prog3.habity.domain.HabitIcon;
import de.hsos.prog3.habity.ui.components.ColorPickerView;
import de.hsos.prog3.habity.ui.components.IconPickerView;

public class EditFragment extends Fragment {

    private static final String ARG_ID = "habit_id";

    private EditViewModel viewModel;

    private EditText etGoal;
    private EditText etFrequency;

    private ColorPickerView colorPicker;
    private IconPickerView iconPicker;

    private HabitColor selectedColor;
    private HabitIcon selectedIcon;

    private long habitId;

    public static EditFragment newInstance(long habitId) {
        EditFragment fragment = new EditFragment();
        Bundle args = new Bundle();
        args.putLong(ARG_ID, habitId);
        fragment.setArguments(args);
        return fragment;
    }

    @Nullable
    @Override
    public View onCreateView(
            @NonNull LayoutInflater inflater,
            @Nullable ViewGroup container,
            @Nullable Bundle savedInstanceState
    ) {
        View view = inflater.inflate(R.layout.fragment_edit, container, false);

        habitId = requireArguments().getLong(ARG_ID);

        viewModel = new ViewModelProvider(
                this,
                new EditViewModelFactory(requireContext(), habitId)
        ).get(EditViewModel.class);

        etGoal = view.findViewById(R.id.et_goal);
        etFrequency = view.findViewById(R.id.et_frequency);

        colorPicker = view.findViewById(R.id.color_picker);
        iconPicker = view.findViewById(R.id.icon_picker);

        // Listener: schreibt immer in unsere Felder
        colorPicker.setOnColorSelectedListener(color -> selectedColor = color);
        iconPicker.setOnIconSelectedListener(icon -> selectedIcon = icon);

        Button btnSave = view.findViewById(R.id.btn_save);
        btnSave.setOnClickListener(v -> saveHabit());

        observeViewModel();

        return view;
    }

    private void observeViewModel() {
        viewModel.getHabit().observe(getViewLifecycleOwner(), this::populateFields);

        viewModel.getSaveSuccess().observe(getViewLifecycleOwner(), success -> {
            if (Boolean.TRUE.equals(success)) {
                Toast.makeText(requireContext(), getString(R.string.saved), Toast.LENGTH_SHORT).show();
                requireActivity().getSupportFragmentManager().popBackStack();
            }
        });

        viewModel.getErrorMessage().observe(getViewLifecycleOwner(), message -> {
            if (message != null && !message.isBlank()) {
                Toast.makeText(requireContext(), message, Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void populateFields(Habit habit) {
        if (habit == null) return;

        etGoal.setText(habit.getTitle());
        etFrequency.setText(String.valueOf(habit.getTargetPerDay()));

        selectedColor = HabitColor.fromHex(habit.getColor().getHex());
        selectedIcon = HabitIcon.fromRes(habit.getIcon().getResId());

        colorPicker.setSelectedColor(selectedColor);
        iconPicker.setSelectedIcon(selectedIcon);
    }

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

        if (selectedColor == null) selectedColor = HabitColor.GREEN;
        if (selectedIcon == null) selectedIcon = HabitIcon.BLANK;

        viewModel.updateHabit(
                goal,
                frequency,
                selectedIcon.getResId(),
                selectedColor.getHex()
        );
    }
}

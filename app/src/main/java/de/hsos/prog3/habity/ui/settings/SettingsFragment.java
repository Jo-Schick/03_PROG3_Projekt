/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.ui.settings;

import android.app.AlertDialog;
import android.os.Bundle;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.EditText;
import android.widget.LinearLayout;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatDelegate;
import androidx.core.os.LocaleListCompat;
import androidx.fragment.app.Fragment;
import androidx.lifecycle.ViewModelProvider;

import de.hsos.prog3.habity.R;

/**
 * Fragment für die App-Einstellungen.
 * Ermöglicht das Ändern von Name, Sprache und Theme.
 */
public class SettingsFragment extends Fragment {

    private SettingsViewModel viewModel;

    private EditText etName;
    private TextView tvLanguage;

    private TextView btnThemeSystem;
    private TextView btnThemeDark;
    private TextView btnThemeLight;

    private String selectedLanguage;
    private String selectedTheme;

    /**
     * Erstellt die View des Settings-Screens und initialisiert die UI.
     *
     * @param inflater           LayoutInflater
     * @param container          übergeordneter Container
     * @param savedInstanceState gespeicherter Zustand
     * @return erzeugte View
     */
    @Override
    public View onCreateView(LayoutInflater inflater, ViewGroup container, Bundle savedInstanceState) {

        View view = inflater.inflate(R.layout.fragment_settings, container, false);

        viewModel = new ViewModelProvider(this, new SettingsViewModelFactory(requireContext())).get(SettingsViewModel.class);

        etName = view.findViewById(R.id.et_name);
        tvLanguage = view.findViewById(R.id.tv_language_value);

        btnThemeSystem = view.findViewById(R.id.btn_theme_system);
        btnThemeDark = view.findViewById(R.id.btn_theme_dark);
        btnThemeLight = view.findViewById(R.id.btn_theme_light);

        loadExistingValues();
        setupThemeToggle();
        setupLanguageDropdown(view);
        setupSaveButton(view);

        return view;
    }

    /**
     * Lädt gespeicherte Einstellungen und setzt die UI-Werte.
     */
    private void loadExistingValues() {

        etName.setText(viewModel.getName());

        selectedLanguage = viewModel.getLanguage();
        selectedTheme = viewModel.getTheme();

        updateLanguageUI();
        updateThemeUI();
    }

    /**
     * Aktualisiert die Anzeige der gewählten Sprache.
     */
    private void updateLanguageUI() {

        if ("de".equals(selectedLanguage)) {
            tvLanguage.setText(getString(R.string.german));
        } else if ("en".equals(selectedLanguage)) {
            tvLanguage.setText(getString(R.string.englisch));
        } else {
            tvLanguage.setText(getString(R.string.system));
        }
    }

    /**
     * Setzt die Click-Listener für die Theme-Auswahl.
     */
    private void setupThemeToggle() {

        btnThemeDark.setOnClickListener(v -> {
            selectedTheme = "DARK";
            updateThemeUI();
        });

        btnThemeLight.setOnClickListener(v -> {
            selectedTheme = "LIGHT";
            updateThemeUI();
        });

        btnThemeSystem.setOnClickListener(v -> {
            selectedTheme = "SYSTEM";
            updateThemeUI();
        });
    }

    /**
     * Hebt das aktuell gewählte Theme visuell hervor.
     */
    private void updateThemeUI() {

        btnThemeDark.setBackgroundResource(R.drawable.bg_theme_unselected);
        btnThemeDark.setTextColor(requireContext().getColor(R.color.surface_dark));
        btnThemeLight.setBackgroundResource(R.drawable.bg_theme_unselected);
        btnThemeLight.setTextColor(requireContext().getColor(R.color.surface_dark));
        btnThemeSystem.setBackgroundResource(R.drawable.bg_theme_unselected);
        btnThemeSystem.setTextColor(requireContext().getColor(R.color.surface_dark));

        switch (selectedTheme) {

            case "DARK":
                btnThemeDark.setBackgroundResource(R.drawable.bg_theme_selected);
                btnThemeDark.setTextColor(requireContext().getColor(R.color.surface_light));
                break;

            case "LIGHT":
                btnThemeLight.setBackgroundResource(R.drawable.bg_theme_selected);
                btnThemeLight.setTextColor(requireContext().getColor(R.color.surface_light));
                break;

            default:
                btnThemeSystem.setBackgroundResource(R.drawable.bg_theme_selected);
                btnThemeSystem.setTextColor(requireContext().getColor(R.color.surface_light));
        }
    }

    /**
     * Öffnet einen Dialog zur Auswahl der Sprache.
     *
     * @param view Root-View
     */
    private void setupLanguageDropdown(View view) {

        LinearLayout dropdown = view.findViewById(R.id.language_dropdown_container);

        dropdown.setOnClickListener(v -> {

            String[] displayLanguages = {getString(R.string.system), getString(R.string.german), getString(R.string.englisch)};

            String[] internalValues = {"SYSTEM", "de", "en"};

            new AlertDialog.Builder(requireContext()).setTitle(R.string.please_select).setItems(displayLanguages, (dialog, which) -> {

                selectedLanguage = internalValues[which];
                updateLanguageUI();

            }).show();
        });
    }

    /**
     * Speichert die Einstellungen und wendet Änderungen an.
     *
     * @param view Root-View
     */
    private void setupSaveButton(View view) {

        Button btnSave = view.findViewById(R.id.btn_save);

        btnSave.setOnClickListener(v -> {

            String name = etName.getText().toString();

            viewModel.saveSettings(name, selectedLanguage, selectedTheme);

            applyRuntimeChanges();

            Toast.makeText(requireContext(), getString(R.string.saved), Toast.LENGTH_SHORT).show();
        });
    }

    /**
     * Wendet Theme- und Sprachänderungen zur Laufzeit an.
     */
    private void applyRuntimeChanges() {

        switch (selectedTheme) {
            case "DARK":
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_YES);
                break;

            case "LIGHT":
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_NO);
                break;

            default:
                AppCompatDelegate.setDefaultNightMode(AppCompatDelegate.MODE_NIGHT_FOLLOW_SYSTEM);
        }

        if ("SYSTEM".equals(selectedLanguage)) {
            AppCompatDelegate.setApplicationLocales(LocaleListCompat.getEmptyLocaleList());
        } else {
            AppCompatDelegate.setApplicationLocales(LocaleListCompat.forLanguageTags(selectedLanguage));
        }
    }
}
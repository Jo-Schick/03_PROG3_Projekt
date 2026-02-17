/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.ui.main;

import android.os.Bundle;
import android.view.View;
import android.widget.ImageButton;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import de.hsos.prog3.habity.R;
import de.hsos.prog3.habity.ui.habitlist.ListFragment;
import de.hsos.prog3.habity.ui.settings.SettingsFragment;

/**
 * Haupt-Activity der Anwendung.
 * Verwaltet den Fragment-Container und die Navigation
 * zwischen Listen- und Einstellungsansicht.
 */
public class MainActivity extends AppCompatActivity {

    private ImageButton navButton;

    /**
     * Wird beim Start der Activity aufgerufen.
     * Initialisiert Layout, Navigation und Standard-Fragment.
     *
     * @param savedInstanceState gespeicherter Zustand der Activity
     */
    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        EdgeToEdge.enable(this);

        setContentView(R.layout.activity_main);

        View root = findViewById(R.id.main);

        ViewCompat.setOnApplyWindowInsetsListener(root, (v, insets) -> {

            Insets systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars());

            v.setPadding(v.getPaddingLeft(), systemBars.top, v.getPaddingRight(), 0);

            return insets;
        });

        navButton = findViewById(R.id.btn_nav);

        if (savedInstanceState == null) {
            openHabitList();
        }

        setupBackStackListener();
        updateNavButton();
    }

    /**
     * Öffnet die Listenansicht mit allen Habits.
     */
    private void openHabitList() {
        getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, new ListFragment()).commit();
    }

    /**
     * Öffnet die Einstellungsansicht.
     */
    private void openSettings() {
        getSupportFragmentManager().beginTransaction().replace(R.id.fragment_container, new SettingsFragment()).addToBackStack("settings").commit();
    }

    /**
     * Registriert einen Listener für Änderungen im Fragment-Backstack.
     */
    private void setupBackStackListener() {

        getSupportFragmentManager().addOnBackStackChangedListener(this::updateNavButton);
    }

    /**
     * Aktualisiert das Navigations-Icon abhängig vom aktuellen Backstack.
     * Zeigt entweder das Einstellungen-Icon oder das Zurück-Icon an.
     */
    private void updateNavButton() {

        boolean isOnRoot = getSupportFragmentManager().getBackStackEntryCount() == 0;

        if (isOnRoot) {
            navButton.setImageResource(R.drawable.btn_settings);
            navButton.setOnClickListener(v -> openSettings());
        } else {
            navButton.setImageResource(R.drawable.btn_back);
            navButton.setOnClickListener(v -> getSupportFragmentManager().popBackStack());
        }
    }
}
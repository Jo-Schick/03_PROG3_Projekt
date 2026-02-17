/*
 * Copyright (c) 2026 Jonas Schick
 * Hochschule Osnabrück – Fakultät Ingenieurwissenschaften und Informatik
 *
 * Projekt: Habity – Habit Tracker für Android
 *
 * Diese Datei ist Teil der schriftlichen Projektarbeit im Modul
 * „Programmierung 3 (MI)“.
 */

package de.hsos.prog3.habity.util;

import android.content.Context;
import android.util.TypedValue;

/**
 * Hilfsmethoden für UI-bezogene Berechnungen.
 */
public class UiUtil {

    /**
     * Verhindert Instanziierung.
     */
    private UiUtil() {}

    /**
     * Wandelt dp in Pixel um.
     *
     * @param context Context zur Berechnung
     * @param value   Wert in dp
     * @return umgerechneter Pixelwert
     */
    public static int dp(Context context, int value) {
        return (int) TypedValue.applyDimension(TypedValue.COMPLEX_UNIT_DIP, value, context.getResources().getDisplayMetrics());
    }
}

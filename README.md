# Habity – Habit Tracker für Android

> **Modul:** Programmierung 3 · **Dozent/in:** Plitzner · **Semester:** WiSe 24/25 (3. Semester) · Medieninformatik, Hochschule Osnabrück


Habity ist eine Android-Anwendung zur Verwaltung und Visualisierung von Gewohnheiten.  
Die App wurde im Rahmen des Moduls **Programmierung 3 (MI)** an der Hochschule Osnabrück entwickelt.

Ziel des Projekts war es, eine strukturierte und wartbare Android-App unter Verwendung des
MVVM-Architekturprinzips zu entwickeln. Neben der Funktionalität stand vor allem eine saubere
Trennung von UI, Logik und Datenhaltung im Fokus.

---

## Voraussetzungen

Zum Öffnen und Ausführen des Projekts werden benötigt:

- Android Studio (Version 2025.1.1)
- Gradle gemäß Projektkonfiguration
- Android SDK (minSdkVersion 26)
- Java 11

---

## Projekt starten

1. Projekt in Android Studio öffnen  
   → „Open“ auswählen und den Projektordner `Habity` öffnen.

2. Gradle synchronisieren  
   Android Studio synchronisiert das Projekt automatisch.  
   Falls nötig: *File → Sync Project with Gradle Files*

3. Emulator oder Gerät auswählen  
   Einen Android-Emulator starten oder ein physisches Gerät verbinden.

4. App starten  
   Run-Button drücken oder `Shift + F10`

Die App wird anschließend installiert und gestartet.

---

## Funktionsübersicht

Die App besteht aus mehreren Screens:

- Habit-Liste (Startscreen)
- Detailansicht eines Habits
- Erstellen eines neuen Habits
- Bearbeiten eines bestehenden Habits
- Einstellungen

Die Daten werden lokal mithilfe von Room gespeichert.

---

## Bedienungsanleitung

### 1. Neues Habit erstellen

1. Auf dem Startscreen zur Erstellungsseite wechseln.
2. Titel der Gewohnheit eingeben.
3. Ziel pro Tag (z.B. 3 Wiederholungen) festlegen.
4. Farbe auswählen.
5. Icon auswählen.
6. Speichern.

Das neue Habit erscheint anschließend in der Liste.

---

### 2. Fortschritt erfassen

In der Habit-Liste:

- Auf das Haken-Icon tippen.
- Jeder Klick erhöht den Tageszähler.
- Die Fortschrittsanzeige aktualisiert sich automatisch.

---

### 3. Detailansicht öffnen

- Auf eine Habit-Karte tippen.
- Es öffnet sich die Detailansicht mit:
    - Tagesfortschritt
    - Wochenübersicht
    - Monatsübersicht

---

### 4. Habit bearbeiten

- In der Detailansicht auf das Bearbeiten-Icon tippen.
- Änderungen vornehmen.
- Speichern.

Die Änderungen werden automatisch übernommen.

---

### 5. Einstellungen

- In der Habit-Liste auf das Zahnrad-Icon tippen
- Änderungen vornehmen.
- Speichern

---

## Technische Struktur

Die Anwendung verwendet:

- MVVM-Architektur
- Room für Persistenz
- Repository-Pattern
- Domain-Modelle mit Mappern
- Custom Views (ColorPicker, IconPicker)
- LiveData zwischen View und ViewModel

---

## Projektkontext

Dieses Projekt wurde im Rahmen der schriftlichen Projektarbeit im Modul  
**Programmierung 3 (MI)** entwickelt.

Autor: Jonas Schick  
Hochschule Osnabrück  
Fakultät Ingenieurwissenschaften und Informatik

---

## Lizenz

Copyright (c) 2026 Jonas Schick  
Alle Rechte vorbehalten.
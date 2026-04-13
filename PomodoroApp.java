package PomodoroApp;

import java.io.File;
import java.io.FileWriter;
import java.io.IOException;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Scanner;

public class PomodoroApp {

    static ArrayList<Session> sessionLog = new ArrayList<>();
    static final String STATS_FILE = "stats.txt";
    static int completeSessions = 0; // Static macht die Variable für alle Methoden in der Klasse sichtbar

    public static void main(String[] args) {
        System.out.println("\nWillkommen zum Pomodoro-Timer-App!");

        // Datei lesen
        try {
            File file = new File(STATS_FILE);
            if (file.exists()) {
                Scanner fileScanner = new Scanner(file);
                if (fileScanner.hasNextInt()) {
                    completeSessions = fileScanner.nextInt();
                }
                fileScanner.close();
            }
        } catch (Exception e) {
            System.out.println("Fehler beim Lesen der Statistikdatei!");
        }

        Scanner scanner = new Scanner(System.in);
        boolean running = true; // Solange running true ist, wird das Programm angezeigt und bleibt in der Schleife

        while (running) {
            System.out.println("\nMenü:");
            System.out.println("1. Pomodoro Starten");
            System.out.println("2. Statistik anzeigen");
            System.out.println("3. Sessions nach der Zeit sortieren und anzeigen");
            System.out.println("4. Beenden");

            System.out.println("Wählen Sie eine Option: ");
            String input = scanner.nextLine();

            switch (input) {
                case "1":
                    System.out.println("Pomodoro wird gestartet...");
                    startPomodoro();
                    break;

                case "2":
                    System.out.println("Statistik wird angezeigt...");
                    System.out.println("Sie haben " + completeSessions + " Pomodoro-Session(s) abgeschlossen.");
                    break;

                case "3":
                    System.out.println("Eine sortierte Session nach Zeit wird angezeigt...");
                    Collections.sort(sessionLog);
                    int i = 1;
                    for (Session s : sessionLog) {
                        System.out.println(i + ". " + s);
                        i++;
                    }
                    break;

                case "4":
                    System.out.println("Die App wird beendet... Auf Wiedersehen!");

                    // Statistik wird beim Beenden gespeichert
                    try {
                        FileWriter writer = new FileWriter(STATS_FILE);
                        writer.write(Integer.toString(completeSessions));
                        writer.close();
                    } catch (IOException e) {
                        System.out.println("Fehler beim Speicher der Statistikdatei!");
                    }

                    running = false;
                    break;

                default:
                    System.out.println("Ungültige Eingabe! Bitte wählen Sie eine Zahl von 1 bis 4.");
            }
        }
    }

    // Time-Methode
    public static void startPomodoro() {
        System.out.println("Pomodoro lüft jetzt für 25 Minuten...");

        // Pomodoro-Time
        try {
            Thread.sleep(25 * 60 * 1000); // Das Programm wird für 25 Minuten pausiert
        } catch (InterruptedException e) {
            System.out.println("Timer wurde unterbrochen.");
        }
        System.out.println("\nPomodoro ist fertig! Eine Pause für 5 min wurde gestartet.");
        completeSessions++;

        // Alle Sessions mit der Liste aufbauen (Datum/Uhrzeit)
        sessionLog.add(new Session(LocalDateTime.now()));

        // Pause-Time
        try {
            Thread.sleep(5 * 60 * 1000); // Das Programm wird für 5 Minuten pausiert
        } catch (InterruptedException e) {
            System.out.println("Timer wurde unterbrochen.");
        }
        System.out.println("Pause ist Vorbei!");
    }
}
package PomodoroApp;

import java.time.LocalDateTime;

public class Session implements Comparable<Session>{
    private LocalDateTime timestamp;

    public Session(LocalDateTime timestamp) {
        this.timestamp = timestamp;
    }

    @Override
    public int compareTo(Session other) {
        return this.timestamp.compareTo(other.timestamp);
    }

    @Override
    public String toString()  {
        return "Pomodoro wurde am " + timestamp.toString() + " abgeschlossen.";
    }
}
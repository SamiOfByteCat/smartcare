package app.model;

import java.time.LocalTime;
import java.util.List;
import java.util.ArrayList;
import java.io.Serializable;
import java.time.Duration;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;
import java.time.format.DateTimeFormatter;


public class User implements Serializable {
    public String username;
    public String password;
    public String healthInfo;
    public List<LocalDateTime> waterLogs = new ArrayList<>();
    public LocalDateTime sleepStart;
    public LocalDateTime sleepEnd;

    public User(String username, String password, String healthInfo) {
        this.username = username;
        this.password = password;
        this.healthInfo = healthInfo;
    }

    public boolean login(String username, String password) {
        return this.username.equals(username) && this.password.equals(password);
    }

    public void drinkWater() {
        waterLogs.add(LocalDateTime.now());
    }

    public void startSleep() {
        sleepStart = LocalDateTime.now();
    }

    public String endSleep() {
        sleepEnd = LocalDateTime.now();
        Duration duration = Duration.between(sleepStart, sleepEnd);
        long hours = duration.toHours();
        long minutes = duration.toMinutes() % 60;
        long seconds = duration.getSeconds() % 60;
        return "You slept for " + hours + " hours " + minutes + " minutes " + seconds + " seconds.\n" +
                (hours < 7 ? "Not enough sleep!" : "Good job on getting enough sleep!");
    }

    public String getWaterLogs() {
        if (waterLogs.isEmpty()) {
            return "No water logs yet.";
        }

        DateTimeFormatter formatter = DateTimeFormatter.ofPattern("dd MMM yyyy, hh:mm a");
        StringBuilder log = new StringBuilder();
        for (LocalDateTime t : waterLogs) {
            log.append("💧 ").append(t.format(formatter)).append("\n");
        }
        return log.toString();
    }
    public List<Medicine> medicines = new ArrayList<>();

    public void addMedicine(String name, LocalTime time) {
        medicines.add(new Medicine(name, time));
    }
}

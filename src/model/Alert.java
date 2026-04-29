package model;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Alert {
    private static int idCounter = 1000;

    private final int alertId;
    private final String patientId;
    private final String patientName;
    private final AlertLevel level;
    private final String message;
    private final LocalDateTime timestamp;
    private boolean acknowledged;
    private String acknowledgedBy;

    public Alert(String patientId, String patientName, AlertLevel level, String message) {
        this.alertId = ++idCounter;
        this.patientId = patientId;
        this.patientName = patientName;
        this.level = level;
        this.message = message;
        this.timestamp = LocalDateTime.now();
        this.acknowledged = false;
    }

    public void acknowledge(String staffName) {
        this.acknowledged = true;
        this.acknowledgedBy = staffName;
    }

    public int getAlertId() { return alertId; }
    public String getPatientId() { return patientId; }
    public String getPatientName() { return patientName; }
    public AlertLevel getLevel() { return level; }
    public String getMessage() { return message; }
    public LocalDateTime getTimestamp() { return timestamp; }
    public boolean isAcknowledged() { return acknowledged; }
    public String getAcknowledgedBy() { return acknowledgedBy; }

    public String formatTimestamp() {
        return timestamp.format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
    }
}

package service;

import engine.AlertEngine;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import model.Alert;
import model.Patient;
import model.StaffMember;

public class AlertManager {
    private final List<Alert> activeAlerts = new ArrayList<>();
    private final List<Alert> alertHistory = new ArrayList<>();
    private final AlertEngine engine = new AlertEngine();
    private final NotificationService notifier = new NotificationService();

    private static final String RESET = "\033[0m";
    private static final String BOLD = "\033[1m";
    private static final String LINE = "═".repeat(70);

    public void processPatient(Patient patient, List<StaffMember> staff) {
        Alert alert = engine.analyse(patient);
        if (alert != null) {
            activeAlerts.add(alert);
            alertHistory.add(alert);
            displayAlert(alert);
            notifier.notifyStaff(alert, staff);
            notifier.notifyEmergencyContacts(alert, patient);
        }
    }

    public boolean acknowledge(int alertId, String staffName) {
        for (Alert alert : activeAlerts) {
            if (alert.getAlertId() == alertId && !alert.isAcknowledged()) {
                alert.acknowledge(staffName);
                activeAlerts.remove(alert);
                return true;
            }
        }
        return false;
    }

    public List<Alert> getActiveAlerts() { return Collections.unmodifiableList(activeAlerts); }
    public List<Alert> getAlertHistory() { return Collections.unmodifiableList(alertHistory); }

    public void displayAlert(Alert alert) {
        System.out.println("\n" + alert.getLevel().color + BOLD + "  " + LINE);
        System.out.println(
            "  🚨 ALERT #" + alert.getAlertId() + " | " + alert.getLevel().label
                + " | " + alert.formatTimestamp()
        );
        System.out.println("  " + alert.getMessage());
        System.out.println("  " + LINE + RESET);
    }

    public void displayAllActive() {
        String yellow = "\033[33m";
        if (activeAlerts.isEmpty()) {
            System.out.println("\n  \033[32m✔ No active alerts." + RESET);
            return;
        }
        System.out.println(
            "\n" + BOLD + yellow
                + "  ┌─ ACTIVE ALERTS (" + activeAlerts.size() + ") ─────────────────────────"
                + RESET
        );
        for (Alert alert : activeAlerts) {
            System.out.printf(
                "  │ #%-5d %-12s %-30s %s%n",
                alert.getAlertId(),
                alert.getLevel().color + alert.getLevel().label + RESET,
                alert.getPatientName(),
                alert.formatTimestamp()
            );
        }
        System.out.println(yellow + "  └" + "─".repeat(55) + RESET);
    }

    public void displayHistory() {
        String blue = "\033[34;1m";
        System.out.println(
            "\n" + BOLD + blue + "  ╔═ ALERT HISTORY (" + alertHistory.size() + ") ═════════════════════════" + RESET
        );
        if (alertHistory.isEmpty()) {
            System.out.println("  ║  No alerts recorded yet.");
        } else {
            for (Alert alert : alertHistory) {
                String ack = alert.isAcknowledged()
                    ? "\033[32m✔ ACK by " + alert.getAcknowledgedBy() + RESET
                    : "\033[31m✘ PENDING" + RESET;
                System.out.printf(
                    "  ║ #%-5d %-12s %-22s %s  %s%n",
                    alert.getAlertId(),
                    alert.getLevel().color + alert.getLevel().label + RESET,
                    alert.getPatientName(),
                    alert.formatTimestamp(),
                    ack
                );
            }
        }
        System.out.println(blue + "  ╚" + "═".repeat(55) + RESET);
    }
}

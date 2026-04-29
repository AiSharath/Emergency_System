package service;

import java.util.List;
import model.Alert;
import model.AlertLevel;
import model.EmergencyContact;
import model.Patient;
import model.StaffMember;
import model.StaffRole;

public class NotificationService {

    private static final String RESET = "\033[0m";
    private static final String BOLD = "\033[1m";
    private static final String CYAN = "\033[36m";

    public void notifyStaff(Alert alert, List<StaffMember> allStaff) {
        System.out.println(BOLD + CYAN + "\n  📡 NOTIFYING STAFF..." + RESET);

        boolean anyone = false;
        for (StaffMember staff : allStaff) {
            boolean sameWard = staff.getWard().equalsIgnoreCase(extractWard(alert));
            boolean isDoctor = staff.getRole() == StaffRole.DOCTOR;
            boolean highAlert = alert.getLevel().ordinal() >= AlertLevel.HIGH.ordinal();

            if (staff.isOnDuty() && (sameWard || (isDoctor && highAlert))) {
                printNotification(staff, alert);
                anyone = true;
            }
        }
        if (!anyone) {
            System.out.println("  ⚠  No on-duty staff available for this ward.");
        }
    }

    public void notifyEmergencyContacts(Alert alert, Patient patient) {
        if (alert.getLevel() != AlertLevel.CRITICAL) return;

        System.out.println(BOLD + CYAN + "\n  📞 CONTACTING EMERGENCY CONTACTS..." + RESET);
        List<EmergencyContact> contacts = patient.getEmergencyContacts();

        if (contacts.isEmpty()) {
            System.out.println("  ⚠  No emergency contacts registered.");
            return;
        }

        for (EmergencyContact contact : contacts) {
            System.out.printf(
                "  📲 Calling %-20s (%s) at %s%n",
                contact.getName(),
                contact.getRelationship(),
                contact.getPhone()
            );
        }
    }

    private void printNotification(StaffMember staff, Alert alert) {
        System.out.printf(
            "  ✉  %-30s | %s | %s%n",
            staff.getName() + " (" + staff.getRole() + ")",
            alert.getLevel().color + alert.getLevel().label + RESET,
            alert.getMessage()
        );
    }

    private String extractWard(Alert alert) {
        String message = alert.getMessage();
        int start = message.indexOf("Ward: ");
        int end = message.indexOf(")", start);
        if (start < 0 || end < 0) return "";
        return message.substring(start + 6, end).trim();
    }
}

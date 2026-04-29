package core;

import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.Map;
import model.Patient;
import model.StaffMember;
import model.VitalSigns;
import service.AlertManager;

public class Hospital {
    private final String name;
    private final Map<String, Patient> patients = new LinkedHashMap<>();
    private final Map<String, StaffMember> staff = new LinkedHashMap<>();
    private final AlertManager alertMgr = new AlertManager();

    public Hospital(String name) {
        this.name = name;
    }

    public void registerPatient(Patient patient) {
        patients.put(patient.getPatientId(), patient);
    }

    public void registerStaff(StaffMember staffMember) {
        staff.put(staffMember.getStaffId(), staffMember);
    }

    public void updateVitals(String patientId, VitalSigns vitals) {
        Patient patient = patients.get(patientId);
        if (patient == null) {
            System.out.println("  Patient not found: " + patientId);
            return;
        }
        patient.updateVitals(vitals);
        alertMgr.processPatient(patient, new ArrayList<>(staff.values()));
    }

    public boolean acknowledgeAlert(int alertId, String staffName) {
        return alertMgr.acknowledge(alertId, staffName);
    }

    public void displayPatients() {
        String cyan = "\033[36;1m";
        String reset = "\033[0m";
        System.out.println(
            "\n\033[1m" + cyan + "  ╔═ REGISTERED PATIENTS (" + patients.size() + ") ══════════════════════" + reset
        );
        for (Patient patient : patients.values()) {
            String vitalsStatus = patient.getCurrentVitals() == null
                ? "No vitals"
                : patient.getCurrentVitals().getOverallStatus().name();
            System.out.printf(
                "  ║ %-8s %-22s Age:%-4d Ward:%-10s %s%n",
                patient.getPatientId(),
                patient.getName(),
                patient.getAge(),
                patient.getWard(),
                "[" + vitalsStatus + "]"
            );
        }
        System.out.println(cyan + "  ╚" + "═".repeat(55) + reset);
    }

    public void displayStaff() {
        String mag = "\033[35;1m";
        String reset = "\033[0m";
        System.out.println(
            "\n\033[1m" + mag + "  ╔═ HOSPITAL STAFF (" + staff.size() + ") ════════════════════════════" + reset
        );
        for (StaffMember staffMember : staff.values()) {
            System.out.println("  ║  " + staffMember);
        }
        System.out.println(mag + "  ╚" + "═".repeat(55) + reset);
    }

    public void displayActiveAlerts() { alertMgr.displayAllActive(); }
    public void displayAlertHistory() { alertMgr.displayHistory(); }

    public String getName() { return name; }
    public Map<String, Patient> getPatients() { return Collections.unmodifiableMap(patients); }
    public Map<String, StaffMember> getStaff() { return Collections.unmodifiableMap(staff); }
}

package model;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class Patient {
    private final String patientId;
    private final String name;
    private final int age;
    private final String ward;
    private final String condition;
    private final List<EmergencyContact> emergencyContacts;
    private VitalSigns currentVitals;
    private final List<VitalSigns> vitalHistory;

    public Patient(String patientId, String name, int age, String ward, String condition) {
        this.patientId = patientId;
        this.name = name;
        this.age = age;
        this.ward = ward;
        this.condition = condition;
        this.emergencyContacts = new ArrayList<>();
        this.vitalHistory = new ArrayList<>();
    }

    public void updateVitals(VitalSigns vitals) {
        this.currentVitals = vitals;
        vitalHistory.add(vitals);
    }

    public void addEmergencyContact(EmergencyContact contact) {
        emergencyContacts.add(contact);
    }

    public String getPatientId() { return patientId; }
    public String getName() { return name; }
    public int getAge() { return age; }
    public String getWard() { return ward; }
    public String getCondition() { return condition; }
    public VitalSigns getCurrentVitals() { return currentVitals; }
    public List<VitalSigns> getVitalHistory() {
        return Collections.unmodifiableList(vitalHistory);
    }
    public List<EmergencyContact> getEmergencyContacts() {
        return Collections.unmodifiableList(emergencyContacts);
    }
}

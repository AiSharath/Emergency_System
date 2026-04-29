package engine;

import java.util.ArrayList;
import java.util.List;
import model.Alert;
import model.AlertLevel;
import model.Patient;
import model.VitalSigns;
import model.VitalStatus;

public class AlertEngine {

    public Alert analyse(Patient patient) {
        VitalSigns vitals = patient.getCurrentVitals();
        if (vitals == null) return null;

        VitalStatus status = vitals.getOverallStatus();
        if (status == VitalStatus.NORMAL) return null;

        AlertLevel level = mapToAlertLevel(status);
        String message = buildMessage(patient, vitals);
        return new Alert(patient.getPatientId(), patient.getName(), level, message);
    }

    private AlertLevel mapToAlertLevel(VitalStatus status) {
        switch (status) {
            case WARNING: return AlertLevel.LOW;
            case DANGER: return AlertLevel.HIGH;
            case CRITICAL: return AlertLevel.CRITICAL;
            default: return AlertLevel.LOW;
        }
    }

    private String buildMessage(Patient patient, VitalSigns vitals) {
        StringBuilder builder = new StringBuilder();
        builder.append("Patient ").append(patient.getName())
            .append(" (Ward: ").append(patient.getWard()).append(") – ");

        List<String> issues = new ArrayList<>();
        if (vitals.evaluateHeartRate() != VitalStatus.NORMAL) {
            issues.add("Heart Rate " + vitals.getHeartRate() + " bpm");
        }
        if (vitals.evaluateBP() != VitalStatus.NORMAL) {
            issues.add("BP " + vitals.getSystolicBP() + "/" + vitals.getDiastolicBP() + " mmHg");
        }
        if (vitals.evaluateTemperature() != VitalStatus.NORMAL) {
            issues.add("Temp " + vitals.getTemperature() + "°C");
        }
        if (vitals.evaluateOxygen() != VitalStatus.NORMAL) {
            issues.add("SpO2 " + vitals.getOxygenSaturation() + "%");
        }
        if (vitals.evaluateRespiration() != VitalStatus.NORMAL) {
            issues.add("RR " + vitals.getRespiratoryRate() + " br/min");
        }

        builder.append(String.join(", ", issues));
        return builder.toString();
    }
}

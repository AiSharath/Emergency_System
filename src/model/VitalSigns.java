package model;

import java.util.ArrayList;
import java.util.List;

public class VitalSigns {
    private final int heartRate;
    private final int systolicBP;
    private final int diastolicBP;
    private final double temperature;
    private final int oxygenSaturation;
    private final int respiratoryRate;

    public VitalSigns(int heartRate, int systolicBP, int diastolicBP,
                      double temperature, int oxygenSaturation, int respiratoryRate) {
        this.heartRate = heartRate;
        this.systolicBP = systolicBP;
        this.diastolicBP = diastolicBP;
        this.temperature = temperature;
        this.oxygenSaturation = oxygenSaturation;
        this.respiratoryRate = respiratoryRate;
    }

    public int getHeartRate() { return heartRate; }
    public int getSystolicBP() { return systolicBP; }
    public int getDiastolicBP() { return diastolicBP; }
    public double getTemperature() { return temperature; }
    public int getOxygenSaturation() { return oxygenSaturation; }
    public int getRespiratoryRate() { return respiratoryRate; }

    public VitalStatus getOverallStatus() {
        VitalStatus worst = VitalStatus.NORMAL;
        for (VitalStatus status : evaluateAll()) {
            if (status.ordinal() > worst.ordinal()) {
                worst = status;
            }
        }
        return worst;
    }

    private List<VitalStatus> evaluateAll() {
        List<VitalStatus> statuses = new ArrayList<>();
        statuses.add(evaluateHeartRate());
        statuses.add(evaluateBP());
        statuses.add(evaluateTemperature());
        statuses.add(evaluateOxygen());
        statuses.add(evaluateRespiration());
        return statuses;
    }

    public VitalStatus evaluateHeartRate() {
        if (heartRate < 30 || heartRate > 180) return VitalStatus.CRITICAL;
        if (heartRate < 50 || heartRate > 150) return VitalStatus.DANGER;
        if (heartRate < 60 || heartRate > 100) return VitalStatus.WARNING;
        return VitalStatus.NORMAL;
    }

    public VitalStatus evaluateBP() {
        if (systolicBP < 70 || systolicBP > 200) return VitalStatus.CRITICAL;
        if (systolicBP < 90 || systolicBP > 180) return VitalStatus.DANGER;
        if (systolicBP < 100 || systolicBP > 140) return VitalStatus.WARNING;
        return VitalStatus.NORMAL;
    }

    public VitalStatus evaluateTemperature() {
        if (temperature < 34.0 || temperature > 40.5) return VitalStatus.CRITICAL;
        if (temperature < 35.5 || temperature > 39.5) return VitalStatus.DANGER;
        if (temperature < 36.0 || temperature > 38.0) return VitalStatus.WARNING;
        return VitalStatus.NORMAL;
    }

    public VitalStatus evaluateOxygen() {
        if (oxygenSaturation < 85) return VitalStatus.CRITICAL;
        if (oxygenSaturation < 90) return VitalStatus.DANGER;
        if (oxygenSaturation < 95) return VitalStatus.WARNING;
        return VitalStatus.NORMAL;
    }

    public VitalStatus evaluateRespiration() {
        if (respiratoryRate < 6 || respiratoryRate > 40) return VitalStatus.CRITICAL;
        if (respiratoryRate < 10 || respiratoryRate > 30) return VitalStatus.DANGER;
        if (respiratoryRate < 12 || respiratoryRate > 20) return VitalStatus.WARNING;
        return VitalStatus.NORMAL;
    }

    @Override
    public String toString() {
        return String.format(
            "HR:%d bpm | BP:%d/%d mmHg | Temp:%.1f°C | SpO2:%d%% | RR:%d br/min",
            heartRate, systolicBP, diastolicBP, temperature, oxygenSaturation, respiratoryRate
        );
    }
}

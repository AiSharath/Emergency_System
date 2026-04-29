# 🏥 Hospital Emergency Alert System

A real-time, console-based hospital emergency alert system built in Java. It monitors patient vital signs, automatically classifies alert severity, notifies on-duty staff, and contacts emergency contacts when a critical situation is detected.

---

## 📋 Table of Contents

- [Overview](#overview)
- [Features](#features)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [Usage](#usage)
- [Alert Levels](#alert-levels)
- [Vital Sign Thresholds](#vital-sign-thresholds)
- [Pre-Built Scenarios](#pre-built-scenarios)

---

## Overview

The Hospital Emergency Alert System simulates a real-time patient monitoring environment. When a patient's vitals are updated, the system automatically analyses them using a rule-based engine, raises alerts with appropriate severity levels, routes notifications to the right hospital staff, and — in critical cases — calls the patient's registered emergency contacts.

---

## ✨ Features

- **Real-time Vital Monitoring** — tracks Heart Rate, Blood Pressure, Temperature, SpO₂, and Respiratory Rate
- **Automated Alert Engine** — classifies vitals into NORMAL / WARNING / DANGER / CRITICAL states and maps them to actionable alert levels
- **Smart Staff Notification** — notifies on-duty ward staff and escalates HIGH/CRITICAL alerts to all on-duty doctors
- **Emergency Contact Calling** — automatically pages a patient's next-of-kin for CRITICAL alerts
- **Alert Lifecycle Management** — view active alerts, acknowledge them by name, and browse the full alert history
- **Pre-Built Scenarios** — run realistic clinical simulations (Cardiac Arrest, Hypotensive Shock, Respiratory Distress, Fever Spike, Normal Recovery) with one keypress
- **Patient & Staff Management** — register new patients, assign emergency contacts, and maintain a full staff roster
- **Color-coded Console UI** — ANSI-styled terminal interface for clear, at-a-glance status reading

---

## 📁 Project Structure

```
Emergency_System/
├── src/
│   ├── app/
│   │   └── EmergencyAlertSystem.java   # Main entry point & CLI menu
│   ├── core/
│   │   └── Hospital.java               # Top-level hospital aggregate
│   ├── engine/
│   │   └── AlertEngine.java            # Vital analysis & alert generation
│   ├── model/
│   │   ├── Alert.java                  # Alert data model
│   │   ├── AlertLevel.java             # LOW / MEDIUM / HIGH / CRITICAL enum
│   │   ├── EmergencyContact.java       # Next-of-kin contact model
│   │   ├── Patient.java                # Patient data & vital history
│   │   ├── StaffMember.java            # Hospital staff model
│   │   ├── StaffRole.java              # DOCTOR / NURSE / PARAMEDIC enum
│   │   ├── VitalSigns.java             # Vitals & per-parameter evaluation
│   │   └── VitalStatus.java            # NORMAL / WARNING / DANGER / CRITICAL enum
│   └── service/
│       ├── AlertManager.java           # Alert storage, display & acknowledgement
│       └── NotificationService.java    # Staff & emergency contact notification
└── out/                                # Compiled .class files
```

---

## 🚀 Getting Started

### Prerequisites

- Java 17 or later
- A terminal that supports ANSI colour codes (Linux/macOS Terminal, Windows Terminal)

### Compile

From the project root:

```bash
javac -d out -sourcepath src src/app/EmergencyAlertSystem.java
```

### Run

```bash
java -cp out app.EmergencyAlertSystem
```

The system will load demo data automatically and drop you into the main menu.

---

## 🖥️ Usage

The main menu provides 9 options:

```
┌─────────────────────────────────────────┐
│     EMERGENCY ALERT SYSTEM  v1.0        │
│     City General Hospital               │
├─────────────────────────────────────────┤
│  1. View Patients                       │
│  2. View Staff                          │
│  3. Update Patient Vitals               │
│  4. Run Pre-Built Scenario              │
│  5. Add New Patient                     │
│  6. Acknowledge Alert                   │
│  7. View Active Alerts                  │
│  8. View Alert History                  │
│  9. Exit                                │
└─────────────────────────────────────────┘
```

**Typical workflow:**
1. Select **View Patients** to see all registered patients and their current vital status.
2. Select **Update Patient Vitals** and enter readings for a patient.
3. If any vital falls outside the normal range, an alert fires automatically — staff are notified immediately on screen.
4. Select **View Active Alerts** to see all unacknowledged alerts.
5. Select **Acknowledge Alert** and enter the alert ID and your name to resolve it.
6. Use **View Alert History** for a full audit trail with acknowledgement status.

---

## 🚨 Alert Levels

| Level | Symbol | Trigger |
|-------|--------|---------|
| LOW | ⚠️ | One or more vitals in WARNING range |
| HIGH | 🔴 | One or more vitals in DANGER range |
| CRITICAL | 🚨 | One or more vitals in CRITICAL range — also triggers emergency contact calls |

> MEDIUM level is defined in the enum and available for future escalation logic.

---

## 📊 Vital Sign Thresholds

| Parameter | Normal | Warning | Danger | Critical |
|-----------|--------|---------|--------|----------|
| Heart Rate (bpm) | 60 – 100 | 50–59 / 101–150 | < 50 / > 150 | < 30 / > 180 |
| Systolic BP (mmHg) | 100 – 140 | 90–99 / 141–180 | < 90 / > 180 | < 70 / > 200 |
| Temperature (°C) | 36.0 – 38.0 | 35.5–35.9 / 38.1–39.5 | < 35.5 / > 39.5 | < 34.0 / > 40.5 |
| SpO₂ (%) | ≥ 95 | 90 – 94 | 85 – 89 | < 85 |
| Respiratory Rate (br/min) | 12 – 20 | 10–11 / 21–30 | < 10 / > 30 | < 6 / > 40 |

The `AlertEngine` evaluates each parameter independently and escalates to the worst observed status.

---

## 🎬 Pre-Built Scenarios

| # | Scenario | Patient | Notable Vitals |
|---|----------|---------|----------------|
| 1 | Cardiac Arrest | P001 – Arjun Mehta | HR 28, SpO₂ 82%, RR 8 |
| 2 | Hypotensive Shock | P002 – Priya Sharma | HR 130, Diastolic BP 48 |
| 3 | Respiratory Distress | P003 – Ravi Kumar | SpO₂ 83%, RR 38 |
| 4 | Fever Spike | P004 – Anita Nair | Temp 40.8°C, HR 102 |
| 5 | Normal Recovery | P001 – Arjun Mehta | All vitals back to normal |

---

## 🏗️ Architecture

```
EmergencyAlertSystem (CLI)
        │
        ▼
    Hospital  ──────────────────────────────────────────┐
        │                                               │
  ┌─────┴──────┐                              AlertManager
  │  Patients  │  ── updateVitals() ──►   AlertEngine.analyse()
  │   Staff    │                               │
  └────────────┘                      Alert created if not NORMAL
                                               │
                                    ┌──────────┴──────────┐
                               NotificationService    AlertHistory
                                    │
                          ┌─────────┴──────────┐
                     Notify Staff         Notify Emergency
                   (ward + doctors)       Contacts (CRITICAL only)
```

The system follows a clean layered design:

- **`model/`** — pure data classes with no side effects
- **`engine/`** — stateless rule evaluation; easy to extend with new vital parameters
- **`service/`** — alert lifecycle management and notification dispatch
- **`core/`** — the `Hospital` class acts as a facade over the full domain
- **`app/`** — thin CLI layer that only handles I/O

---

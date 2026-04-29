package app;

import core.Hospital;
import java.util.Scanner;
import model.EmergencyContact;
import model.Patient;
import model.StaffMember;
import model.StaffRole;
import model.VitalSigns;
import model.VitalStatus;

public class EmergencyAlertSystem {

    static final String RESET  = "\033[0m";
    static final String BOLD   = "\033[1m";
    static final String GREEN  = "\033[32;1m";
    static final String CYAN   = "\033[36;1m";
    static final String YELLOW = "\033[33;1m";
    static final String RED    = "\033[31;1m";
    static final String WHITE  = "\033[37;1m";

    static Hospital hospital;
    static Scanner  scanner = new Scanner(System.in);

    public static void main(String[] args) {
        clearScreen();
        printBanner();

        hospital = new Hospital("City General Hospital");
        seedDemoData();

        System.out.println(GREEN + "\n  ✔  Demo data loaded. Hospital session started." + RESET);
        pressEnter();

        boolean running = true;
        while (running) {
            printMainMenu();
            int choice = readInt("  Enter choice: ");
            switch (choice) {
                case 1  -> viewPatients();
                case 2  -> viewStaff();
                case 3  -> updateVitalsMenu();
                case 4  -> simulateScenario();
                case 5  -> addPatientMenu();
                case 6  -> acknowledgeAlertMenu();
                case 7  -> hospital.displayActiveAlerts();
                case 8  -> hospital.displayAlertHistory();
                case 9  -> { printFarewell(); running = false; }
                default -> System.out.println(YELLOW + "  ⚠  Invalid option." + RESET);
            }
            if (running) pressEnter();
        }
        scanner.close();
    }

    static void printMainMenu() {
        System.out.println("\n" + BOLD + CYAN +
            "  ┌─────────────────────────────────────────┐\n" +
            "  │     EMERGENCY ALERT SYSTEM  v1.0         │\n" +
            "  │     " + hospital.getName() + "          │\n" +
            "  ├─────────────────────────────────────────┤\n" +
            "  │  1. View Patients                       │\n" +
            "  │  2. View Staff                          │\n" +
            "  │  3. Update Patient Vitals               │\n" +
            "  │  4. Run Pre-Built Scenario              │\n" +
            "  │  5. Add New Patient                     │\n" +
            "  │  6. Acknowledge Alert                   │\n" +
            "  │  7. View Active Alerts                  │\n" +
            "  │  8. View Alert History                  │\n" +
            "  │  9. Exit                                │\n" +
            "  └─────────────────────────────────────────┘" + RESET);
    }

    static void viewPatients() {
        hospital.displayPatients();
        String id = readLine("  Enter Patient ID for details (or ENTER to skip): ");
        if (!id.isBlank()) showPatientDetails(id.toUpperCase());
    }

    static void showPatientDetails(String id) {
        Patient p = hospital.getPatients().get(id);
        if (p == null) { System.out.println(RED + "  Patient not found." + RESET); return; }

        System.out.println("\n" + BOLD + WHITE + "  ─── Patient Details ──────────────────────────" + RESET);
        System.out.printf("  ID        : %s%n", p.getPatientId());
        System.out.printf("  Name      : %s%n", p.getName());
        System.out.printf("  Age       : %d%n", p.getAge());
        System.out.printf("  Ward      : %s%n", p.getWard());
        System.out.printf("  Condition : %s%n", p.getCondition());

        if (p.getCurrentVitals() != null)
            System.out.printf("  Vitals    : %s%n", p.getCurrentVitals());
        else
            System.out.println("  Vitals    : Not yet recorded");

        System.out.println("  Emergency Contacts:");
        if (p.getEmergencyContacts().isEmpty())
            System.out.println("    (none)");
        else
            p.getEmergencyContacts().forEach(c -> System.out.println("    • " + c));

        System.out.println("  Vital History Entries: " + p.getVitalHistory().size());
    }

    static void viewStaff() { hospital.displayStaff(); }

    static void updateVitalsMenu() {
        hospital.displayPatients();
        String pid = readLine("  Enter Patient ID: ").toUpperCase();
        if (!hospital.getPatients().containsKey(pid)) {
            System.out.println(RED + "  Patient not found." + RESET); return;
        }

        System.out.println(YELLOW + "\n  Enter vitals for patient " + pid + RESET);
        int    hr   = readInt("  Heart Rate (bpm)           : ");
        int    sbp  = readInt("  Systolic BP (mmHg)         : ");
        int    dbp  = readInt("  Diastolic BP (mmHg)        : ");
        double temp = readDouble("  Temperature (°C)           : ");
        int    spo2 = readInt("  Oxygen Saturation (%)      : ");
        int    rr   = readInt("  Respiratory Rate (br/min)  : ");

        VitalSigns vitals = new VitalSigns(hr, sbp, dbp, temp, spo2, rr);
        System.out.println("\n  Processing vitals...");
        hospital.updateVitals(pid, vitals);

        if (hospital.getPatients().get(pid).getCurrentVitals().getOverallStatus() == VitalStatus.NORMAL)
            System.out.println(GREEN + "  ✔ Vitals are within normal range." + RESET);
    }

    static void addPatientMenu() {
        System.out.println(BOLD + "\n  ─── Register New Patient ───────────────────" + RESET);
        String id   = readLine("  Patient ID (e.g. P010)    : ").toUpperCase();
        String name = readLine("  Full Name                 : ");
        int    age  = readInt ("  Age                       : ");
        String ward = readLine("  Ward (e.g. ICU, Cardio)   : ");
        String cond = readLine("  Medical Condition         : ");

        Patient p = new Patient(id, name, age, ward, cond);

        String addContact = readLine("  Add emergency contact? (y/n): ");
        if (addContact.equalsIgnoreCase("y")) {
            String cn  = readLine("  Contact Name              : ");
            String rel = readLine("  Relationship              : ");
            String ph  = readLine("  Phone Number              : ");
            p.addEmergencyContact(new EmergencyContact(cn, rel, ph));
        }

        hospital.registerPatient(p);
        System.out.println(GREEN + "  ✔ Patient " + name + " registered successfully." + RESET);
    }

    static void acknowledgeAlertMenu() {
        hospital.displayActiveAlerts();
        int    id   = readInt ("  Enter Alert ID to acknowledge: ");
        String name = readLine("  Your name                    : ");

        if (hospital.acknowledgeAlert(id, name))
            System.out.println(GREEN + "  ✔ Alert #" + id + " acknowledged by " + name + "." + RESET);
        else
            System.out.println(RED + "  ✘ Alert not found or already acknowledged." + RESET);
    }

    static void simulateScenario() {
        System.out.println(BOLD + "\n  ─── Pre-Built Scenarios ────────────────────" + RESET);
        System.out.println("  1. Cardiac Arrest (P001)");
        System.out.println("  2. Hypotensive Shock (P002)");
        System.out.println("  3. Respiratory Distress (P003)");
        System.out.println("  4. Fever Spike (P004)");
        System.out.println("  5. Normal Recovery Update (P001)");

        int sc = readInt("  Select scenario: ");
        System.out.println("\n  🔄 Running scenario...");

        switch (sc) {
            case 1 -> hospital.updateVitals("P001", new VitalSigns(28, 65, 40, 36.5, 82, 8));
            case 2 -> hospital.updateVitals("P002", new VitalSigns(130, 72, 48, 36.8, 94, 22));
            case 3 -> hospital.updateVitals("P003", new VitalSigns(110, 135, 88, 37.2, 83, 38));
            case 4 -> hospital.updateVitals("P004", new VitalSigns(102, 118, 76, 40.8, 96, 21));
            case 5 -> hospital.updateVitals("P001", new VitalSigns(74,  120, 80, 36.8, 98, 16));
            default -> System.out.println(YELLOW + "  ⚠  Invalid scenario." + RESET);
        }
    }

    static void seedDemoData() {
        Patient p1 = new Patient("P001", "Arjun Mehta",   62, "ICU",     "Post-Cardiac Surgery");
        Patient p2 = new Patient("P002", "Priya Sharma",  45, "Cardio",  "Hypertension");
        Patient p3 = new Patient("P003", "Ravi Kumar",    70, "General", "COPD");
        Patient p4 = new Patient("P004", "Anita Nair",    38, "General", "Pneumonia");
        Patient p5 = new Patient("P005", "Suresh Patil",  55, "Neuro",   "Post-Stroke");

        p1.addEmergencyContact(new EmergencyContact("Meera Mehta",  "Wife",       "+91-9876543210"));
        p1.addEmergencyContact(new EmergencyContact("Rahul Mehta",  "Son",        "+91-9876543211"));
        p2.addEmergencyContact(new EmergencyContact("Vikram Sharma","Husband",    "+91-9765432109"));
        p3.addEmergencyContact(new EmergencyContact("Kavya Kumar",  "Daughter",   "+91-9654321098"));
        p4.addEmergencyContact(new EmergencyContact("Deepak Nair",  "Husband",    "+91-9543210987"));
        p5.addEmergencyContact(new EmergencyContact("Lata Patil",   "Wife",       "+91-9432109876"));

        p1.updateVitals(new VitalSigns(78, 122, 80, 36.9, 97, 16));
        p2.updateVitals(new VitalSigns(82, 138, 90, 36.7, 98, 18));
        p3.updateVitals(new VitalSigns(88, 125, 82, 37.1, 92, 19));
        p4.updateVitals(new VitalSigns(95, 115, 75, 38.2, 95, 20));
        p5.updateVitals(new VitalSigns(70, 118, 78, 36.6, 98, 14));

        hospital.registerPatient(p1);
        hospital.registerPatient(p2);
        hospital.registerPatient(p3);
        hospital.registerPatient(p4);
        hospital.registerPatient(p5);

        hospital.registerStaff(new StaffMember("S001", "Dr. Karan Verma",   StaffRole.DOCTOR,    "ICU",     "+91-9111111101"));
        hospital.registerStaff(new StaffMember("S002", "Dr. Sana Iyer",     StaffRole.DOCTOR,    "Cardio",  "+91-9111111102"));
        hospital.registerStaff(new StaffMember("S003", "Nurse Pooja Singh", StaffRole.NURSE,     "ICU",     "+91-9111111103"));
        hospital.registerStaff(new StaffMember("S004", "Nurse Amit Roy",    StaffRole.NURSE,     "General", "+91-9111111104"));
        hospital.registerStaff(new StaffMember("S005", "Para. Dinesh Rao",  StaffRole.PARAMEDIC, "ICU",     "+91-9111111105"));
        hospital.registerStaff(new StaffMember("S006", "Dr. Neha Gupta",    StaffRole.DOCTOR,    "General", "+91-9111111106"));
        hospital.registerStaff(new StaffMember("S007", "Nurse Tara Joshi",  StaffRole.NURSE,     "Neuro",   "+91-9111111107"));
    }

    static void printBanner() {
        System.out.println(RED + BOLD);
        System.out.println("  ╔══════════════════════════════════════════════════════╗");
        System.out.println("  ║                                                      ║");
        System.out.println("  ║   🏥  HOSPITAL EMERGENCY ALERT SYSTEM  🏥            ║");
        System.out.println("  ║         Real-Time Patient Monitoring                 ║");
        System.out.println("  ║                                                      ║");
        System.out.println("  ╚══════════════════════════════════════════════════════╝");
        System.out.println(RESET);
    }

    static void printFarewell() {
        System.out.println(GREEN + BOLD + "\n  Session ended. Stay safe. 👋\n" + RESET);
    }

    static void clearScreen() {
        System.out.print("\033[H\033[2J");
        System.out.flush();
    }

    static void pressEnter() {
        System.out.print(WHITE + "\n  Press ENTER to continue..." + RESET);
        scanner.nextLine();
    }

    static String readLine(String prompt) {
        System.out.print(WHITE + prompt + RESET);
        return scanner.nextLine().trim();
    }

    static int readInt(String prompt) {
        while (true) {
            try {
                System.out.print(WHITE + prompt + RESET);
                return Integer.parseInt(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(YELLOW + "  Please enter a valid integer." + RESET);
            }
        }
    }

    static double readDouble(String prompt) {
        while (true) {
            try {
                System.out.print(WHITE + prompt + RESET);
                return Double.parseDouble(scanner.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.println(YELLOW + "  Please enter a valid number." + RESET);
            }
        }
    }
}

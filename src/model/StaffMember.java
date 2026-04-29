package model;

public class StaffMember {
    private final String staffId;
    private final String name;
    private final StaffRole role;
    private final String ward;
    private final String phone;
    private boolean onDuty;

    public StaffMember(String staffId, String name, StaffRole role, String ward, String phone) {
        this.staffId = staffId;
        this.name = name;
        this.role = role;
        this.ward = ward;
        this.phone = phone;
        this.onDuty = true;
    }

    public String getStaffId() { return staffId; }
    public String getName() { return name; }
    public StaffRole getRole() { return role; }
    public String getWard() { return ward; }
    public String getPhone() { return phone; }
    public boolean isOnDuty() { return onDuty; }
    public void setOnDuty(boolean onDuty) { this.onDuty = onDuty; }

    @Override
    public String toString() {
        return String.format("[%s] %s – %s (%s) %s",
            staffId, name, role, ward, onDuty ? "✔ ON DUTY" : "✘ OFF DUTY");
    }
}

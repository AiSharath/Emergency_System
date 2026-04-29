package model;

public class EmergencyContact {
    private final String name;
    private final String relationship;
    private final String phone;

    public EmergencyContact(String name, String relationship, String phone) {
        this.name = name;
        this.relationship = relationship;
        this.phone = phone;
    }

    public String getName() { return name; }
    public String getRelationship() { return relationship; }
    public String getPhone() { return phone; }

    @Override
    public String toString() {
        return String.format("%s (%s) – %s", name, relationship, phone);
    }
}

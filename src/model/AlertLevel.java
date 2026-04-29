package model;

public enum AlertLevel {
    LOW("⚠  LOW", "\033[33m"),          // yellow
    MEDIUM("🔶 MEDIUM", "\033[33;1m"),  // bold yellow
    HIGH("🔴 HIGH", "\033[31m"),        // red
    CRITICAL("🚨 CRITICAL", "\033[31;1m"); // bold red

    public final String label;
    public final String color;

    AlertLevel(String label, String color) {
        this.label = label;
        this.color = color;
    }
}

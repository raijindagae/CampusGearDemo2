/**
 * CampusGear - Equipment Borrowing Application (KICT, IIUM)
 * BICS 1304 Object-Oriented Programming, Section 4, Group 1
 *
 * Author : Muhammad Raziq Afif bin Md Rinohelmi
 * Matric : 2611265
 *
 * An item that can be borrowed (laptop, projector, speaker, etc.).
 */
public class Equipment {

    private String name;
    private boolean available;

    public Equipment(String name) {
        this.name = name;
        this.available = true;
    }

    public String getName() {
        return name;
    }

    public boolean isAvailable() {
        return available;
    }

    public void setAvailable(boolean available) {
        this.available = available;
    }

    public void showInfo() {
        System.out.println("Equipment: " + name + " | Available: " + (available ? "Yes" : "No"));
    }
}

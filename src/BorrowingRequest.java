/**
 * CampusGear - Equipment Borrowing Application (KICT, IIUM)
 * BICS 1304 Object-Oriented Programming, Section 4, Group 1
 *
 * Author : Muhammad Raziq Afif bin Md Rinohelmi
 * Matric : 2611265
 *
 * A request made by a Borrower for one piece of Equipment.
 * Status values: Pending, Approved, Rejected, Cancelled, Returned.
 */
public class BorrowingRequest {

    private Borrower borrower;
    private Equipment equipment;
    private String status;

    public BorrowingRequest(Borrower borrower, Equipment equipment) {
        this.borrower = borrower;
        this.equipment = equipment;
        this.status = "Pending";
    }

    public Borrower getBorrower() {
        return borrower;
    }

    public Equipment getEquipment() {
        return equipment;
    }

    public String getStatus() {
        return status;
    }

    public void approve() {
        if (!status.equals("Pending")) {
            System.out.println("Only a pending request can be approved.");
        } else if (!equipment.isAvailable()) {
            System.out.println(equipment.getName() + " is not available.");
        } else {
            status = "Approved";
            equipment.setAvailable(false);
        }
    }

    public void reject() {
        if (status.equals("Pending")) {
            status = "Rejected";
        } else {
            System.out.println("Only a pending request can be rejected.");
        }
    }

    public boolean cancel() {
        if (status.equals("Pending")) {
            status = "Cancelled";
            return true;
        }
        return false;
    }

    public void recordReturn() {
        if (status.equals("Approved")) {
            status = "Returned";
            equipment.setAvailable(true);
        } else {
            System.out.println("Only an approved request can be returned.");
        }
    }

    public void showInfo() {
        System.out.println("Request: " + borrower.getName() + " (" + borrower.getMatricNumber() + ")"
                + " -> " + equipment.getName() + " | Status: " + status);
    }
}

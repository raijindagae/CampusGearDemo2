import java.util.ArrayList;

/**
 * CampusGear - Equipment Borrowing Application (KICT, IIUM)
 * BICS 1304 Object-Oriented Programming, Section 4, Group 1
 *
 * Author : Muhammad Raziq Afif bin Md Rinohelmi
 * Matric : 2611265
 *
 * Administrator who manages equipment and reviews borrowing requests.
 * Aggregation: the Equipment objects exist independently of the Admin.
 */
public class Admin extends User {

    private ArrayList<Equipment> equipmentList;

    public Admin(String name, String matricNumber) {
        super(name, matricNumber);
        this.equipmentList = new ArrayList<>();
    }

    public void addEquipment(Equipment item) {
        equipmentList.add(item);
    }

    public void showEquipment() {
        if (equipmentList.isEmpty()) {
            System.out.println("No equipment registered.");
            return;
        }
        for (int i = 0; i < equipmentList.size(); i++) {
            System.out.print((i + 1) + ". ");
            equipmentList.get(i).showInfo();
        }
    }

    public Equipment getEquipment(int number) {
        if (number >= 1 && number <= equipmentList.size()) {
            return equipmentList.get(number - 1);
        }
        return null;
    }

    public void approveRequest(BorrowingRequest request) {
        request.approve();
    }

    public void rejectRequest(BorrowingRequest request) {
        request.reject();
    }

    public void recordReturn(BorrowingRequest request) {
        request.recordReturn();
    }
}

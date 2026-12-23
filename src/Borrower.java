import java.util.ArrayList;

/**
 * CampusGear - Equipment Borrowing Application (KICT, IIUM)
 * BICS 1304 Object-Oriented Programming, Section 4, Group 1
 *
 * Author : Muhammad Raziq Afif bin Md Rinohelmi
 * Matric : 2611265
 *
 * A student or staff member who borrows equipment.
 * Composition: a Borrower creates and owns its BorrowingRequests.
 */
public class Borrower extends User {

    private ArrayList<BorrowingRequest> requests;

    public Borrower(String name, String matricNumber) {
        super(name, matricNumber);
        this.requests = new ArrayList<>();
    }

    public BorrowingRequest makeRequest(Equipment item) {
        BorrowingRequest request = new BorrowingRequest(this, item);
        requests.add(request);
        return request;
    }

    public boolean cancelRequest(BorrowingRequest request) {
        return requests.contains(request) && request.cancel();
    }

    public ArrayList<BorrowingRequest> getRequests() {
        return requests;
    }
}

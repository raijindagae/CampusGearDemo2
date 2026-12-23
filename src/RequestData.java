import java.util.ArrayList;
import java.util.List;

import javafx.collections.FXCollections;
import javafx.collections.ObservableList;

/**
 * CampusGear - Equipment Borrowing Application (KICT, IIUM)
 * BICS 1304 Object-Oriented Programming, Section 4, Group 1
 *
 * Author : Muhammad Raziq Afif bin Md Rinohelmi
 * Matric : 2611265
 *
 * Holds the admin, equipment and requests that both screens share.
 * Create it ONCE when the program starts and give it to every screen.
 */
public class RequestData {

    private final Admin admin = new Admin("Admin KICT", "A0001");
    private final ObservableList<Equipment> equipment = FXCollections.observableArrayList();
    private final ObservableList<BorrowingRequest> requests = FXCollections.observableArrayList();
    private final List<Runnable> listeners = new ArrayList<>();

    public RequestData() {
        String[] names = {"Laptop", "Projector", "Microphone", "Camera", "HDMI Cable"};
        for (String name : names) {
            Equipment item = new Equipment(name);
            admin.addEquipment(item);
            equipment.add(item);
        }
    }

    public Admin getAdmin() {
        return admin;
    }

    public ObservableList<Equipment> getEquipment() {
        return equipment;
    }

    public ObservableList<BorrowingRequest> getRequests() {
        return requests;
    }

    public void addChangeListener(Runnable listener) {
        listeners.add(listener);
    }

    // call this after any action so that every screen redraws
    public void changed() {
        for (int i = 0; i < equipment.size(); i++) {
            equipment.set(i, equipment.get(i));   // redraws the availability dots
        }
        for (Runnable listener : listeners) {
            listener.run();
        }
    }
}

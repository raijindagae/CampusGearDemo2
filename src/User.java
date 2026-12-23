/**
 * CampusGear - Equipment Borrowing Application (KICT, IIUM)
 * BICS 1304 Object-Oriented Programming, Section 4, Group 1
 *
 * Author : Muhammad Raziq Afif bin Md Rinohelmi
 * Matric : 2611265
 *
 * Parent class for every person who uses CampusGear.
 */
public class User {

    private String name;
    private String matricNumber;

    public User(String name, String matricNumber) {
        this.name = name;
        this.matricNumber = matricNumber;
    }

    public String getName() {
        return name;
    }

    public String getMatricNumber() {
        return matricNumber;
    }
}

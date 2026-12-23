import javafx.application.Application;
import javafx.scene.Scene;
import javafx.stage.Stage;

/**
 * CampusGear - Equipment Borrowing Application (KICT, IIUM)
 * BICS 1304 Object-Oriented Programming, Section 4, Group 1
 *
 * Author : Muhammad Raziq Afif bin Md Rinohelmi
 * Matric : 2611265
 *
 * Test launcher: opens the borrower window and the admin window.
 * The group's login page will later open one of these screens instead.
 */
public class BorrowingRequestApp extends Application {

    @Override
    public void start(Stage stage) {
        RequestData data = new RequestData();   // shared by both screens

        // test borrower, until the login page passes in the real one
        Borrower borrower = new Borrower("Ali bin Abu", "2611265");

        stage.setTitle("CampusGear - Borrower");
        stage.setScene(new Scene(new BorrowerRequestPane(data, borrower), 620, 600));
        stage.setX(40);
        stage.setY(60);
        stage.show();

        Stage adminStage = new Stage();
        adminStage.setTitle("CampusGear - Admin");
        adminStage.setScene(new Scene(new AdminRequestPane(data), 700, 600));
        adminStage.setX(680);
        adminStage.setY(60);
        adminStage.show();
    }

    public static void main(String[] args) {
        launch(args);
    }
}

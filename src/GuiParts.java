import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListCell;
import javafx.scene.control.TableCell;
import javafx.scene.layout.HBox;
import javafx.scene.layout.VBox;
import javafx.scene.paint.Color;
import javafx.scene.shape.Circle;

/**
 * CampusGear - Equipment Borrowing Application (KICT, IIUM)
 * BICS 1304 Object-Oriented Programming, Section 4, Group 1
 *
 * Author : Muhammad Raziq Afif bin Md Rinohelmi
 * Matric : 2611265
 *
 * Small pieces of the GUI that both screens use.
 */
public class GuiParts {

    public static final String PENDING = "Pending";
    public static final String APPROVED = "Approved";
    public static final String TEAL = "#00695C";

    public static VBox header(String title, String subtitle) {
        Label titleLabel = new Label(title);
        titleLabel.setStyle("-fx-text-fill: white; -fx-font-size: 22; -fx-font-weight: bold;");
        Label subtitleLabel = new Label(subtitle);
        subtitleLabel.setStyle("-fx-text-fill: #B2DFDB;");
        VBox box = new VBox(titleLabel, subtitleLabel);
        box.setPadding(new Insets(14, 20, 14, 20));
        box.setStyle("-fx-background-color: " + TEAL + ";");
        return box;
    }

    public static Label sectionTitle(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-font-size: 15; -fx-font-weight: bold; -fx-text-fill: " + TEAL + ";");
        return label;
    }

    public static Label fieldLabel(String text) {
        Label label = new Label(text);
        label.setStyle("-fx-font-weight: bold; -fx-text-fill: #37474F;");
        return label;
    }

    public static void styleButton(Button button, String colour) {
        button.setStyle("-fx-background-color: " + colour + "; -fx-text-fill: white; "
                + "-fx-font-weight: bold; -fx-padding: 7 14;");
    }

    public static HBox messageBar(Label message) {
        HBox bar = new HBox(message);
        bar.setPadding(new Insets(8, 20, 8, 20));
        bar.setStyle("-fx-background-color: white; -fx-border-color: #CFD8DC; -fx-border-width: 1 0 0 0;");
        return bar;
    }

    public static void showMessage(Label label, String text, boolean isError) {
        label.setText(text);
        label.setStyle("-fx-text-fill: " + (isError ? "#C62828" : "#2E7D32") + ";");
    }

    /** Shows an equipment item with a green (available) or red (on loan) dot. */
    public static class EquipmentCell extends ListCell<Equipment> {

        private final String emptyText;

        public EquipmentCell() {
            this("");
        }

        public EquipmentCell(String emptyText) {
            this.emptyText = emptyText;
        }

        @Override
        protected void updateItem(Equipment item, boolean empty) {
            super.updateItem(item, empty);
            if (empty || item == null) {
                setText(emptyText);
                setGraphic(null);
                return;
            }
            setText(item.getName() + "  -  " + (item.isAvailable() ? "Available" : "On loan"));
            setGraphic(new Circle(5, Color.web(item.isAvailable() ? "#2E7D32" : "#C62828")));
        }
    }

    /** Shows the status of a request as a coloured badge. */
    public static class StatusCell extends TableCell<BorrowingRequest, String> {

        @Override
        protected void updateItem(String status, boolean empty) {
            super.updateItem(status, empty);
            if (empty || status == null) {
                setGraphic(null);
                return;
            }
            String colour;
            switch (status) {
                case APPROVED:   colour = "#2E7D32"; break;
                case "Rejected": colour = "#C62828"; break;
                case PENDING:    colour = "#EF6C00"; break;
                default:         colour = "#607D8B";
            }
            Label badge = new Label(status);
            badge.setStyle("-fx-background-color: " + colour + "; -fx-text-fill: white; "
                    + "-fx-font-weight: bold; -fx-background-radius: 10; -fx-padding: 2 10;");
            setGraphic(badge);
        }
    }
}

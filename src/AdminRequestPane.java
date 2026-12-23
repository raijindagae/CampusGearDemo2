import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.geometry.Insets;
import javafx.geometry.Pos;
import javafx.scene.control.Button;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.HBox;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
 
/**
 * CampusGear - Equipment Borrowing Application (KICT, IIUM)
 * BICS 1304 Object-Oriented Programming, Section 4, Group 1
 *
 * Author : Muhammad Raziq Afif bin Md Rinohelmi
 * Matric : 2611265
 *
 * JavaFX screen for the ADMIN side of BorrowingRequest (Practical Demo Part 2).
 * The admin sees every request and can approve, reject or record the return.
 *
 * Inheritance   : extends BorderPane.
 * Encapsulation : controls and data are private.
 */
public class AdminRequestPane extends BorderPane {
 
    private final RequestData data;
 
    private final TableView<BorrowingRequest> table = new TableView<>();
    private final Label summaryLabel = new Label();
    private final Label detailBorrower = new Label("-");
    private final Label detailEquipment = new Label("-");
    private final Label detailStatus = new Label("-");
    private final Button approveBtn = new Button("Approve");
    private final Button rejectBtn = new Button("Reject");
    private final Button returnBtn = new Button("Record Return");
    private final Label messageLabel = new Label();
 
    public AdminRequestPane(RequestData data) {
        this.data = data;
 
        setTop(GuiParts.header("CampusGear  -  Admin", "Review requests and record returns"));
        setLeft(buildLeftPanel());
        setCenter(buildCenterPanel());
        setBottom(GuiParts.messageBar(messageLabel));
        setStyle("-fx-background-color: #ECEFF1;");
 
        setIds();
        wireEvents();
        refresh();
        GuiParts.showMessage(messageLabel, "Select a request in the table to review it.", false);
    }
 
    // ------------------------------------------------------------------
    // Layout
    // ------------------------------------------------------------------
 
    private VBox buildLeftPanel() {
        ListView<Equipment> availability = new ListView<>(data.getEquipment());
        availability.setCellFactory(list -> new GuiParts.EquipmentCell());
        availability.setFocusTraversable(false);
        VBox.setVgrow(availability, Priority.ALWAYS);
 
        VBox panel = new VBox(8, GuiParts.sectionTitle("Equipment Availability"), availability);
        panel.setPadding(new Insets(16));
        panel.setPrefWidth(250);
        panel.setStyle("-fx-background-color: white; -fx-border-color: #CFD8DC; -fx-border-width: 0 1 0 0;");
        return panel;
    }
 
    private VBox buildCenterPanel() {
        TableColumn<BorrowingRequest, String> borrowerCol = new TableColumn<>("Borrower");
        borrowerCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getBorrower().getName()));
        TableColumn<BorrowingRequest, String> matricCol = new TableColumn<>("Matric No.");
        matricCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getBorrower().getMatricNumber()));
        TableColumn<BorrowingRequest, String> equipCol = new TableColumn<>("Equipment");
        equipCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getEquipment().getName()));
        TableColumn<BorrowingRequest, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getStatus()));
        statusCol.setCellFactory(col -> new GuiParts.StatusCell());
        table.getColumns().add(borrowerCol);
        table.getColumns().add(matricCol);
        table.getColumns().add(equipCol);
        table.getColumns().add(statusCol);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setItems(data.getRequests());
        table.setPlaceholder(new Label("No requests yet. They will appear here when a borrower sends one."));
        VBox.setVgrow(table, Priority.ALWAYS);
 
        summaryLabel.setStyle("-fx-text-fill: #607D8B;");
        HBox listHeader = new HBox(12, GuiParts.sectionTitle("All Requests"), summaryLabel);
        listHeader.setAlignment(Pos.BASELINE_LEFT);
 
        GridPane details = new GridPane();
        details.setHgap(14);
        details.setVgap(4);
        details.addRow(0, GuiParts.fieldLabel("Borrower:"), detailBorrower);
        details.addRow(1, GuiParts.fieldLabel("Equipment:"), detailEquipment);
        details.addRow(2, GuiParts.fieldLabel("Status:"), detailStatus);
 
        GuiParts.styleButton(approveBtn, "#2E7D32");
        GuiParts.styleButton(rejectBtn, "#C62828");
        GuiParts.styleButton(returnBtn, "#1565C0");
        approveBtn.setTooltip(new Tooltip("Approve a pending request (the equipment becomes on loan)"));
        rejectBtn.setTooltip(new Tooltip("Reject a pending request"));
        returnBtn.setTooltip(new Tooltip("The equipment was brought back"));
 
        VBox card = new VBox(8, GuiParts.sectionTitle("Selected Request"), details,
                new HBox(10, approveBtn, rejectBtn, returnBtn));
        card.setPadding(new Insets(12));
        card.setStyle("-fx-background-color: white; -fx-border-color: #CFD8DC; "
                + "-fx-background-radius: 6; -fx-border-radius: 6;");
 
        VBox panel = new VBox(10, listHeader, table, card);
        panel.setPadding(new Insets(16));
        return panel;
    }
 
    // ------------------------------------------------------------------
    // Events
    // ------------------------------------------------------------------
 
    private void wireEvents() {
        approveBtn.setOnAction(e -> approveSelected());
        rejectBtn.setOnAction(e -> rejectSelected());
        returnBtn.setOnAction(e -> returnSelected());
        table.getSelectionModel().selectedItemProperty().addListener((obs, o, n) -> refresh());
 
        // redraw when the borrower screen adds or cancels a request
        data.addChangeListener(this::refresh);
    }
 
    private void approveSelected() {
        BorrowingRequest request = table.getSelectionModel().getSelectedItem();
        if (request == null) {
            return;
        }
        data.getAdmin().approveRequest(request);
        data.changed();
        if (GuiParts.APPROVED.equals(request.getStatus())) {
            GuiParts.showMessage(messageLabel, "Approved. The " + request.getEquipment().getName() + " is now on loan.", false);
        } else {
            GuiParts.showMessage(messageLabel, "Cannot approve: the " + request.getEquipment().getName() + " is already on loan.", true);
        }
    }
 
    private void rejectSelected() {
        BorrowingRequest request = table.getSelectionModel().getSelectedItem();
        if (request == null) {
            return;
        }
        data.getAdmin().rejectRequest(request);
        data.changed();
        GuiParts.showMessage(messageLabel, "Request rejected.", false);
    }
 
    private void returnSelected() {
        BorrowingRequest request = table.getSelectionModel().getSelectedItem();
        if (request == null) {
            return;
        }
        data.getAdmin().recordReturn(request);
        data.changed();
        GuiParts.showMessage(messageLabel, "Return recorded. The " + request.getEquipment().getName() + " is available again.", false);
    }
 
    // ------------------------------------------------------------------
    // Redrawing
    // ------------------------------------------------------------------
 
    private void refresh() {
        table.refresh();
 
        long pending = data.getRequests().stream().filter(r -> GuiParts.PENDING.equals(r.getStatus())).count();
        long approved = data.getRequests().stream().filter(r -> GuiParts.APPROVED.equals(r.getStatus())).count();
        summaryLabel.setText(data.getRequests().size() + " total  |  " + pending + " pending  |  " + approved + " approved");
 
        BorrowingRequest request = table.getSelectionModel().getSelectedItem();
        if (request == null) {
            detailBorrower.setText("-");
            detailEquipment.setText("-");
            detailStatus.setText("Select a request in the table above");
        } else {
            detailBorrower.setText(request.getBorrower().getName() + " (" + request.getBorrower().getMatricNumber() + ")");
            detailEquipment.setText(request.getEquipment().getName());
            detailStatus.setText(request.getStatus());
        }
        boolean isPending = request != null && GuiParts.PENDING.equals(request.getStatus());
        boolean isApproved = request != null && GuiParts.APPROVED.equals(request.getStatus());
        approveBtn.setDisable(!isPending);
        rejectBtn.setDisable(!isPending);
        returnBtn.setDisable(!isApproved);
    }
 
    private void setIds() {
        table.setId("requestTable");
        approveBtn.setId("approveBtn");
        rejectBtn.setId("rejectBtn");
        returnBtn.setId("returnBtn");
    }
}

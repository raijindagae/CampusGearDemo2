import javafx.beans.property.ReadOnlyStringWrapper;
import javafx.collections.transformation.FilteredList;
import javafx.geometry.Insets;
import javafx.scene.control.Button;
import javafx.scene.control.ComboBox;
import javafx.scene.control.Label;
import javafx.scene.control.ListView;
import javafx.scene.control.Separator;
import javafx.scene.control.TableColumn;
import javafx.scene.control.TableView;
import javafx.scene.control.Tooltip;
import javafx.scene.layout.BorderPane;
import javafx.scene.layout.GridPane;
import javafx.scene.layout.Priority;
import javafx.scene.layout.VBox;
 
/**
 * CampusGear - Equipment Borrowing Application (KICT, IIUM)
 * BICS 1304 Object-Oriented Programming, Section 4, Group 1
 *
 * Author : Muhammad Raziq Afif bin Md Rinohelmi
 * Matric : 2611265
 *
 * JavaFX screen for the BORROWER side of BorrowingRequest (Practical Demo Part 2).
 * The logged-in borrower can make a request, see only their own requests
 * and cancel a pending one.
 *
 * Inheritance   : extends BorderPane.
 * Encapsulation : controls and data are private.
 */
public class BorrowerRequestPane extends BorderPane {
 
    private final RequestData data;
    private final Borrower borrower;   // the borrower who logged in
    private final FilteredList<BorrowingRequest> myRequests;
 
    private final ComboBox<Equipment> equipmentBox = new ComboBox<>();
    private final Button submitBtn = new Button("Submit Request");
 
    private final TableView<BorrowingRequest> table = new TableView<>();
    private final Label tablePlaceholder = new Label();
    private final Label detailEquipment = new Label("-");
    private final Label detailStatus = new Label("-");
    private final Button cancelBtn = new Button("Cancel Request");
    private final Label messageLabel = new Label();
 
    public BorrowerRequestPane(RequestData data, Borrower borrower) {
        this.data = data;
        this.borrower = borrower;
        this.myRequests = new FilteredList<>(data.getRequests(), r -> r.getBorrower().getMatricNumber()
                .equals(borrower.getMatricNumber()));
 
        setTop(GuiParts.header("CampusGear  -  Borrower", "Make a request and follow its status"));
        setLeft(buildLeftPanel());
        setCenter(buildCenterPanel());
        setBottom(GuiParts.messageBar(messageLabel));
        setStyle("-fx-background-color: #ECEFF1;");
 
        setIds();
        wireEvents();
        refresh();
        GuiParts.showMessage(messageLabel, "Choose the equipment you need.", false);
    }
 
    // ------------------------------------------------------------------
    // Layout
    // ------------------------------------------------------------------
 
    private VBox buildLeftPanel() {
        equipmentBox.setItems(data.getEquipment());
        equipmentBox.setPromptText("Choose equipment");
        equipmentBox.setMaxWidth(Double.MAX_VALUE);
        equipmentBox.setCellFactory(list -> new GuiParts.EquipmentCell());
        equipmentBox.setButtonCell(new GuiParts.EquipmentCell("Choose equipment"));
 
        submitBtn.setMaxWidth(Double.MAX_VALUE);
        GuiParts.styleButton(submitBtn, GuiParts.TEAL);
        submitBtn.setTooltip(new Tooltip("Send a new request (status: Pending)"));
 
        ListView<Equipment> availability = new ListView<>(data.getEquipment());
        availability.setCellFactory(list -> new GuiParts.EquipmentCell());
        availability.setPrefHeight(170);
        availability.setFocusTraversable(false);
 
        VBox panel = new VBox(8,
                GuiParts.sectionTitle("New Request"),
                GuiParts.fieldLabel("Equipment"), equipmentBox,
                submitBtn,
                new Separator(),
                GuiParts.sectionTitle("Equipment Availability"), availability);
        panel.setPadding(new Insets(16));
        panel.setPrefWidth(280);
        panel.setStyle("-fx-background-color: white; -fx-border-color: #CFD8DC; -fx-border-width: 0 1 0 0;");
        return panel;
    }
 
    private VBox buildCenterPanel() {
        TableColumn<BorrowingRequest, String> equipCol = new TableColumn<>("Equipment");
        equipCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getEquipment().getName()));
        TableColumn<BorrowingRequest, String> statusCol = new TableColumn<>("Status");
        statusCol.setCellValueFactory(c -> new ReadOnlyStringWrapper(c.getValue().getStatus()));
        statusCol.setCellFactory(col -> new GuiParts.StatusCell());
        table.getColumns().add(equipCol);
        table.getColumns().add(statusCol);
        table.setColumnResizePolicy(TableView.CONSTRAINED_RESIZE_POLICY);
        table.setItems(myRequests);
        table.setPlaceholder(tablePlaceholder);
        VBox.setVgrow(table, Priority.ALWAYS);
 
        GridPane details = new GridPane();
        details.setHgap(14);
        details.setVgap(4);
        details.addRow(0, GuiParts.fieldLabel("Equipment:"), detailEquipment);
        details.addRow(1, GuiParts.fieldLabel("Status:"), detailStatus);
 
        GuiParts.styleButton(cancelBtn, "#EF6C00");
        cancelBtn.setTooltip(new Tooltip("You can only cancel a request that is still pending"));
 
        VBox card = new VBox(8, GuiParts.sectionTitle("Selected Request"), details, cancelBtn);
        card.setPadding(new Insets(12));
        card.setStyle("-fx-background-color: white; -fx-border-color: #CFD8DC; "
                + "-fx-background-radius: 6; -fx-border-radius: 6;");
 
        VBox panel = new VBox(10, GuiParts.sectionTitle("My Requests"), table, card);
        panel.setPadding(new Insets(16));
        return panel;
    }
 
    // ------------------------------------------------------------------
    // Events
    // ------------------------------------------------------------------
 
    private void wireEvents() {
        submitBtn.setOnAction(e -> submitRequest());
        cancelBtn.setOnAction(e -> cancelSelected());
        table.getSelectionModel().selectedItemProperty().addListener((obs, o, n) -> refresh());
 
        // redraw when the admin screen changes a request
        data.addChangeListener(this::refresh);
    }
 
    private void submitRequest() {
        Equipment item = equipmentBox.getValue();
 
        if (item == null) {
            GuiParts.showMessage(messageLabel, "Please choose the equipment you want to borrow.", true);
            return;
        }
        if (!item.isAvailable()) {
            GuiParts.showMessage(messageLabel, item.getName() + " is on loan right now. Please choose another item.", true);
            return;
        }
 
        BorrowingRequest request = borrower.makeRequest(item);
        data.getRequests().add(request);
        table.getSelectionModel().select(request);
        equipmentBox.getSelectionModel().clearSelection();
        data.changed();
        GuiParts.showMessage(messageLabel, "Request sent for the " + item.getName() + ". The admin will review it.", false);
    }
 
    private void cancelSelected() {
        BorrowingRequest request = table.getSelectionModel().getSelectedItem();
        if (request == null) {
            return;
        }
        boolean cancelled = request.getBorrower().cancelRequest(request);
        data.changed();
        if (cancelled) {
            GuiParts.showMessage(messageLabel, "Your request for the " + request.getEquipment().getName() + " was cancelled.", false);
        } else {
            GuiParts.showMessage(messageLabel, "Only a pending request can be cancelled.", true);
        }
    }
 
    // ------------------------------------------------------------------
    // Redrawing
    // ------------------------------------------------------------------
 
    private void refresh() {
        table.refresh();
        tablePlaceholder.setText("You have no requests yet.");
 
        BorrowingRequest request = table.getSelectionModel().getSelectedItem();
        if (request == null) {
            detailEquipment.setText("-");
            detailStatus.setText("Select one of your requests");
        } else {
            detailEquipment.setText(request.getEquipment().getName());
            detailStatus.setText(request.getStatus());
        }
        cancelBtn.setDisable(request == null || !GuiParts.PENDING.equals(request.getStatus()));
    }
 
    private void setIds() {
        equipmentBox.setId("equipmentBox");
        submitBtn.setId("submitBtn");
        table.setId("requestTable");
        cancelBtn.setId("cancelBtn");
    }
}

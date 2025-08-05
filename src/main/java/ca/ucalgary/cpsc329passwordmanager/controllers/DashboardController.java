package ca.ucalgary.cpsc329passwordmanager.controllers;

import ca.ucalgary.cpsc329passwordmanager.backend.dtos.PasswordEntry;
import ca.ucalgary.cpsc329passwordmanager.backend.managers.PasswordManager;
import ca.ucalgary.cpsc329passwordmanager.backend.managers.SessionManager;
import ca.ucalgary.cpsc329passwordmanager.backend.models.SavedService;
import javafx.collections.FXCollections;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.layout.HBox;
import javafx.stage.Stage;
import javafx.scene.control.cell.PropertyValueFactory;

import java.io.IOException;
import java.net.URL;

/**
 * Controller for the dashboard view where users manage saved services.
 */
public class DashboardController {

    @FXML private TableView<SavedService> passwordTable;
    @FXML private TableColumn<SavedService, String> serviceCol;
    @FXML private TableColumn<SavedService, String> usernameCol;
    @FXML private TableColumn<SavedService, String> passwordCol;
    @FXML private TableColumn<SavedService, Void> editCol;
    @FXML private TableColumn<SavedService, Void> deleteCol;
    @FXML private ToggleButton themeToggle;
    @FXML private Button logoutButton;

    private final ObservableList<SavedService> serviceList = FXCollections.observableArrayList();

    /**
     * Opens the Add Service popup and passes the service list to it.
     */
    @FXML
    private void onAddClick() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/ucalgary/cpsc329passwordmanager/add-service.fxml"));
            Scene scene = new Scene(loader.load());

            scene.getStylesheets().add(getClass().getResource("/ca/ucalgary/cpsc329passwordmanager/global.css").toExternalForm());

            AddServiceController controller = loader.getController();
            controller.setServiceList(serviceList);

            Stage popup = new Stage();
            popup.setTitle("Add New Service");
            popup.setScene(scene);

            popup.show();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Logs the user out and returns to the login screen.
     */
    @FXML
    private void onLogoutClick() {
        SessionManager.logOutCurrentUser();
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/ucalgary/cpsc329passwordmanager/login.fxml"));
            Scene loginScene = new Scene(loader.load(), 900, 600);

            loginScene.getStylesheets().add(getClass().getResource("/ca/ucalgary/cpsc329passwordmanager/global.css").toExternalForm());


            Stage stage = (Stage) logoutButton.getScene().getWindow();
            stage.setScene(loginScene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Initializes the service list with the user's passwords
     */
    private void initializePasswordList() {
       for (PasswordEntry passwordEntry : PasswordManager.getPassword(SessionManager.getCurrentUser().getUser_id())) {
            serviceList.add(new SavedService(passwordEntry));
       }
    }

    /**
     * Initializes the dashboard by populating the table and setting up custom cell behavior.
     */
    @FXML
    public void initialize() {
        // Bind columns to properties in the SavedService model
        serviceCol.setCellValueFactory(new PropertyValueFactory<>("service"));
        usernameCol.setCellValueFactory(new PropertyValueFactory<>("username"));

        // Custom cell for password column with toggle visibility button
        passwordCol.setCellFactory(column -> new TableCell<>() {
            private final Label passwordLabel = new Label();
            private final Button eyeButton = new Button("👁"); // Icon-style toggle
            private final HBox box = new HBox(8, passwordLabel, eyeButton);

            {
                eyeButton.setStyle("-fx-background-color: transparent; -fx-border-color: #ccc; -fx-border-radius: 4; -fx-padding: 2 8;");
                eyeButton.setPrefWidth(30);
                eyeButton.setOnAction(event -> {
                    SavedService service = getTableView().getItems().get(getIndex());
                    service.togglePasswordVisibility();
                    passwordLabel.setText(service.getMaskedPassword());
                });
            }

            @Override
            protected void updateItem(String item, boolean empty) {
                super.updateItem(item, empty);
                if (empty || getIndex() >= getTableView().getItems().size()) {
                    setGraphic(null);
                } else {
                    SavedService service = getTableView().getItems().get(getIndex());
                    passwordLabel.setText(service.getMaskedPassword());
                    setGraphic(box);
                }
            }
        });

        // Edit button per row
        editCol.setCellFactory(col -> new TableCell<>() {
            private final Button editBtn = new Button("Edit");

            {
                editBtn.setOnAction(e -> {
                    SavedService service = getTableView().getItems().get(getIndex());
                    try {
                        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/ucalgary/cpsc329passwordmanager/edit-service.fxml"));

                        Scene scene =  new Scene(loader.load(), 900, 600);

                        EditServiceController controller = loader.getController();
                        controller.setService(service);

                        scene.getStylesheets().add(getClass().getResource("/ca/ucalgary/cpsc329passwordmanager/global.css").toExternalForm());

                        Stage stage = new Stage();
                        stage.setScene(scene);
                        stage.setTitle("Edit Service");
                        stage.show();
                    } catch (Exception ex) {
                        ex.printStackTrace();
                    }
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : editBtn);
            }
        });

        // Delete button per row with confirmation
        deleteCol.setCellFactory(col -> new TableCell<>() {
            private final Button deleteBtn = new Button("Delete");

            {
                deleteBtn.setOnAction(e -> {
                    SavedService service = getTableView().getItems().get(getIndex());
                    Alert confirm = new Alert(Alert.AlertType.CONFIRMATION, "Delete this service?", ButtonType.YES, ButtonType.NO);
                    confirm.setTitle("Confirm Deletion");
                    confirm.showAndWait().ifPresent(response -> {
                        if (response == ButtonType.YES) {
                            deleteFromServiceList(service);
                        }
                    });
                });
            }

            @Override
            protected void updateItem(Void item, boolean empty) {
                super.updateItem(item, empty);
                setGraphic(empty ? null : deleteBtn);
            }
        });

        // Connect the observable list to the table view
        passwordTable.setItems(serviceList);
        passwordTable.setPlaceholder(new Label("No saved services yet."));

        initializePasswordList();
    }

    /**
     * Toggles between light and dark theme when the toggle button is pressed.
     */
//ye

    /**
     * Deletes a password from the service list
     * @param savedService the saved service representing the password
     */
    private void deleteFromServiceList(SavedService savedService) {
        if (PasswordManager.deletePassword(savedService.getPasswordID()))
            serviceList.remove(savedService);
    }
}

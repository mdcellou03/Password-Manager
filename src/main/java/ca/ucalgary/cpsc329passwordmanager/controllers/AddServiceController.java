package ca.ucalgary.cpsc329passwordmanager.controllers;

import ca.ucalgary.cpsc329passwordmanager.backend.dtos.PasswordEntry;
import ca.ucalgary.cpsc329passwordmanager.backend.dtos.PasswordQuery;
import ca.ucalgary.cpsc329passwordmanager.backend.managers.PasswordManager;
import ca.ucalgary.cpsc329passwordmanager.backend.managers.SessionManager;
import ca.ucalgary.cpsc329passwordmanager.backend.models.SavedService;
import javafx.collections.ObservableList;
import javafx.fxml.FXML;
import javafx.scene.control.*;
import javafx.stage.Stage;

import java.util.Objects;

/**
 * Controller for the Add Service popup.
 * Handles form input, validation, and adding new services to the table.
 */
public class AddServiceController {

    @FXML private TextField serviceField;
    @FXML private TextField usernameField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private Label errorLabel;
    @FXML private TextField passwordVisibleField;
    @FXML private TextField confirmPasswordVisibleField;

    private ObservableList<SavedService> serviceList;

    /**
     * Passes in the list to update the main dashboard table.
     * @param serviceList The shared list of saved services.
     */
    public void setServiceList(ObservableList<SavedService> serviceList) {
        this.serviceList = serviceList;
    }

    /**
     * Called when the Save button is clicked.
     * Validates inputs and adds a new service to the list if valid.
     */
    @FXML
    private void onSaveClick() {
        String service = serviceField.getText();
        String username = usernameField.getText();
        String password = passwordField.isVisible() ? passwordField.getText() : passwordVisibleField.getText();
        String confirmPassword = confirmPasswordField.isVisible() ? confirmPasswordField.getText() : confirmPasswordVisibleField.getText();

        // Validate input
        if (service.isEmpty() || username.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            errorLabel.setText("Please fill out all fields.");
            return;
        }

        if (!password.equals(confirmPassword)) {
            errorLabel.setText("Passwords do not match.");
            return;
        }

        // Add to list and close popup
        System.out.println("Service saved: " + service + " | " + username + " | " + password);
        PasswordEntry result = PasswordManager.storePassword(
                SessionManager.getCurrentUser().getUser_id(),
                new PasswordQuery(service, username, password)
        );
        if (result != null) {
            serviceList.add(new SavedService(result));
        }
        ((Stage) serviceField.getScene().getWindow()).close();
    }

    /**
     * Closes the popup without saving.
     */
    @FXML
    private void onCancelClick() {
        ((Stage) serviceField.getScene().getWindow()).close();
    }

    /**
     * Toggles visibility of the password input field.
     */
    @FXML
    private void togglePasswordVisibility() {
        if (passwordField.isVisible()) {
            passwordVisibleField.setText(passwordField.getText());
            passwordVisibleField.setVisible(true);
            passwordVisibleField.setManaged(true);
            passwordField.setVisible(false);
            passwordField.setManaged(false);
        } else {
            passwordField.setText(passwordVisibleField.getText());
            passwordField.setVisible(true);
            passwordField.setManaged(true);
            passwordVisibleField.setVisible(false);
            passwordVisibleField.setManaged(false);
        }
    }

    /**
     * Toggles visibility of the confirm password field.
     */
    @FXML
    private void toggleConfirmPasswordVisibility() {
        if (confirmPasswordField.isVisible()) {
            confirmPasswordVisibleField.setText(confirmPasswordField.getText());
            confirmPasswordVisibleField.setVisible(true);
            confirmPasswordVisibleField.setManaged(true);
            confirmPasswordField.setVisible(false);
            confirmPasswordField.setManaged(false);
        } else {
            confirmPasswordField.setText(confirmPasswordVisibleField.getText());
            confirmPasswordField.setVisible(true);
            confirmPasswordField.setManaged(true);
            confirmPasswordVisibleField.setVisible(false);
            confirmPasswordVisibleField.setManaged(false);
        }
    }
}

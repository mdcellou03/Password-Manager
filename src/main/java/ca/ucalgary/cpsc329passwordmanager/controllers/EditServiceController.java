package ca.ucalgary.cpsc329passwordmanager.controllers;

import ca.ucalgary.cpsc329passwordmanager.backend.dtos.PasswordEntry;
import ca.ucalgary.cpsc329passwordmanager.backend.managers.PasswordManager;
import ca.ucalgary.cpsc329passwordmanager.backend.models.SavedService;
import javafx.fxml.FXML;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import javafx.scene.control.Label;

public class EditServiceController {

    @FXML private TextField serviceField;     // Input field for service name
    @FXML private TextField usernameField;    // Input field for username
    @FXML private TextField passwordField;    // Input field for password

    @FXML private Label errorLabel;           // Displays validation error messages

    private SavedService currentService;      // The service currently being edited

    /**
     * Initializes the edit form fields with the values of the service to be edited.
     *
     * @param service the SavedService object being edited
     */
    public void setService(SavedService service) {
        this.currentService = service;
        serviceField.setText(service.getService());
        usernameField.setText(service.getUsername());
        passwordField.setText(service.getPassword());
    }

    /**
     * Triggered when the user clicks the "Save" button.
     * Validates the input and updates the service if valid.
     */
    @FXML
    private void onSaveClick() {
        if (!isInputValid()) return;  // Don't save if any field is empty
        PasswordEntry updatedPasswordEntry = new PasswordEntry(
                currentService.getPasswordID(),
                serviceField.getText(),
                usernameField.getText(),
                passwordField.getText()
        );
        if (PasswordManager.updatePassword(updatedPasswordEntry)) {
            // Update the service with new input values
            currentService.setService(updatedPasswordEntry.website());
            currentService.setUsername(updatedPasswordEntry.username());
            currentService.setPassword(updatedPasswordEntry.password());
        }
        // Close the popup window
        ((Stage) serviceField.getScene().getWindow()).close();
    }

    /**
     * Triggered when the user clicks the "Cancel" button.
     * Simply closes the edit window without saving.
     */
    @FXML
    private void onCancelClick() {
        ((Stage) serviceField.getScene().getWindow()).close();
    }

    /**
     * Checks whether all input fields have been filled out.
     * Displays an error message if any are empty.
     *
     * @return true if all fields are valid; false otherwise
     */
    private boolean isInputValid() {
        if (serviceField.getText().isEmpty() ||
                usernameField.getText().isEmpty() ||
                passwordField.getText().isEmpty()) {

            errorLabel.setText("All fields must be filled out.");
            return false;
        }

        errorLabel.setText("");  // Clear previous error
        return true;
    }
}

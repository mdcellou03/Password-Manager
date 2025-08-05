package ca.ucalgary.cpsc329passwordmanager.controllers;

import ca.ucalgary.cpsc329passwordmanager.backend.enums.PasswordStrength;
import ca.ucalgary.cpsc329passwordmanager.backend.managers.DataBase;
import ca.ucalgary.cpsc329passwordmanager.backend.managers.DataBaseManager;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.*;
import javafx.scene.paint.Color;
import javafx.stage.Stage;

import java.io.IOException;
import java.net.URL;

/**
 * Controller for the Create Account screen.
 * Handles user input validation, password strength checking,
 * and account creation logic.
 */
public class CreateAccountController {

    @FXML private TextField usernameField;
    @FXML private TextField emailField;
    @FXML private PasswordField passwordField;
    @FXML private PasswordField confirmPasswordField;
    @FXML private Label strengthLabel;
    @FXML private Label errorLabel;

    private PasswordStrength currentStrength = PasswordStrength.WEAK;

    /**
     * Called automatically after FXML is loaded.
     * Sets up listener for live password strength updates.
     */
    @FXML
    public void initialize() {
        passwordField.textProperty().addListener((obs, oldVal, newVal) -> {
            updatePasswordStrength(newVal);
        });
    }

    /**
     * Updates the password strength label based on the current input.
     * @param password The password entered by the user.
     */
    private void updatePasswordStrength(String password) {
        if (password == null || password.isEmpty()) {
            strengthLabel.setText("");
            currentStrength = PasswordStrength.WEAK;
            return;
        }

        currentStrength = PasswordStrength.checkStrength(password);

        switch (currentStrength) {
            case WEAK:
                strengthLabel.setText("Strength: Weak (add symbols, digits, uppercase)");
                strengthLabel.setTextFill(Color.RED);
                break;
            case MEDIUM:
                strengthLabel.setText("Strength: Medium (stronger with symbols/length)");
                strengthLabel.setTextFill(Color.ORANGE);
                break;
            case STRONG:
                strengthLabel.setText("Strength: Strong");
                strengthLabel.setTextFill(Color.GREEN);
                break;
        }
    }

    /**
     * Called when the "Create Account" button is clicked.
     * Validates input fields and creates a new user if valid.
     */
    @FXML
    protected void onCreateAccountClick() {
        String username = usernameField.getText();
        String email = emailField.getText();
        String password = passwordField.getText();
        String confirmPassword = confirmPasswordField.getText();

        // Check for empty fields
        if (username.isEmpty() || email.isEmpty() || password.isEmpty() || confirmPassword.isEmpty()) {
            errorLabel.setText("All fields must be filled out.");
            return;
        }

        // Check password match
        if (!password.equals(confirmPassword)) {
            errorLabel.setText("Passwords do not match!");
            return;
        }

        // Check password strength
        if (currentStrength == PasswordStrength.WEAK) {
            errorLabel.setText("Password too weak. Use at least 8+ characters, symbols, digits.");
            return;
        }
        //check already existing user
        if (DataBaseManager.userExists(username,email)){
            errorLabel.setText("Username or email already exists!");
            return;
        }

        // Save account
        errorLabel.setText("");  // Clear any previous errors
        System.out.println("Creating account for: " + username + " / " + email);
                // Optionally redirect to login screen

        DataBaseManager.storeUser(username, email, password);
        onBackClick();  // Redirect to login
    }

    /**
     * Returns the user to the login screen.
     */
    @FXML
    protected void onBackClick() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/ucalgary/cpsc329passwordmanager/login.fxml"));
            Scene loginScene = new Scene(loader.load(), 900, 600);

            loginScene.getStylesheets().add(getClass().getResource("/ca/ucalgary/cpsc329passwordmanager/global.css").toExternalForm());

            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.setScene(loginScene);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

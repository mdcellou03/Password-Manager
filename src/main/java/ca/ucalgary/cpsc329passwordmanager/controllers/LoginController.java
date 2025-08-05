package ca.ucalgary.cpsc329passwordmanager.controllers;

import ca.ucalgary.cpsc329passwordmanager.backend.managers.DataBaseManager;
import ca.ucalgary.cpsc329passwordmanager.backend.managers.SessionManager;
import ca.ucalgary.cpsc329passwordmanager.backend.models.User;
import javafx.fxml.FXML;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.scene.text.Font;
import javafx.stage.Stage;
import javafx.scene.control.Label;
import javafx.scene.control.Button;
import org.w3c.dom.Text;

import java.io.IOException;

public class LoginController {

    @FXML private TextField usernameField;           // Input for username
    @FXML private PasswordField passwordField;       // Hidden password input
    @FXML private TextField passwordVisibleField;    // Visible password input (toggle)
    @FXML private Label errorLabel;                  // Shows login errors
    @FXML private Button toggleButton;               // Button to toggle password visibility




    /**
     * Handles login logic. Currently bypasses authentication and loads dashboard directly.
     * This method will later be switched to use actual user authentication logic.
     */
    @FXML
    protected void onLoginClick() {
        String username = usernameField.getText();
        String password = passwordField.isVisible() ? passwordField.getText() : passwordVisibleField.getText();

        if (username.isEmpty() || password.isEmpty()) {
            errorLabel.setText("Please enter both username and password.");
            return;
        }

        User loginResult = DataBaseManager.getUser(username, password);

        if (loginResult == null) {
            errorLabel.setText("Invalid username or password.");
            return;
        }

        errorLabel.setText(""); // clear previous error
        SessionManager.setCurrentUser(loginResult);

        System.out.println("Logging in...");
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/ucalgary/cpsc329passwordmanager/dashboard.fxml"));
            Scene dashboardScene = new Scene(loader.load(), 900, 600);

            dashboardScene.getStylesheets().add(getClass().getResource("/ca/ucalgary/cpsc329passwordmanager/global.css").toExternalForm());


            Stage stage = (Stage) usernameField.getScene().getWindow();
            stage.setScene(dashboardScene);
        } catch (IOException e) {
            e.printStackTrace();
        }

    }

    /**
     * Switches the screen to the Create Account page.
     */
    @FXML
    protected void onCreateAccountClick() {
        try {
            FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/ucalgary/cpsc329passwordmanager/create-account.fxml"));

            Scene scene = new Scene(loader.load());
            Stage stage = (Stage) usernameField.getScene().getWindow();
            scene.getStylesheets().add(getClass().getResource("/ca/ucalgary/cpsc329passwordmanager/global.css").toExternalForm());
            stage.setScene(scene);
            stage.setWidth(900);
            stage.setHeight(600);
            stage.centerOnScreen();
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    /**
     * Toggles between hidden and visible password fields.
     * Keeps the content synced between them.
     */
    @FXML
    private void togglePasswordVisibility() {
        if (passwordField.isVisible()) {
            // Show visible field and hide password field
            passwordVisibleField.setText(passwordField.getText());
            passwordVisibleField.setVisible(true);
            passwordVisibleField.setManaged(true);
            passwordField.setVisible(false);
            passwordField.setManaged(false);
        } else {
            // Show password field and hide visible field
            passwordField.setText(passwordVisibleField.getText());
            passwordField.setVisible(true);
            passwordField.setManaged(true);
            passwordVisibleField.setVisible(false);
            passwordVisibleField.setManaged(false);
        }
    }

}

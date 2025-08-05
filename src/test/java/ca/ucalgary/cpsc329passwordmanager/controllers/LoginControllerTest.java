package ca.ucalgary.cpsc329passwordmanager.controllers;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.control.Label;
import javafx.scene.control.PasswordField;
import javafx.scene.control.TextField;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

import static org.junit.jupiter.api.Assertions.*;

public class LoginControllerTest extends ApplicationTest {

    LoginController controller;

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/ucalgary/cpsc329passwordmanager/login.fxml"));
        Parent root = loader.load();
        controller = loader.getController();
        stage.setScene(new javafx.scene.Scene(root));
        stage.show();
    }

    @BeforeEach
    void setup() {
        interact(() -> {
            controller.getUsernameField().setText("");
            controller.getPasswordField().setText("");
            controller.getErrorLabel().setText("");
        });
    }

    @Test
    void testFieldsAreLoaded() {
        assertNotNull(controller.getUsernameField());
        assertNotNull(controller.getPasswordField());
        assertNotNull(controller.getErrorLabel());
    }

    @Test
    void testEmptyLoginShowsError() {
        interact(() -> {
            controller.getUsernameField().setText("");
            controller.getPasswordField().setText("");
            controller.onLoginClick();
        });
        assertEquals("Please enter both username and password.", controller.getErrorLabel().getText());
    }

    @Test
    void testInvalidLoginShowsError() {
        interact(() -> {
            controller.getUsernameField().setText("wronguser");
            controller.getPasswordField().setText("wrongpass");
            controller.onLoginClick();
        });
        assertEquals("Invalid username or password.", controller.getErrorLabel().getText());
    }

    @Test
    void testCreateAccountButtonLoadsNewScene() {
        interact(() -> {
            try {
                controller.onCreateAccountClick();
            } catch (Exception e) {
                fail("Exception thrown: " + e.getMessage());
            }
        });
    }
}


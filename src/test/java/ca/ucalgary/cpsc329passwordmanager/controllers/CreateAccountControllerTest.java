
package ca.ucalgary.cpsc329passwordmanager.controllers;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.api.FxRobot;
import org.testfx.framework.junit5.ApplicationTest;

import static org.junit.jupiter.api.Assertions.*;

public class CreateAccountControllerTest extends ApplicationTest {

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/ucalgary/cpsc329passwordmanager/create_account.fxml"));
        Parent root = loader.load();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @BeforeEach
    void setup() {
        FxRobot robot = new FxRobot();
        robot.clickOn("#usernameField").eraseText(50);
        robot.clickOn("#emailField").eraseText(50);
        robot.clickOn("#passwordField").eraseText(50);
        robot.clickOn("#confirmPasswordField").eraseText(50);
    }

    @Test
    void testPasswordTooWeakShowsError() {
        FxRobot robot = new FxRobot();
        robot.clickOn("#usernameField").write("testuser");
        robot.clickOn("#emailField").write("test@example.com");
        robot.clickOn("#passwordField").write("1234");
        robot.clickOn("#confirmPasswordField").write("1234");
        robot.clickOn("#createAccountButton");

        String errorText = robot.lookup("#errorLabel").queryLabeled().getText();
        assertTrue(errorText.contains("Password too weak"));
    }

    @Test
    void testPasswordMismatchShowsError() {
        FxRobot robot = new FxRobot();
        robot.clickOn("#usernameField").write("testuser");
        robot.clickOn("#emailField").write("test@example.com");
        robot.clickOn("#passwordField").write("StrongPass123!");
        robot.clickOn("#confirmPasswordField").write("WrongPass");
        robot.clickOn("#createAccountButton");

        String errorText = robot.lookup("#errorLabel").queryLabeled().getText();
        assertEquals("Passwords do not match!", errorText);
    }

    @Test
    void testSuccessfulAccountCreationClearsError() {
        FxRobot robot = new FxRobot();
        robot.clickOn("#usernameField").write("messi");
        robot.clickOn("#emailField").write("leo@goat.com");
        robot.clickOn("#passwordField").write("GOAT@2022");
        robot.clickOn("#confirmPasswordField").write("GOAT@2022");
        robot.clickOn("#createAccountButton");

        String errorText = robot.lookup("#errorLabel").queryLabeled().getText();
        assertEquals("", errorText);
    }

    @Test
    void testPasswordStrengthUpdates() {
        FxRobot robot = new FxRobot();
        robot.clickOn("#passwordField").write("abc");
        String weak = robot.lookup("#strengthLabel").queryLabeled().getText();
        assertTrue(weak.contains("Weak"));

        robot.clickOn("#passwordField").eraseText(3).write("abc123XYZ");
        String med = robot.lookup("#strengthLabel").queryLabeled().getText();
        assertTrue(med.contains("Medium") || med.contains("Strong"));
    }
}

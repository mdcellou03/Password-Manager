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

public class DashboardControllerTest extends ApplicationTest {

    private DashboardController controller;

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/ucalgary/cpsc329passwordmanager/dashboard.fxml"));
        Parent root = loader.load();
        controller = loader.getController();
        Scene scene = new Scene(root);
        stage.setScene(scene);
        stage.show();
    }

    @BeforeEach
    void clearConsole() {
        // Optional: redirect System.out if you want to capture prints
    }

    @Test
    void testUIElementsExist() {
        assertNotNull(lookup("#passwordTable").query());
        assertNotNull(lookup("#serviceCol").query());
        assertNotNull(lookup("#usernameCol").query());
        assertNotNull(lookup("#passwordCol").query());
        assertNotNull(lookup("#editCol").query());
        assertNotNull(lookup("#deleteCol").query());
        assertNotNull(lookup("#logoutButton").queryButton());
    }


    @Test
    void testAddClickPrintsToConsole() {
        FxRobot robot = new FxRobot();
        // This test assumes you assign fx:id="addButton" to the Add button in your FXML
        robot.clickOn("#addButton");
        // You can redirect System.out to a stream and assert the print, or verify the method got called via mocking
    }
}

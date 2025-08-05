package ca.ucalgary.cpsc329passwordmanager.controllers;

import javafx.fxml.FXMLLoader;
import javafx.scene.Parent;
import javafx.scene.Scene;
import javafx.scene.control.Label;
import javafx.stage.Stage;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.testfx.framework.junit5.ApplicationTest;

import static org.junit.jupiter.api.Assertions.*;

public class HelloControllerTest extends ApplicationTest {

    private HelloController controller;

    @Override
    public void start(Stage stage) throws Exception {
        FXMLLoader loader = new FXMLLoader(getClass().getResource("/ca/ucalgary/cpsc329passwordmanager/hello-view.fxml"));
        Parent root = loader.load();
        controller = loader.getController();
        stage.setScene(new Scene(root));
        stage.show();
    }

    @BeforeEach
    public void setup() {
        interact(() -> {
            controller.welcomeText.setText("");  // Reset the label before each test
        });
    }

    @Test
    public void testWelcomeTextInitiallyEmpty() {
        assertEquals("", controller.welcomeText.getText(), "Label should initially be empty.");
    }

    @Test
    public void testWelcomeTextUpdatesOnButtonClick() {
        interact(() -> {
            controller.onHelloButtonClick();
        });

        assertEquals("Welcome to JavaFX Application!", controller.welcomeText.getText());
    }
}

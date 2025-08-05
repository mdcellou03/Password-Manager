/**
 * TEAM
 * Adekorede Odebode - 30221616
 * Rahma Abdela
 * Alan Bach
 * Cellou Diallo
 * **/


package ca.ucalgary.cpsc329passwordmanager;

import ca.ucalgary.cpsc329passwordmanager.backend.managers.DataBase;
import javafx.application.Application;
import javafx.fxml.FXMLLoader;
import javafx.scene.Scene;
import javafx.scene.text.Font;
import javafx.stage.Stage;


import java.io.IOException;
import java.net.URL;

public class PasswordManagerApplication extends Application {

    static{
        Font.loadFont(PasswordManagerApplication.class.getResource("/fonts/WinkySans-Bold.ttf").toExternalForm(), 12);
    }
    @Override
    public void start(Stage stage) throws IOException {
        DataBase.initialize();
        FXMLLoader fxmlLoader = new FXMLLoader(PasswordManagerApplication.class.getResource("login.fxml"));
        Scene scene = new Scene(fxmlLoader.load(), 900, 600);

        scene.getStylesheets().add(getClass().getResource("/ca/ucalgary/cpsc329passwordmanager/global.css").toExternalForm());
        stage.setTitle("Password Manager");
        stage.setScene(scene);
        stage.show();
    }

    public static void main(String[] args) {
        launch();
    }
}
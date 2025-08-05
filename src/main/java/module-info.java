module ca.ucalgary.cpsc329passwordmanager {
    requires javafx.controls;
    requires javafx.fxml;

    requires net.synedra.validatorfx;
    requires org.kordamp.bootstrapfx.core;
    requires java.sql;
    requires dotenv.java;

    opens ca.ucalgary.cpsc329passwordmanager to javafx.fxml;
    exports ca.ucalgary.cpsc329passwordmanager;
    exports ca.ucalgary.cpsc329passwordmanager.controllers;
    opens ca.ucalgary.cpsc329passwordmanager.controllers to javafx.fxml;
    opens ca.ucalgary.cpsc329passwordmanager.backend.models to javafx.base;

}
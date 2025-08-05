package ca.ucalgary.cpsc329passwordmanager.backend.models;

import ca.ucalgary.cpsc329passwordmanager.backend.dtos.PasswordEntry;
import javafx.beans.property.SimpleStringProperty;
import javafx.beans.property.StringProperty;

public class SavedService {

    private final int passwordID;
    private final StringProperty service;
    private final StringProperty username;
    private final StringProperty password;
    private boolean passwordVisible = false;

    public SavedService(PasswordEntry passwordEntry) {
        this.passwordID = passwordEntry.passwordID();
        this.service = new SimpleStringProperty(passwordEntry.website());
        this.username = new SimpleStringProperty(passwordEntry.username());
        this.password = new SimpleStringProperty(passwordEntry.password());
    }

    public String getService() {
        return service.get();
    }

    public String getUsername() {
        return username.get();
    }

    public String getPassword() {
        return password.get();
    }

    public StringProperty serviceProperty() {
        return service;
    }

    public StringProperty usernameProperty() {
        return username;
    }

    public StringProperty passwordProperty() {
        return password;
    }

    private boolean isPasswordVisible = false;

    public boolean isPasswordVisible() {
        return passwordVisible;
    }

    public void togglePasswordVisibility() {
        this.passwordVisible = !this.passwordVisible;
    }

    public String getMaskedPassword() {
        if (passwordVisible) {
            return getPassword();
        } else {
            return "*".repeat(getPassword().length());
        }
    }

    public void setService(String newService) {
        this.service.set(newService);
    }

    public void setUsername(String newUsername) {
        this.username.set(newUsername);
    }

    public void setPassword(String newPassword) {
        this.password.set(newPassword);
    }

    public int getPasswordID() {
        return passwordID;
    }
}

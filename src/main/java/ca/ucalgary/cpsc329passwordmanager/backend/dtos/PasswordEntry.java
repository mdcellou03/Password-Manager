package ca.ucalgary.cpsc329passwordmanager.backend.dtos;

public record PasswordEntry(int passwordID, String website, String username, String password) {
}

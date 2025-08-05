package ca.ucalgary.cpsc329passwordmanager.backend.managers;

import org.junit.jupiter.api.*;
import java.sql.*;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class PasswordManagerTest {

    private PasswordManager passwordManager;
    private static Connection connection;

    @BeforeAll
    static void setupDatabase() throws SQLException {
        // Create in-memory SQLite DB for testing
        connection = DriverManager.getConnection("jdbc:sqlite::memory:");
        Statement statement = connection.createStatement();
        statement.executeUpdate("""
            CREATE TABLE passwords (
                password_id INTEGER,
                website TEXT,
                username TEXT,
                password TEXT
            );
        """);
    }

    @BeforeEach
    void init() throws SQLException {
        passwordManager = new PasswordManager();

        // Clean table before each test
        Statement statement = connection.createStatement();
        statement.execute("DELETE FROM passwords");
    }
}
//
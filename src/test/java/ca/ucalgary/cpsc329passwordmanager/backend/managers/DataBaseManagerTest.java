package ca.ucalgary.cpsc329passwordmanager.backend.managers;

import ca.ucalgary.cpsc329passwordmanager.backend.models.User;
import org.junit.jupiter.api.*;
import java.sql.*;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DataBaseManagerTest {

    private static final String DB_URL = "jdbc:sqlite:passwords.db";

    @BeforeEach
    void wipeTables() throws SQLException {
        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            Statement stmt = conn.createStatement();
            stmt.executeUpdate("DELETE FROM passwords;");
            stmt.executeUpdate("DELETE FROM user_table;");
        }
    }

    @Test
    @Order(1)
    void testStoreUserSuccessfully() {
        User user = DataBaseManager.storeUser("testuser", "test@example.com", "password123");
        assertNotNull(user);
        assertEquals("testuser", user.getUsername());
    }

    @Test
    @Order(2)
    void testGetStoredUserSuccessfully() {
        DataBaseManager.storeUser("alice", "alice@example.com", "supersecret");
        User retrieved = DataBaseManager.getUser("alice", "supersecret");
        assertNotNull(retrieved);
        assertEquals("alice", retrieved.getUsername());
    }

    @Test
    @Order(3)
    void testStoreUserReturnsNullOnDuplicateUsername() {
        DataBaseManager.storeUser("duplicate", "one@example.com", "pass1");
        User result = DataBaseManager.storeUser("duplicate", "two@example.com", "pass2");
        assertNull(result); // Should fail due to unique username
    }

    @Test
    @Order(4)
    void testStoreUserReturnsNullOnDuplicateEmail() {
        DataBaseManager.storeUser("user1", "shared@example.com", "first");
        User result = DataBaseManager.storeUser("user2", "shared@example.com", "second");
        assertNull(result); // Should fail due to unique email
    }

    @Test
    @Order(5)
    void testGetUserWithWrongPasswordReturnsNull() {
        DataBaseManager.storeUser("bob", "bob@example.com", "correctpass");
        User result = DataBaseManager.getUser("bob", "wrongpass");
        assertNull(result);
    }

    @Test
    @Order(6)
    void testGetUserWithNonExistentUsernameReturnsNull() {
        User result = DataBaseManager.getUser("ghostuser", "irrelevant");
        assertNull(result);
    }

    @Test
    @Order(7)
    void testEncryptedPasswordIsStored() throws SQLException {
        String rawPassword = "encryptiontest";
        DataBaseManager.storeUser("secureuser", "secure@example.com", rawPassword);

        try (Connection conn = DriverManager.getConnection(DB_URL)) {
            Statement stmt = conn.createStatement();
            ResultSet rs = stmt.executeQuery("SELECT account_password FROM user_table WHERE username = 'secureuser'");
            assertTrue(rs.next());
            String storedEncryptedPassword = rs.getString(1);
            assertNotEquals(rawPassword, storedEncryptedPassword);
        }
    }

    @Test
    @Order(8)
    void testMultipleUsersCanBeStored() {
        User u1 = DataBaseManager.storeUser("u1", "u1@example.com", "p1");
        User u2 = DataBaseManager.storeUser("u2", "u2@example.com", "p2");
        assertNotNull(u1);
        assertNotNull(u2);
        assertNotEquals(u1.getUser_id(), u2.getUser_id());
    }

    @Test
    @Order(9)
    void testGetUserAfterRestart() {
        DataBaseManager.storeUser("restart", "restart@example.com", "stayalive");

        // Simulate "restart" by calling getUser again fresh
        User retrieved = DataBaseManager.getUser("restart", "stayalive");
        assertNotNull(retrieved);
    }

    @Test
    @Order(10)
    void testStoreUserWithSpecialCharacters() {
        User user = DataBaseManager.storeUser("str@nge!name", "email+weird@example.com", "p@$$w0rd!");
        assertNotNull(user);

        User retrieved = DataBaseManager.getUser("str@nge!name", "p@$$w0rd!");
        assertNotNull(retrieved);
        assertEquals("str@nge!name", retrieved.getUsername());
    }
}

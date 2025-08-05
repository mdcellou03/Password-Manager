package ca.ucalgary.cpsc329passwordmanager.backend.managers;

import org.junit.jupiter.api.*;
import java.sql.*;

import static org.junit.jupiter.api.Assertions.*;

@TestMethodOrder(MethodOrderer.OrderAnnotation.class)
public class DataBaseTest {

    private static Connection conn;

    @BeforeAll
    static void setupConnection() throws SQLException {
        conn = DataBase.connect();
        assertNotNull(conn, "Connection to database should not be null.");
    }

    @BeforeEach
    void cleanUpTables() throws SQLException {
        Statement stmt = conn.createStatement();
        stmt.executeUpdate("DELETE FROM passwords;");
        stmt.executeUpdate("DELETE FROM user_table;");
    }

    @AfterAll
    static void tearDown() throws Exception {
        conn.close();
    }

    @Test
    @Order(1)
    void testUserTableExists() throws SQLException {
        ResultSet rs = conn.getMetaData().getTables(null, null, "user_table", null);
        assertTrue(rs.next(), "user_table should exist in the schema.");
    }

    @Test
    @Order(2)
    void testPasswordsTableExists() throws SQLException {
        ResultSet rs = conn.getMetaData().getTables(null, null, "passwords", null);
        assertTrue(rs.next(), "passwords table should exist in the schema.");
    }

    @Test
    @Order(3)
    void testUserTableHasExpectedColumns() throws SQLException {
        ResultSet rs = conn.getMetaData().getColumns(null, null, "user_table", null);
        int count = 0;
        while (rs.next()) count++;
        assertEquals(4, count, "user_table should have 4 columns.");
    }

    @Test
    @Order(4)
    void testInsertUserIntoUserTable() throws SQLException {
        PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO user_table(username, email, account_password) VALUES (?, ?, ?);");
        ps.setString(1, "user_" + System.currentTimeMillis());
        ps.setString(2, "email" + System.nanoTime() + "@example.com");
        ps.setString(3, "secret");
        int rows = ps.executeUpdate();
        assertEquals(1, rows, "Should insert 1 row into user_table.");
    }

    @Test
    @Order(5)
    void testInsertDuplicateUsernameFails() throws SQLException {
        String email1 = "email1@example.com";
        String email2 = "email2@example.com";
        String username = "duplicateUser";

        PreparedStatement ps1 = conn.prepareStatement(
                "INSERT INTO user_table(username, email, account_password) VALUES (?, ?, ?);");
        ps1.setString(1, username);
        ps1.setString(2, email1);
        ps1.setString(3, "pass1");
        ps1.executeUpdate();

        assertThrows(SQLException.class, () -> {
            PreparedStatement ps2 = conn.prepareStatement(
                    "INSERT INTO user_table(username, email, account_password) VALUES (?, ?, ?);");
            ps2.setString(1, username); // duplicate username
            ps2.setString(2, email2);
            ps2.setString(3, "pass2");
            ps2.executeUpdate();
        });
    }

    @Test
    @Order(6)
    void testInsertDuplicateEmailFails() throws SQLException {
        String email = "same@example.com";

        PreparedStatement ps1 = conn.prepareStatement(
                "INSERT INTO user_table(username, email, account_password) VALUES (?, ?, ?);");
        ps1.setString(1, "firstUser");
        ps1.setString(2, email);
        ps1.setString(3, "pass1");
        ps1.executeUpdate();

        assertThrows(SQLException.class, () -> {
            PreparedStatement ps2 = conn.prepareStatement(
                    "INSERT INTO user_table(username, email, account_password) VALUES (?, ?, ?);");
            ps2.setString(1, "secondUser");
            ps2.setString(2, email); // duplicate email
            ps2.setString(3, "pass2");
            ps2.executeUpdate();
        });
    }

    @Test
    @Order(7)
    void testInsertPasswordWithForeignKey() throws SQLException {
        // Insert user
        PreparedStatement userInsert = conn.prepareStatement(
                "INSERT INTO user_table(username, email, account_password) VALUES (?, ?, ?);",
                Statement.RETURN_GENERATED_KEYS);
        userInsert.setString(1, "foreignKeyUser");
        userInsert.setString(2, "fkuser@example.com");
        userInsert.setString(3, "secure");
        userInsert.executeUpdate();

        ResultSet keys = userInsert.getGeneratedKeys();
        assertTrue(keys.next());
        int userId = keys.getInt(1);

        // Insert password
        PreparedStatement passInsert = conn.prepareStatement(
                "INSERT INTO passwords(user_id, website, username, password) VALUES (?, ?, ?, ?);");
        passInsert.setInt(1, userId);
        passInsert.setString(2, "example.com");
        passInsert.setString(3, "fkuser");
        passInsert.setString(4, "hunter2");

        int rows = passInsert.executeUpdate();
        assertEquals(1, rows, "Should insert 1 password linked to existing user.");
    }



    @Test
    @Order(8)
    void testRetrieveInsertedUserData() throws SQLException {
        String username = "retriever";
        String email = "retrieve@example.com";

        PreparedStatement ps = conn.prepareStatement(
                "INSERT INTO user_table(username, email, account_password) VALUES (?, ?, ?);");
        ps.setString(1, username);
        ps.setString(2, email);
        ps.setString(3, "password123");
        ps.executeUpdate();

        Statement stmt = conn.createStatement();
        ResultSet rs = stmt.executeQuery("SELECT * FROM user_table WHERE username = '" + username + "';");
        assertTrue(rs.next());
        assertEquals(username, rs.getString("username"));
        assertEquals(email, rs.getString("email"));
    }
    
}


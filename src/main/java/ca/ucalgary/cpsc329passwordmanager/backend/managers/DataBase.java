package ca.ucalgary.cpsc329passwordmanager.backend.managers;

import java.sql.*;

public class DataBase {
    private static final String URL = "jdbc:sqlite:passwords.db";

    /**
     * Initializes the database, called on application start
     */
    public static void initialize() {
        try {
            DriverManager.getConnection(URL); // Establish Connection to database
            createTable();
        } catch (SQLException e) {
            System.out.println(e);
        }
    }

    /**
     * Gets the connection to the database (singleton pattern)
     * @return the connection
     */
    public static Connection connect() throws SQLException {
        return DriverManager.getConnection(URL);
    }

    private static void createTable() {
        String createUsersTable =
                "CREATE TABLE IF NOT EXISTS user_table( "
                        + "     user_id INTEGER PRIMARY KEY AUTOINCREMENT,"
                        + "     username TEXT UNIQUE NOT NULL,"
                        + "     email TEXT UNIQUE NOT NULL,"
                        + "     account_password TEXT NOT NULL"
                        + ");";

        String createPasswordsTable =
                "CREATE TABLE IF NOT EXISTS passwords("
                        + "     password_id INTEGER PRIMARY KEY AUTOINCREMENT,"
                        + "     user_id INTEGER NOT NULL,"
                        + "     website TEXT NOT NULL,"
                        + "     username TEXT NOT NULL,"
                        + "     password TEXT NOT NULL,"
                        + "     FOREIGN KEY (user_id) REFERENCES user_table(user_id) ON DELETE CASCADE"
                        + ");";


        try (Connection connection = connect()) {
            if (connection != null) {
                Statement statement = connection.createStatement();
                statement.execute(createUsersTable);
                statement.execute(createPasswordsTable);
            }
        } catch (SQLException e) {
            System.out.println(e.getMessage());
        }
    }

}


// TO-DO: site all documentations used
//https://www.sqlitetutorial.net/sqlite-foreign-key/
//https://www.sqlite.org/lang.html
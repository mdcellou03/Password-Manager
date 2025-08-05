package ca.ucalgary.cpsc329passwordmanager.backend.managers;
import java.sql.*;

import ca.ucalgary.cpsc329passwordmanager.backend.models.User;

public class DataBaseManager {
    private static final String DB_URL = "jdbc:sqlite:passwords.db";
    // TO-DO make sure to encrypt the password before storing it
    public static User storeUser(String username, String email, String password){
        String sql = "INSERT INTO user_table (username, email, account_password) VALUES (?, ?, ?)";
        try (Connection connection = DataBase.connect()) { //connect to database
            String encryptedPassword = EncryptionManager.encryptPassword(password);     //use encryption manager to encrypt the password for this accound

            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, username);
            statement.setString(2, email);
            statement.setString(3, encryptedPassword);

            int affectedRows = statement.executeUpdate();

            if (affectedRows == 0) {
                throw new SQLException("User insertion failed!, none of the rows were affected.");
            }
            try (ResultSet generatedKeys = statement.getGeneratedKeys()) { //check if an id was generated for this username and password
                if (generatedKeys.next()) {
                    int newUserId = generatedKeys.getInt(1);
                    return new User(username,email ,newUserId); // Returns the newly inserted user with ID
                } else {
                    throw new SQLException("Creating user failed, no ID generated.");
                }
            }
        } catch (Exception e) {
            System.out.println("Could not store user!: " + e.getMessage());
            return null; // we could not successfully store the user
        }
    }

    public static User getUser(String username , String password){
        String sql = "SELECT * FROM user_table WHERE username = ?";
        try (Connection connection = DataBase.connect()) {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, username);
            ResultSet result = statement.executeQuery(); // store query's result

            if (result.next()) {
                String storedPassword = result.getString("account_password"); // get  the stored encrypted passwords
                String decryptedPassword = EncryptionManager.decryptPassword(storedPassword); //decrypt the stored the password
                if (decryptedPassword.equals(password)){ //check if the given password matches the decrypted password of the stored user
                    String email = result.getString("email");
                    int userId= result.getInt("user_id");
                    return  new User(username,email,userId);  //return the user

                }
            }

        } catch (Exception e) {
            System.out.println("Could not get user!: " + e.getMessage());
        }
        return null;  //the username and password were not found in the database
    }
    // new user validation (should it not be handled by SQlite anyway ? @Korede
    public static boolean userExists(String username, String email) {
        String sql = "SELECT * FROM user_table WHERE username = ? OR email = ?";
        try (Connection connection = DataBase.connect()) {
            PreparedStatement statement = connection.prepareStatement(sql);
            statement.setString(1, username);
            statement.setString(2, email);
            ResultSet result = statement.executeQuery();
            return result.next(); // true if a match is found
        } catch (SQLException e) {
            System.out.println("Could not check if user exists: " + e.getMessage());
            return true; // assume user exists if there's an error
        }
    }


}





package ca.ucalgary.cpsc329passwordmanager.backend.managers;
import ca.ucalgary.cpsc329passwordmanager.backend.dtos.PasswordEntry;
import ca.ucalgary.cpsc329passwordmanager.backend.dtos.PasswordQuery;

import java.sql.*;
import java.util.ArrayList;
import java.util.Objects;


public class PasswordManager {

    /**
     * Gets all saved passwords for the current user
     * @return The list of all passwords of the current user
     */
    public static ArrayList<PasswordEntry> getPassword(int userID) {
        ArrayList<PasswordEntry> passwords = new ArrayList<>();
        String sql = "SELECT password_id, website, username, password FROM passwords WHERE user_id = ?";
        try (Connection connection = DataBase.connect()) {
            if (connection != null) {
                PreparedStatement preparedStatement = connection.prepareStatement(sql);
                preparedStatement.setInt(1, userID);
                ResultSet resultSet = preparedStatement.executeQuery();
                while(resultSet.next()){
                    int passwordID = resultSet.getInt("password_id");
                    String website = resultSet.getString("website");
                    String username = resultSet.getString("username");
                    String password = resultSet.getString("password");
                    passwords.add(new PasswordEntry(passwordID, website, username, EncryptionManager.decryptPassword(password)));
                }
            }
        } catch (Exception e) {
            System.out.println(e.getMessage());
            return new ArrayList<>();
        }
        return passwords;
    }

    /**
     * Stores the password under the user
     * @param userID the user's user ID
     * @param passwordQuery the password data
     * @return the updated password data
     */
    public static PasswordEntry storePassword(int userID, PasswordQuery passwordQuery) {
        String sql = "INSERT INTO passwords (user_id,website,username,password) VALUES (?,?,?,?)";
        try (Connection connection = Objects.requireNonNull(DataBase.connect())) {
            PreparedStatement preparedstatement = connection.prepareStatement(sql, Statement.RETURN_GENERATED_KEYS);
            preparedstatement.setInt(1, userID);
            preparedstatement.setString(2, passwordQuery.website());
            preparedstatement.setString(3, passwordQuery.username());
            preparedstatement.setString(4, EncryptionManager.encryptPassword(passwordQuery.password()));
            preparedstatement.executeUpdate();
            ResultSet resultSet = preparedstatement.getGeneratedKeys();
            if (resultSet.next()) {
                return new PasswordEntry(
                        resultSet.getInt(1),
                        passwordQuery.website(),
                        passwordQuery.username(),
                        passwordQuery.password()
                );
            }
        } catch (Exception e) {
            e.printStackTrace();
        }
        return null;
    }

    /**
     * Updates the password entry under the user based on password ID
     * @param passwordEntry the password entry to update
     * @return true if successful
     */
    public static boolean updatePassword(PasswordEntry passwordEntry) {
        String sql = "UPDATE passwords SET website = ?, username = ?, password = ? WHERE password_id = ?";
        try (Connection connection = Objects.requireNonNull(DataBase.connect())) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setString(1, passwordEntry.website());
            preparedStatement.setString(2, passwordEntry.username());
            preparedStatement.setString(3, EncryptionManager.encryptPassword(passwordEntry.password()));
            preparedStatement.setInt(4, passwordEntry.passwordID());
            preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }

    public static boolean deletePassword(int passwordID) {
        String sql = "DELETE from passwords WHERE password_id = ?";
        try (Connection connection = Objects.requireNonNull(DataBase.connect())) {
            PreparedStatement preparedStatement = connection.prepareStatement(sql);
            preparedStatement.setInt(1, passwordID);
            preparedStatement.executeUpdate();
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
        return true;
    }
}

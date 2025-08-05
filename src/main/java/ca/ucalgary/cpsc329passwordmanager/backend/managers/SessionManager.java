package ca.ucalgary.cpsc329passwordmanager.backend.managers;

import ca.ucalgary.cpsc329passwordmanager.backend.models.User;

public class SessionManager {
    private static User currentUser;

    public static void setCurrentUser(User user){
        currentUser = user;
    }

    public static User getCurrentUser() {
        if (currentUser == null){
            throw new RuntimeException("There is no current user to get!");
        }
        return currentUser;
    }

    public static void logOutCurrentUser(){
        currentUser = null;
    }

}

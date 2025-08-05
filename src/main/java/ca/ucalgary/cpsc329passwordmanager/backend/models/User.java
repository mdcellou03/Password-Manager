package ca.ucalgary.cpsc329passwordmanager.backend.models;

public class User { //login and create and account
    private final String username;
    private final String email;
    private final int user_id;

    public User(String username,String email,int user_id) {
        this.username = username;
        this.email = email;
        this.user_id = user_id;  //keep track of user id for each user
    }

    public String getEmail() {
        return email;
    }

    public String getUsername() {
        return username;
    }

    public int getUser_id() {
        return user_id;
    }
}

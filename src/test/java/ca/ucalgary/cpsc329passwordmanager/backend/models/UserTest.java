//package ca.ucalgary.cpsc329passwordmanager.backend.models;
//
//import org.junit.jupiter.api.Test;
//import static org.junit.jupiter.api.Assertions.*;
//
//class UserTest {
//
//    @Test
//    void testUserObjectCreation() {
//        User user = new User("ahmed", "ahmed@example.com", 42);
//        assertNotNull(user);
//    }
//
//    @Test
//    void testUsernameRetrieval() {
//        User user = new User("user123", "user@example.com", 7);
//        assertEquals("user123", user.getUsername());
//    }
//
//    @Test
//    void testEmailRetrieval() {
//        User user = new User("test", "email@domain.com", 3);
//        assertTrue(user.getEmail().contains("@"));
//        assertTrue(user.getEmail().endsWith(".com"));
//    }
//
//    @Test
//    void testUserIdIsPositive() {
//        User user = new User("check", "check@site.org", 99);
//        assertTrue(user.getUser_id() > 0);
//    }
//
//    @Test
//    void testUsernameLengthGreaterThanThreshold() {
//        User user = new User("mathematician99", "math@logic.com", 12);
//        assertTrue(user.getUsername().length() >= 5);
//    }
//
//    @Test
//    void testUserIdModulusCheck() {
//        User user = new User("modulus", "mod@ulus.com", 25);
//        assertEquals(0, user.getUser_id() % 5);  // divisible by 5?
//    }
//
//    @Test
//    void testCreateAccountReturnsTrue() {
//        User user = new User("create", "account@true.com", 1);
//        assertTrue(user.createAccount());
//    }
//
//    @Test
//    void testLoginReturnsTrue() {
//        User user = new User("login", "login@true.com", 2);
//        assertTrue(user.login());
//    }
//
//    @Test
//    void testEmailDomainExtraction() {
//        User user = new User("domainTest", "username@university.edu", 77);
//        String domain = user.getEmail().split("@")[1];
//        assertEquals("university.edu", domain);
//    }
//
//    @Test
//    void testMultipleUsersHaveUniqueIds() {
//        User u1 = new User("A", "a@a.com", 1);
//        User u2 = new User("B", "b@b.com", 2);
//        assertNotEquals(u1.getUser_id(), u2.getUser_id());
//    }
//}

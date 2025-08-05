package ca.ucalgary.cpsc329passwordmanager.backend.enums;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class PasswordStrengthTest {

    @Test
    void testWeakPassword() {
        String password = "fred"; // Too short, no digits, no uppercase, no symbols
        PasswordStrength strength = PasswordStrength.checkStrength(password);
        assertEquals(PasswordStrength.WEAK, strength);
    }

    @Test
    void testMediumPassword() {
        String password = "Dinos579"; // Long enough and has upper/lower/digit, but no symbol
        PasswordStrength strength = PasswordStrength.checkStrength(password);
        assertEquals(PasswordStrength.MEDIUM, strength);
    }

    @Test
    void testStrongPassword() {
        String password = "FredEatsFLIES!9."; // Long, upper/lower, digits, symbols — max points
        PasswordStrength strength = PasswordStrength.checkStrength(password);
        assertEquals(PasswordStrength.STRONG, strength);
    }

    @Test
    void testPasswordWithOnlyLength() {
        String password = "longpassword"; // 12+ lowercase only
        PasswordStrength strength = PasswordStrength.checkStrength(password);
        assertEquals(PasswordStrength.MEDIUM, strength); // Length ≥ 8 + Length ≥ 12 + lowercase = 3 points
    }

    @Test
    void testPasswordWithLengthAndDigitsButNoLetters() {
        String password = "1234567890!@#"; // Digits + symbols, long, but no letters
        PasswordStrength strength = PasswordStrength.checkStrength(password);
        assertEquals(PasswordStrength.MEDIUM, strength); // Length + digits + symbols = 4
    }

    @Test
    void testPasswordWithMixedCaseAndNoSymbolsOrDigits() {
        String password = "JustUpperAndLower"; // Upper + lower + length
        PasswordStrength strength = PasswordStrength.checkStrength(password);
        assertEquals(PasswordStrength.MEDIUM, strength); // Upper + lower + ≥ 8 = 3
    }

    @Test
    void testMinimalStrongPassword() {
        String password = "A1b@5678"; // Just enough to hit 5+ score
        PasswordStrength strength = PasswordStrength.checkStrength(password);
        assertEquals(PasswordStrength.STRONG, strength); // Hits 5 exactly
    }

    @Test
    void testNullOrEmptyPassword() {
        String password = "";
        PasswordStrength strength = PasswordStrength.checkStrength(password);
        assertEquals(PasswordStrength.WEAK, strength); // Nothing matches
    }


}

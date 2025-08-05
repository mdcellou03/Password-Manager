package ca.ucalgary.cpsc329passwordmanager.backend.enums;

/**
 * Enum for the strength of user password.
 */
public enum PasswordStrength {
    WEAK(1),
    MEDIUM(2),
    STRONG(3);

    private final int level;

    PasswordStrength(int level) {
        this.level = level;
    }

    public int getLevel() {
        return level;
    } // get level is not used but the IDE suggest that we keep it

    public static PasswordStrength checkStrength(String password) {
        int score = 0;
        if (password.length() >= 8) {
            score++;
        }
        if (password.length() >= 12) { // Discuss strength of password with team because "1111111111111" is weak but is medium by code
            score++;
        }
        if (password.matches(".*[A-Z].*")) { // Check if the password string contains an uppercase letter
            score++;
        }
        if (password.matches(".*[a-z].*")) { // Check if the password string contains a lowercase letter
            score++;
        }
        if (password.matches(".*[0123456789].*")) { // Check if the password string contains a digit
            score++;
        }
        if (password.matches(".*[!@#$%^&*(),.?\":{}|<>].*")) { // Check if the password string contains one of those symbols
            score++;
        }

        if (score <= 2 ) { // Assign based on score of the password
            return WEAK;
        } else if (score <= 4) {
            return MEDIUM;
        } else {
            return STRONG;
        }
    }
}



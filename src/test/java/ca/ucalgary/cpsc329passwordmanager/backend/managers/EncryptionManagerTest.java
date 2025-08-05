package ca.ucalgary.cpsc329passwordmanager.backend.managers;

import org.junit.jupiter.api.*;

import static org.junit.jupiter.api.Assertions.*;

public class EncryptionManagerTest {

    @Test
    void testEncryptDecryptCycle() throws Exception {
        String original = "mySecurePassword";
        String encrypted = EncryptionManager.encryptPassword(original);
        String decrypted = EncryptionManager.decryptPassword(encrypted);
        assertEquals(original, decrypted);
    }

    @Test
    void testEncryptedOutputIsNotPlaintext() throws Exception {
        String original = "plain";
        String encrypted = EncryptionManager.encryptPassword(original);
        assertNotEquals(original, encrypted);
    }

    @Test
    void testEncryptionOutputIsBase64() throws Exception {
        String encrypted = EncryptionManager.encryptPassword("sample");
        assertDoesNotThrow(() -> java.util.Base64.getDecoder().decode(encrypted));
    }

    @Test
    void testIVIsDifferentEachTime() throws Exception {
        String p = "repeatable";
        String e1 = EncryptionManager.encryptPassword(p);
        String e2 = EncryptionManager.encryptPassword(p);
        assertNotEquals(e1, e2, "IV randomness should produce different ciphertexts for same input");
    }

    @Test
    void testDecryptingTamperedDataFails() {
        assertThrows(Exception.class, () -> {
            String encrypted = EncryptionManager.encryptPassword("secret");
            String tampered = encrypted.substring(0, encrypted.length() - 1) + "Z";
            EncryptionManager.decryptPassword(tampered);
        });
    }

    @Test
    void testEmptyStringEncryptionDecryption() throws Exception {
        String encrypted = EncryptionManager.encryptPassword("");
        String decrypted = EncryptionManager.decryptPassword(encrypted);
        assertEquals("", decrypted);
    }

    @Test
    void testUnicodeSupport() throws Exception {
        String input = "パスワード🌸🚀";
        String encrypted = EncryptionManager.encryptPassword(input);
        String decrypted = EncryptionManager.decryptPassword(encrypted);
        assertEquals(input, decrypted);
    }

    @Test
    void testLongPasswordEncryption() throws Exception {
        String longPass = "a".repeat(1000);
        String encrypted = EncryptionManager.encryptPassword(longPass);
        String decrypted = EncryptionManager.decryptPassword(encrypted);
        assertEquals(longPass, decrypted);
    }


    @Test
    void testEncryptNullThrowsException() {
        assertThrows(Exception.class, () -> EncryptionManager.encryptPassword(null));
    }

    @Test
    void testDecryptNullThrowsException() {
        assertThrows(Exception.class, () -> EncryptionManager.decryptPassword(null));
    }

    @Test
    void testDecryptShortDataThrowsException() {
        assertThrows(Exception.class, () -> EncryptionManager.decryptPassword("short"));
    }

    @Test
    void testMultipleEncryptDecryptsStillMatch() throws Exception {
        for (int i = 0; i < 10; i++) {
            String input = "round" + i;
            String encrypted = EncryptionManager.encryptPassword(input);
            String decrypted = EncryptionManager.decryptPassword(encrypted);
            assertEquals(input, decrypted);
        }
    }

    @Test
    void testWhitespaceOnlyPassword() throws Exception {
        String input = "     ";
        String encrypted = EncryptionManager.encryptPassword(input);
        String decrypted = EncryptionManager.decryptPassword(encrypted);
        assertEquals(input, decrypted);
    }

    @Test
    void testPasswordWithSymbols() throws Exception {
        String input = "!@#$%^&*()_+-=[]{};':\",.<>/?";
        String encrypted = EncryptionManager.encryptPassword(input);
        String decrypted = EncryptionManager.decryptPassword(encrypted);
        assertEquals(input, decrypted);
    }
}

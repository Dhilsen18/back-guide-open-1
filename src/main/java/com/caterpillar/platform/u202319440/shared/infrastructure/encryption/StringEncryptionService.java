package com.caterpillar.platform.u202319440.shared.infrastructure.encryption;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import javax.crypto.Cipher;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.util.Base64;

/**
 * Service for symmetric encryption and decryption of sensitive string values at persistence boundaries.
 *
 * @author Dilsen
 * @since 1.0
 */
@Service
public class StringEncryptionService {

    private static final String ALGORITHM = "AES";

    private final SecretKeySpec secretKey;

    /**
     * Creates the encryption service using the configured secret key.
     *
     * @param secretKeyValue secret key from application configuration
     */
    public StringEncryptionService(@Value("${encryption.secret-key}") String secretKeyValue) {
        byte[] keyBytes = new byte[16];
        byte[] sourceBytes = secretKeyValue.getBytes(StandardCharsets.UTF_8);
        System.arraycopy(sourceBytes, 0, keyBytes, 0, Math.min(sourceBytes.length, keyBytes.length));
        this.secretKey = new SecretKeySpec(keyBytes, ALGORITHM);
    }

    /**
     * Encrypts a plain text value for database storage.
     *
     * @param plainText value to encrypt
     * @return encrypted Base64-encoded value
     */
    public String encrypt(String plainText) {
        if (plainText == null) {
            return null;
        }
        try {
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.ENCRYPT_MODE, secretKey);
            byte[] encrypted = cipher.doFinal(plainText.getBytes(StandardCharsets.UTF_8));
            return Base64.getEncoder().encodeToString(encrypted);
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to encrypt value", exception);
        }
    }

    /**
     * Decrypts a database value back to plain text.
     *
     * @param cipherText encrypted Base64-encoded value
     * @return decrypted plain text
     */
    public String decrypt(String cipherText) {
        if (cipherText == null) {
            return null;
        }
        try {
            Cipher cipher = Cipher.getInstance(ALGORITHM);
            cipher.init(Cipher.DECRYPT_MODE, secretKey);
            byte[] decoded = Base64.getDecoder().decode(cipherText);
            byte[] decrypted = cipher.doFinal(decoded);
            return new String(decrypted, StandardCharsets.UTF_8);
        } catch (Exception exception) {
            throw new IllegalStateException("Failed to decrypt value", exception);
        }
    }
}

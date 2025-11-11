package org.example.transfer.config;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.context.annotation.Configuration;
import jakarta.annotation.PostConstruct;

@Configuration
public class EncryptionConfig {

    @Value("${app.encryption.key}")
    private String encryptionKey;

    @PostConstruct
    public void checkKey() {
        if (encryptionKey == null || encryptionKey.isEmpty()) {
            throw new IllegalStateException("APP_ENCRYPTION_KEY muhit o'zgaruvchisi (environment variable) topilmadi!");
        }
        if (encryptionKey.length() != 16 && encryptionKey.length() != 24 && encryptionKey.length() != 32) {
            throw new IllegalStateException("APP_ENCRYPTION_KEY uzunligi AES uchun 16, 24 yoki 32 bayt bo'lishi kerak.");
        }
    }
}
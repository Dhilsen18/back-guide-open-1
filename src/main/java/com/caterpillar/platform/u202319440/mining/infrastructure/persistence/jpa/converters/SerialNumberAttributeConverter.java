package com.caterpillar.platform.u202319440.mining.infrastructure.persistence.jpa.converters;

import com.caterpillar.platform.u202319440.shared.infrastructure.encryption.StringEncryptionService;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

/**
 * JPA converter that encrypts serial numbers when persisting and decrypts them when loading entities.
 *
 * @author Dilsen
 * @since 1.0
 */
@Component
@Converter
public class SerialNumberAttributeConverter implements AttributeConverter<String, String> {

    private static StringEncryptionService encryptionService;

    /**
     * Injects the encryption service used by the JPA converter.
     *
     * @param service string encryption service
     */
    @Autowired
    public void setEncryptionService(StringEncryptionService service) {
        SerialNumberAttributeConverter.encryptionService = service;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String convertToDatabaseColumn(String attribute) {
        return attribute == null ? null : encryptionService.encrypt(attribute);
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public String convertToEntityAttribute(String dbData) {
        return dbData == null ? null : encryptionService.decrypt(dbData);
    }
}

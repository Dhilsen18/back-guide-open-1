package com.caterpillar.platform.u202319440.mining.infrastructure.persistence.jpa.converters;

import com.caterpillar.platform.u202319440.mining.domain.model.valueobjects.OperationStatus;
import com.caterpillar.platform.u202319440.mining.domain.model.valueobjects.OperationStatusValue;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * JPA converter for persisting {@link OperationStatus} value objects as strings.
 *
 * @author Dilsen
 * @since 1.0
 */
@Converter
public class OperationStatusAttributeConverter implements AttributeConverter<OperationStatus, String> {

    /**
     * {@inheritDoc}
     */
    @Override
    public String convertToDatabaseColumn(OperationStatus attribute) {
        return attribute == null ? null : attribute.value().name();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public OperationStatus convertToEntityAttribute(String dbData) {
        return dbData == null ? null : new OperationStatus(OperationStatusValue.valueOf(dbData));
    }
}

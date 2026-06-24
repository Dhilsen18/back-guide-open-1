package com.caterpillar.platform.u202319440.mining.infrastructure.persistence.jpa.converters;

import com.caterpillar.platform.u202319440.mining.domain.model.valueobjects.CatMiningEquipmentUnitId;
import jakarta.persistence.AttributeConverter;
import jakarta.persistence.Converter;

/**
 * JPA converter for persisting {@link CatMiningEquipmentUnitId} value objects as strings.
 *
 * @author Dilsen
 * @since 1.0
 */
@Converter
public class CatMiningEquipmentUnitIdAttributeConverter implements AttributeConverter<CatMiningEquipmentUnitId, String> {

    /**
     * {@inheritDoc}
     */
    @Override
    public String convertToDatabaseColumn(CatMiningEquipmentUnitId attribute) {
        return attribute == null ? null : attribute.value().toString();
    }

    /**
     * {@inheritDoc}
     */
    @Override
    public CatMiningEquipmentUnitId convertToEntityAttribute(String dbData) {
        return dbData == null ? null : CatMiningEquipmentUnitId.fromString(dbData);
    }
}

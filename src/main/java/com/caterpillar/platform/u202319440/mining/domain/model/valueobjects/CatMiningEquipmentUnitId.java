package com.caterpillar.platform.u202319440.mining.domain.model.valueobjects;

import java.util.UUID;

/**
 * Value object representing the business identifier of a mining equipment unit.
 *
 * @param value non-null, non-empty GUID value
 * @author Dilsen
 * @since 1.0
 */
public record CatMiningEquipmentUnitId(UUID value) {

    /**
     * Compact constructor enforcing a non-null, non-empty identifier.
     */
    public CatMiningEquipmentUnitId {
        if (value == null) {
            throw new IllegalArgumentException("equipmentUnitId must not be null");
        }
    }

    /**
     * Generates a new business identifier for a mining equipment unit.
     *
     * @return newly generated identifier
     */
    public static CatMiningEquipmentUnitId generate() {
        return new CatMiningEquipmentUnitId(UUID.randomUUID());
    }

    /**
     * Reconstructs the identifier from its persisted string representation.
     *
     * @param rawValue GUID text
     * @return identifier value object
     */
    public static CatMiningEquipmentUnitId fromString(String rawValue) {
        if (rawValue == null || rawValue.isBlank()) {
            throw new IllegalArgumentException("equipmentUnitId must not be null or blank");
        }
        return new CatMiningEquipmentUnitId(UUID.fromString(rawValue));
    }
}

package com.caterpillar.platform.u202319440.mining.domain.model.valueobjects;

/**
 * Value object encapsulating the operational status of a mining equipment unit.
 *
 * @param value operational status enum value
 * @author Dilsen
 * @since 1.0
 */
public record OperationStatus(OperationStatusValue value) {

    private static final String INVALID_MESSAGE_KEY = "equipment.unit.error.operationStatus.invalid";

    public OperationStatus {
        if (value == null) {
            throw new IllegalArgumentException(INVALID_MESSAGE_KEY);
        }
    }

    /**
     * Creates an operation status from its string representation.
     *
     * @param rawStatus status text
     * @return operation status value object
     */
    public static OperationStatus fromString(String rawStatus) {
        if (rawStatus == null || rawStatus.isBlank()) {
            throw new IllegalArgumentException("equipment.unit.error.operationStatus.notBlank");
        }
        try {
            return new OperationStatus(OperationStatusValue.valueOf(rawStatus.trim().toUpperCase()));
        } catch (IllegalArgumentException exception) {
            throw new IllegalArgumentException(INVALID_MESSAGE_KEY);
        }
    }
}

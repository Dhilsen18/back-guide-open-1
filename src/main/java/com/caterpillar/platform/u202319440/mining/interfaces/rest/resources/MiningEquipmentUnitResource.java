package com.caterpillar.platform.u202319440.mining.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;

import java.time.Instant;

/**
 * Response resource representing a mining equipment unit.
 *
 * @param id               database identifier
 * @param equipmentUnitId  business identifier
 * @param model            equipment model
 * @param serialNumber     equipment serial number
 * @param operationStatus  operational status
 * @param assignedMineSite assigned mine site
 * @param gpsLatitude      GPS latitude
 * @param gpsLongitude     GPS longitude
 * @param hoursOfOperation accumulated operating hours
 * @param createdAt        creation timestamp
 * @param updatedAt        last update timestamp
 * @author Dilsen
 * @since 1.0
 */
@Schema(description = "Response resource representing a mining equipment unit")
public record MiningEquipmentUnitResource(
        @Schema(description = "Database identifier", example = "1")
        Integer id,

        @Schema(description = "Business identifier", example = "3fa85f64-5717-4562-b3fc-2c963f66afa6")
        String equipmentUnitId,

        @Schema(description = "Equipment model", example = "CAT 797F")
        String model,

        @Schema(description = "Equipment serial number", example = "SN-12345")
        String serialNumber,

        @Schema(description = "Operational status", example = "ACTIVE")
        String operationStatus,

        @Schema(description = "Assigned mine site", example = "Yanacocha Mine")
        String assignedMineSite,

        @Schema(description = "GPS latitude", example = "-6.4723")
        double gpsLatitude,

        @Schema(description = "GPS longitude", example = "-78.1529")
        double gpsLongitude,

        @Schema(description = "Hours of operation", example = "1250")
        int hoursOfOperation,

        @Schema(description = "Creation timestamp")
        Instant createdAt,

        @Schema(description = "Last update timestamp")
        Instant updatedAt) {
}

package com.caterpillar.platform.u202319440.mining.interfaces.rest.resources;

import io.swagger.v3.oas.annotations.media.Schema;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

/**
 * Request resource used to create a mining equipment unit.
 *
 * @param model            equipment model
 * @param serialNumber     equipment serial number
 * @param operationStatus  operational status
 * @param assignedMineSite assigned mine site
 * @param gpsLatitude      GPS latitude
 * @param gpsLongitude     GPS longitude
 * @param hoursOfOperation accumulated operating hours
 * @author Dilsen
 * @since 1.0
 */
@Schema(description = "Request resource used to create a mining equipment unit")
public record CreateMiningEquipmentUnitResource(
        @Schema(description = "Equipment model", example = "CAT 797F", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "{equipment.unit.error.model.notBlank}")
        String model,

        @Schema(description = "Equipment serial number", example = "SN-12345", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "{equipment.unit.error.serialNumber.notBlank}")
        String serialNumber,

        @Schema(description = "Operational status", example = "ACTIVE", allowableValues = {"ACTIVE", "IN_MAINTENANCE", "INACTIVE"}, requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "{equipment.unit.error.operationStatus.notBlank}")
        String operationStatus,

        @Schema(description = "Assigned mine site", example = "Yanacocha Mine", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotBlank(message = "{equipment.unit.error.assignedMineSite.notBlank}")
        String assignedMineSite,

        @Schema(description = "GPS latitude", example = "-6.4723", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "{equipment.unit.error.gpsLatitude.notNull}")
        Double gpsLatitude,

        @Schema(description = "GPS longitude", example = "-78.1529", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "{equipment.unit.error.gpsLongitude.notNull}")
        Double gpsLongitude,

        @Schema(description = "Hours of operation", example = "1250", requiredMode = Schema.RequiredMode.REQUIRED)
        @NotNull(message = "{equipment.unit.error.hoursOfOperation.notNull}")
        @Min(value = 0, message = "{equipment.unit.error.hoursOfOperation.min}")
        Integer hoursOfOperation) {
}

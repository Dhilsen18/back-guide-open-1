package com.caterpillar.platform.u202319440.mining.domain.model.commands;

import com.caterpillar.platform.u202319440.mining.domain.model.valueobjects.OperationStatus;
import com.caterpillar.platform.u202319440.shared.domain.model.valueobjects.GeoCoordinate;

/**
 * Command to create a new mining equipment unit aggregate.
 *
 * @param model              equipment model name
 * @param serialNumber       equipment serial number
 * @param operationStatus    operational status
 * @param assignedMineSite   assigned mine site
 * @param gpsLocation        GPS coordinate
 * @param hoursOfOperation   accumulated operating hours
 * @author Dilsen
 * @since 1.0
 */
public record CreateMiningEquipmentUnitCommand(
        String model,
        String serialNumber,
        OperationStatus operationStatus,
        String assignedMineSite,
        GeoCoordinate gpsLocation,
        int hoursOfOperation) {
}

package com.caterpillar.platform.u202319440.mining.interfaces.rest.transform;

import com.caterpillar.platform.u202319440.mining.domain.model.commands.CreateMiningEquipmentUnitCommand;
import com.caterpillar.platform.u202319440.mining.domain.model.valueobjects.OperationStatus;
import com.caterpillar.platform.u202319440.mining.interfaces.rest.resources.CreateMiningEquipmentUnitResource;
import com.caterpillar.platform.u202319440.shared.domain.model.valueobjects.GeoCoordinate;

/**
 * Interface layer translator converting create resources into domain commands.
 *
 * @author Dilsen
 * @since 1.0
 */
public final class CreateMiningEquipmentUnitCommandFromResourceAssembler {

    private CreateMiningEquipmentUnitCommandFromResourceAssembler() {
    }

    /**
     * Converts a create resource into a domain command.
     *
     * @param resource inbound create resource
     * @return create command for the application layer
     */
    public static CreateMiningEquipmentUnitCommand toCommandFromResource(CreateMiningEquipmentUnitResource resource) {
        return new CreateMiningEquipmentUnitCommand(
                resource.model(),
                resource.serialNumber(),
                OperationStatus.fromString(resource.operationStatus()),
                resource.assignedMineSite(),
                new GeoCoordinate(resource.gpsLatitude(), resource.gpsLongitude()),
                resource.hoursOfOperation()
        );
    }
}

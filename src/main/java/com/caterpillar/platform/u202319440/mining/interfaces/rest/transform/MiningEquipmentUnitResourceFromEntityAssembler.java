package com.caterpillar.platform.u202319440.mining.interfaces.rest.transform;

import com.caterpillar.platform.u202319440.mining.domain.model.aggregates.MiningEquipmentUnit;
import com.caterpillar.platform.u202319440.mining.interfaces.rest.resources.MiningEquipmentUnitResource;

/**
 * Interface layer translator converting domain aggregates to outbound resources.
 *
 * @author Dilsen
 * @since 1.0
 */
public final class MiningEquipmentUnitResourceFromEntityAssembler {

    private MiningEquipmentUnitResourceFromEntityAssembler() {
    }

    /**
     * Converts a mining equipment unit aggregate to its response resource.
     *
     * @param entity domain aggregate
     * @return outbound response resource
     */
    public static MiningEquipmentUnitResource toResourceFromEntity(MiningEquipmentUnit entity) {
        return new MiningEquipmentUnitResource(
                entity.getId(),
                entity.getEquipmentUnitId().value().toString(),
                entity.getModel(),
                entity.getSerialNumber(),
                entity.getOperationStatus().value().name(),
                entity.getAssignedMineSite(),
                entity.getGpsLocation().getLatitude(),
                entity.getGpsLocation().getLongitude(),
                entity.getHoursOfOperation(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}

package com.caterpillar.platform.u202319440.mining.infrastructure.persistence.jpa;

import com.caterpillar.platform.u202319440.mining.domain.model.aggregates.MiningEquipmentUnit;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * Repository for querying and persisting {@link MiningEquipmentUnit} aggregates.
 *
 * @author Dilsen
 * @since 1.0
 */
@Repository
public interface MiningEquipmentUnitRepository extends JpaRepository<MiningEquipmentUnit, Integer> {

    /**
     * Checks whether a mining equipment unit already exists for the given mine site and serial number.
     *
     * @param assignedMineSite assigned mine site
     * @param serialNumber     equipment serial number
     * @return {@code true} when a duplicate exists
     */
    boolean existsByAssignedMineSiteAndSerialNumber(String assignedMineSite, String serialNumber);
}

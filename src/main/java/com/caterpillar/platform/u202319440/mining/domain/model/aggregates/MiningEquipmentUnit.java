package com.caterpillar.platform.u202319440.mining.domain.model.aggregates;

import com.caterpillar.platform.u202319440.mining.domain.model.commands.CreateMiningEquipmentUnitCommand;
import com.caterpillar.platform.u202319440.mining.domain.model.valueobjects.CatMiningEquipmentUnitId;
import com.caterpillar.platform.u202319440.mining.domain.model.valueobjects.OperationStatus;
import com.caterpillar.platform.u202319440.mining.infrastructure.persistence.jpa.converters.CatMiningEquipmentUnitIdAttributeConverter;
import com.caterpillar.platform.u202319440.mining.infrastructure.persistence.jpa.converters.OperationStatusAttributeConverter;
import com.caterpillar.platform.u202319440.mining.infrastructure.persistence.jpa.converters.SerialNumberAttributeConverter;
import com.caterpillar.platform.u202319440.shared.domain.model.valueobjects.GeoCoordinate;
import jakarta.persistence.*;
import lombok.Getter;
import org.springframework.data.annotation.CreatedDate;
import org.springframework.data.annotation.LastModifiedDate;
import org.springframework.data.domain.AbstractAggregateRoot;
import org.springframework.data.jpa.domain.support.AuditingEntityListener;

import java.time.Instant;

/**
 * Aggregate root representing a mining equipment unit in the Caterpillar Mining bounded context.
 * Enforces uniqueness of serial numbers within the same assigned mine site.
 *
 * @author Dilsen
 * @since 1.0
 */
@Getter
@Entity
@EntityListeners(AuditingEntityListener.class)
@Table(uniqueConstraints = {
        @UniqueConstraint(
                columnNames = {"assigned_mine_site", "serial_number"},
                name = MiningEquipmentUnit.ASSIGNED_MINE_SITE_SERIAL_NUMBER_UNIQUE_CONSTRAINT)
})
public class MiningEquipmentUnit extends AbstractAggregateRoot<MiningEquipmentUnit> {

    /** Unique constraint name shared with the persistence layer. */
    public static final String ASSIGNED_MINE_SITE_SERIAL_NUMBER_UNIQUE_CONSTRAINT =
            "uk_mining_equipment_unit_assigned_mine_site_serial_number";

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    @Column(nullable = false, updatable = false)
    @Convert(converter = CatMiningEquipmentUnitIdAttributeConverter.class)
    private CatMiningEquipmentUnitId equipmentUnitId;

    @Column(nullable = false)
    private String model;

    @Column(nullable = false)
    @Convert(converter = SerialNumberAttributeConverter.class)
    private String serialNumber;

    @Column(nullable = false)
    @Convert(converter = OperationStatusAttributeConverter.class)
    private OperationStatus operationStatus;

    @Column(nullable = false)
    private String assignedMineSite;

    @Embedded
    @AttributeOverrides({
            @AttributeOverride(name = "latitude", column = @Column(name = "gps_latitude", nullable = false)),
            @AttributeOverride(name = "longitude", column = @Column(name = "gps_longitude", nullable = false))
    })
    private GeoCoordinate gpsLocation;

    @Column(nullable = false)
    private int hoursOfOperation;

    @Column(nullable = false, updatable = false)
    @CreatedDate
    private Instant createdAt;

    @Column(nullable = false)
    @LastModifiedDate
    private Instant updatedAt;

    protected MiningEquipmentUnit() {
    }

    /**
     * Creates a mining equipment unit aggregate from a create command.
     * Generates a new business identifier at registration time.
     *
     * @param command command containing equipment unit data
     */
    public MiningEquipmentUnit(CreateMiningEquipmentUnitCommand command) {
        this.equipmentUnitId = CatMiningEquipmentUnitId.generate();
        this.model = command.model();
        this.serialNumber = command.serialNumber();
        this.operationStatus = command.operationStatus();
        this.assignedMineSite = command.assignedMineSite();
        this.gpsLocation = command.gpsLocation();
        this.hoursOfOperation = command.hoursOfOperation();
    }
}

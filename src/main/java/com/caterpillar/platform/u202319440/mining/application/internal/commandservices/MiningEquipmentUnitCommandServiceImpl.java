package com.caterpillar.platform.u202319440.mining.application.internal.commandservices;

import com.caterpillar.platform.u202319440.mining.application.commandservices.MiningEquipmentUnitCommandFailure;
import com.caterpillar.platform.u202319440.mining.application.commandservices.MiningEquipmentUnitCommandService;
import com.caterpillar.platform.u202319440.mining.domain.model.aggregates.MiningEquipmentUnit;
import com.caterpillar.platform.u202319440.mining.domain.model.commands.CreateMiningEquipmentUnitCommand;
import com.caterpillar.platform.u202319440.mining.infrastructure.persistence.jpa.MiningEquipmentUnitRepository;
import com.caterpillar.platform.u202319440.shared.application.result.Result;
import lombok.extern.slf4j.Slf4j;
import org.springframework.dao.DataIntegrityViolationException;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import static com.caterpillar.platform.u202319440.mining.domain.model.aggregates.MiningEquipmentUnit.ASSIGNED_MINE_SITE_SERIAL_NUMBER_UNIQUE_CONSTRAINT;

/**
 * Application service orchestrating mining equipment unit command operations.
 *
 * @author Dilsen
 * @since 1.0
 */
@Slf4j
@Service
public class MiningEquipmentUnitCommandServiceImpl implements MiningEquipmentUnitCommandService {

    private final MiningEquipmentUnitRepository miningEquipmentUnitRepository;

    /**
     * Creates the command service implementation.
     *
     * @param miningEquipmentUnitRepository repository for mining equipment units
     */
    public MiningEquipmentUnitCommandServiceImpl(MiningEquipmentUnitRepository miningEquipmentUnitRepository) {
        this.miningEquipmentUnitRepository = miningEquipmentUnitRepository;
    }

    /**
     * {@inheritDoc}
     */
    @Override
    @Transactional
    public Result<MiningEquipmentUnit, MiningEquipmentUnitCommandFailure> handle(CreateMiningEquipmentUnitCommand command) {
        if (miningEquipmentUnitRepository.existsByAssignedMineSiteAndSerialNumber(
                command.assignedMineSite(), command.serialNumber())) {
            log.warn("Duplicate mining equipment unit detected (pre-check): assignedMineSite={}, serialNumber={}",
                    command.assignedMineSite(), mask(command.serialNumber()));
            return duplicateResult();
        }
        try {
            var miningEquipmentUnit = new MiningEquipmentUnit(command);
            var createdUnit = miningEquipmentUnitRepository.save(miningEquipmentUnit);
            log.info("Mining equipment unit created: id={}, equipmentUnitId={}, assignedMineSite={}",
                    createdUnit.getId(),
                    createdUnit.getEquipmentUnitId().value(),
                    createdUnit.getAssignedMineSite());
            return Result.success(createdUnit);
        } catch (DataIntegrityViolationException exception) {
            if (isDuplicateViolation(exception)) {
                log.warn("Duplicate mining equipment unit detected (constraint violation): assignedMineSite={}, serialNumber={}",
                        command.assignedMineSite(), mask(command.serialNumber()));
                return duplicateResult();
            }
            log.error("Unexpected data integrity violation saving mining equipment unit", exception);
            throw exception;
        }
    }

    private Result<MiningEquipmentUnit, MiningEquipmentUnitCommandFailure> duplicateResult() {
        return Result.failure(new MiningEquipmentUnitCommandFailure.Duplicate());
    }

    private boolean isDuplicateViolation(DataIntegrityViolationException exception) {
        Throwable cause = exception;
        while (cause != null) {
            String message = cause.getMessage();
            if (message != null && message.contains(ASSIGNED_MINE_SITE_SERIAL_NUMBER_UNIQUE_CONSTRAINT)) {
                return true;
            }
            cause = cause.getCause();
        }
        return false;
    }

    private static String mask(String value) {
        if (value == null || value.length() <= 4) {
            return "****";
        }
        return "****" + value.substring(value.length() - 4);
    }
}

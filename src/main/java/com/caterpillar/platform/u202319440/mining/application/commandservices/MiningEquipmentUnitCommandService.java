package com.caterpillar.platform.u202319440.mining.application.commandservices;

import com.caterpillar.platform.u202319440.mining.domain.model.aggregates.MiningEquipmentUnit;
import com.caterpillar.platform.u202319440.mining.domain.model.commands.CreateMiningEquipmentUnitCommand;
import com.caterpillar.platform.u202319440.shared.application.result.Result;

/**
 * Application service contract for mining equipment unit command operations.
 *
 * @author Dilsen
 * @since 1.0
 */
public interface MiningEquipmentUnitCommandService {

    /**
     * Handles the creation of a mining equipment unit.
     *
     * @param command create command
     * @return result containing the created aggregate or a command failure
     */
    Result<MiningEquipmentUnit, MiningEquipmentUnitCommandFailure> handle(CreateMiningEquipmentUnitCommand command);
}

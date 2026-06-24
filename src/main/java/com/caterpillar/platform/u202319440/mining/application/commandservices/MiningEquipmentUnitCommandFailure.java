package com.caterpillar.platform.u202319440.mining.application.commandservices;

/**
 * Failure types for mining equipment unit command execution.
 *
 * @author Dilsen
 * @since 1.0
 */
public sealed interface MiningEquipmentUnitCommandFailure permits MiningEquipmentUnitCommandFailure.Duplicate {

    /**
     * @return message key associated with the failure
     */
    String messageKey();

    /**
     * Duplicate serial number within the same mine site.
     */
    record Duplicate() implements MiningEquipmentUnitCommandFailure {

        /**
         * {@inheritDoc}
         */
        @Override
        public String messageKey() {
            return "equipment.unit.error.duplicate";
        }
    }
}

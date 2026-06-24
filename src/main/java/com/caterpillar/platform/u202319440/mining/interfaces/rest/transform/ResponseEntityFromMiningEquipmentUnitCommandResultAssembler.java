package com.caterpillar.platform.u202319440.mining.interfaces.rest.transform;

import com.caterpillar.platform.u202319440.mining.application.commandservices.MiningEquipmentUnitCommandFailure;
import com.caterpillar.platform.u202319440.mining.domain.model.aggregates.MiningEquipmentUnit;
import com.caterpillar.platform.u202319440.shared.application.result.Result;
import org.springframework.context.MessageSource;
import org.springframework.context.i18n.LocaleContextHolder;
import org.springframework.http.HttpStatus;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;

import static org.springframework.http.HttpStatus.CREATED;

/**
 * Interface layer translator converting command results into HTTP responses.
 *
 * @author Dilsen
 * @since 1.0
 */
public final class ResponseEntityFromMiningEquipmentUnitCommandResultAssembler {

    private ResponseEntityFromMiningEquipmentUnitCommandResultAssembler() {
    }

    /**
     * Converts a command result into an HTTP response entity.
     *
     * @param result        command execution result
     * @param messageSource source for localized messages
     * @return HTTP response with created resource or problem detail
     */
    public static ResponseEntity<?> toResponseEntityFromResult(
            Result<MiningEquipmentUnit, MiningEquipmentUnitCommandFailure> result,
            MessageSource messageSource) {
        return result.fold(
                unit -> new ResponseEntity<>(
                        MiningEquipmentUnitResourceFromEntityAssembler.toResourceFromEntity(unit),
                        CREATED),
                failure -> {
                    HttpStatus status = statusFromFailure(failure);
                    return ResponseEntity.status(status).body(ProblemDetail.forStatusAndDetail(
                            status,
                            localizedMessage(messageSource, failure.messageKey())));
                });
    }

    private static HttpStatus statusFromFailure(MiningEquipmentUnitCommandFailure failure) {
        if (failure instanceof MiningEquipmentUnitCommandFailure.Duplicate) {
            return HttpStatus.CONFLICT;
        }
        return HttpStatus.BAD_REQUEST;
    }

    private static String localizedMessage(MessageSource messageSource, String messageKey) {
        return messageSource.getMessage(messageKey, null, messageKey, LocaleContextHolder.getLocale());
    }
}

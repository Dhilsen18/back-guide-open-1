package com.caterpillar.platform.u202319440.mining.interfaces.rest;

import com.caterpillar.platform.u202319440.mining.application.commandservices.MiningEquipmentUnitCommandService;
import com.caterpillar.platform.u202319440.mining.interfaces.rest.resources.CreateMiningEquipmentUnitResource;
import com.caterpillar.platform.u202319440.mining.interfaces.rest.resources.MiningEquipmentUnitResource;
import com.caterpillar.platform.u202319440.mining.interfaces.rest.transform.CreateMiningEquipmentUnitCommandFromResourceAssembler;
import com.caterpillar.platform.u202319440.mining.interfaces.rest.transform.ResponseEntityFromMiningEquipmentUnitCommandResultAssembler;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.extern.slf4j.Slf4j;
import org.springframework.context.MessageSource;
import org.springframework.http.ProblemDetail;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import static org.springframework.http.MediaType.APPLICATION_JSON_VALUE;

/**
 * Inbound REST service for mining equipment unit operations in the mining bounded context.
 *
 * @author Dilsen
 * @since 1.0
 */
@Slf4j
@RestController
@RequestMapping(value = "/api/v1/equipment-units", produces = APPLICATION_JSON_VALUE)
@Tag(name = "Equipment Units", description = "Endpoints for mining equipment units")
public class EquipmentUnitsController {

    private final MiningEquipmentUnitCommandService miningEquipmentUnitCommandService;
    private final MessageSource messageSource;

    /**
     * Creates the equipment units controller.
     *
     * @param miningEquipmentUnitCommandService command service for equipment units
     * @param messageSource                     source for localized messages
     */
    public EquipmentUnitsController(
            MiningEquipmentUnitCommandService miningEquipmentUnitCommandService,
            MessageSource messageSource) {
        this.miningEquipmentUnitCommandService = miningEquipmentUnitCommandService;
        this.messageSource = messageSource;
    }

    /**
     * Creates a new mining equipment unit.
     *
     * @param resource request payload
     * @return created mining equipment unit resource or error response
     */
    @Operation(
            summary = "Create a mining equipment unit",
            description = "Registers a new mining equipment unit with auto-generated id and equipmentUnitId",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    required = true,
                    description = "Mining equipment unit creation request",
                    content = @Content(schema = @Schema(implementation = CreateMiningEquipmentUnitResource.class))))
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Mining equipment unit created",
                    content = @Content(schema = @Schema(implementation = MiningEquipmentUnitResource.class))),
            @ApiResponse(responseCode = "400", description = "Bad request",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class))),
            @ApiResponse(responseCode = "409", description = "Conflict - duplicate serial number at assigned mine site",
                    content = @Content(schema = @Schema(implementation = ProblemDetail.class)))
    })
    @PostMapping(consumes = APPLICATION_JSON_VALUE)
    public ResponseEntity<?> createMiningEquipmentUnit(@Valid @RequestBody CreateMiningEquipmentUnitResource resource) {
        log.debug("POST /api/v1/equipment-units – model={}, assignedMineSite={}",
                resource.model(), resource.assignedMineSite());
        var result = miningEquipmentUnitCommandService.handle(
                CreateMiningEquipmentUnitCommandFromResourceAssembler.toCommandFromResource(resource));
        var response = ResponseEntityFromMiningEquipmentUnitCommandResultAssembler
                .toResponseEntityFromResult(result, messageSource);
        log.debug("POST /api/v1/equipment-units – response status={}", response.getStatusCode());
        return response;
    }
}

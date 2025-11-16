package org.treatments.platform.u202121579.pc24341u202121579.diagnosis.interfaces.rest.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.Schema;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.queries.GetDiseasesByIdQuery;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.services.DiseasesCommandService;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.services.DiseasesQueryService;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.interfaces.rest.assemblers.DiseasesAssembler;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.interfaces.rest.resource.CreateDiseasesRequest;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.interfaces.rest.resource.DiseasesResponse;
import org.treatments.platform.u202121579.pc24341u202121579.shared.interfaces.rest.resources.BadRequestResponse;
import org.treatments.platform.u202121579.pc24341u202121579.shared.interfaces.rest.resources.InternalServerErrorResponse;
import org.treatments.platform.u202121579.pc24341u202121579.shared.interfaces.rest.resources.ServiceUnavailableResponse;

import java.util.Objects;

/**
 * REST controller for managing diseases.
 *
 * @author Renso Anthony Julca Cruz
 */
@CrossOrigin(origins = "*", methods = { RequestMethod.POST, RequestMethod.GET,
        RequestMethod.PUT, RequestMethod.DELETE })
@RestController
@RequestMapping(value = "/api/v1/treatments/{diagnosisId}/diseases", produces = MediaType.APPLICATION_JSON_VALUE)
@Tag(name = "Diseases", description = "Diseases Management Endpoints")
public class DiseasesController {
    private final DiseasesQueryService diseasesQueryService;
    private final DiseasesCommandService diseasesCommandService;

    /**
     * Constructor for DiseasesController.
     *
     * @param diseasesCommandService the service for handling profile commands
     *
     * @author Renso Anthony Julca Cruz
     */
    public DiseasesController(DiseasesQueryService diseasesQueryService , DiseasesCommandService diseasesCommandService) {
        this.diseasesQueryService = diseasesQueryService;
        this.diseasesCommandService = diseasesCommandService;
    }

    /**
     * Endpoint to create a new Diseases.
     *
     * @param request the Diseases data to be created
     * @return a ResponseEntity containing the created Diseases resource or a bad request status
     *     if creation fails
     *
     * @author Renso Anthony Julca Cruz
     *
     */
    @Operation(summary = "Create a new diseases",
            description = "Creates a new diseases with the provided data",
            requestBody = @io.swagger.v3.oas.annotations.parameters.RequestBody(
                    description = "Diseases data for creation", required = true,
                    content = @Content(
                            mediaType = MediaType.APPLICATION_JSON_VALUE,
                            schema = @Schema(implementation = CreateDiseasesRequest.class)))
    )
    @ApiResponses(value = {
            @ApiResponse(responseCode = "201", description = "Diseases created successfully"),
            @ApiResponse(responseCode = "400", description = "Bad request",
                    content = @Content(schema = @Schema(implementation = BadRequestResponse.class))),
            @ApiResponse(responseCode = "500", description = "Internal server error",
                    content = @Content(schema = @Schema(implementation = InternalServerErrorResponse.class))),
            @ApiResponse(responseCode = "503", description = "Service unavailable",
                    content = @Content(schema = @Schema(implementation = ServiceUnavailableResponse.class)))
    })
    @PostMapping
    public ResponseEntity<DiseasesResponse> createDiseases(
            @PathVariable("diagnosisId") Long diagnosisId,
            @Valid @RequestBody CreateDiseasesRequest request) {

        var createDiseasesCommand = DiseasesAssembler.toCommandFromRequest(request, diagnosisId);
        var diseasesId = this.diseasesCommandService.handle(createDiseasesCommand);

        if (Objects.isNull(diseasesId) || diseasesId.equals(0L)) {
            return ResponseEntity.badRequest().build();
        }

        var getDiseasesByIdQuery = new GetDiseasesByIdQuery(diseasesId);
        var optionalDiseases = this.diseasesQueryService.handle(getDiseasesByIdQuery);

        var diseasesResponse = DiseasesAssembler.toResponseFromEntity(optionalDiseases.get());
        return new ResponseEntity<>(diseasesResponse, HttpStatus.CREATED);
    }
}

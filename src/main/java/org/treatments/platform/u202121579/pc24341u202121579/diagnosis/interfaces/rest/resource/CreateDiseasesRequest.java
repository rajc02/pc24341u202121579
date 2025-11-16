package org.treatments.platform.u202121579.pc24341u202121579.diagnosis.interfaces.rest.resource;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;

public record CreateDiseasesRequest(
        @NotBlank @Size(max = 80)
        String diseaseName,

        @NotBlank
        String category,

        @NotNull
        Long causativeAgentId,

        @NotNull
        Long commonSymptomsId,

        @NotNull
        Long transmissionMethodId,

        @NotBlank @Size(max = 50)
        String preventionMethods,

        @NotNull
        Float mortalityRatePercent,

        @NotNull
        Integer incidenceRatePer100k
) { }
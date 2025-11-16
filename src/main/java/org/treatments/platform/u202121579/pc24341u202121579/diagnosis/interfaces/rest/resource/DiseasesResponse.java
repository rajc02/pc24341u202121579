package org.treatments.platform.u202121579.pc24341u202121579.diagnosis.interfaces.rest.resource;

import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.valueobjects.*;

import java.time.LocalDateTime;

public record DiseasesResponse(
        Long id,
        String diseaseName,
        Category category,
        CausativeAgentId causativeAgentId,
        CommonSymptomsId commonSymptomsId,
        TransmissionMethodId transmissionMethodId,
        String preventionMethods,
        DiagnosisId diagnosisId,
        Float mortalityRatePercent,
        Integer incidenceRatePer100k,
        LocalDateTime createdAt,
        LocalDateTime updatedAt
) {
}

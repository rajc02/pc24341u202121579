package org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.commands;

import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.valueobjects.*;

public record CreateDiseasesCommand(
        String diseaseName,
        Category category,
        CausativeAgentId causativeAgentId,
        CommonSymptomsId commonSymptomsId,
        TransmissionMethodId transmissionMethodId,
        String preventionMethods,
        DiagnosisId diagnosisId,
        Float mortalityRatePercent,
        Integer incidenceRatePer100k
) {
}


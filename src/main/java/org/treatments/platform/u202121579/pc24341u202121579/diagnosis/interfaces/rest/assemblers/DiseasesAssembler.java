package org.treatments.platform.u202121579.pc24341u202121579.diagnosis.interfaces.rest.assemblers;

import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.aggregates.Diseases;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.commands.CreateDiseasesCommand;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.valueobjects.*;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.interfaces.rest.resource.CreateDiseasesRequest;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.interfaces.rest.resource.DiseasesResponse;

public class DiseasesAssembler {
    public static CreateDiseasesCommand toCommandFromRequest(CreateDiseasesRequest request, Long diagnosisIdFromPath) {
        Category category = new Category(CategoryTypes.fromName(request.category()));

        return new CreateDiseasesCommand(
                request.diseaseName(),
                category,
                new CausativeAgentId(request.causativeAgentId()),
                new CommonSymptomsId(request.commonSymptomsId()),
                new TransmissionMethodId(request.transmissionMethodId()),
                request.preventionMethods(),
                new DiagnosisId(diagnosisIdFromPath),
                request.mortalityRatePercent(),
                request.incidenceRatePer100k()
        );
    }

    public static DiseasesResponse toResponseFromEntity(Diseases entity) {
        return new DiseasesResponse(
                entity.getId(),
                entity.getDiseaseName(),
                entity.getCategory(),
                entity.getCausativeAgentId(),
                entity.getCommonSymptomsId(),
                entity.getTransmissionMethodId(),
                entity.getPreventionMethods(),
                entity.getDiagnosisId(),
                entity.getMortalityRatePercent(),
                entity.getIncidenceRatePer100k(),
                entity.getCreatedAt(),
                entity.getUpdatedAt()
        );
    }
}

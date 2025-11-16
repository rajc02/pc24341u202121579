package org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.services;

import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.aggregates.Diseases;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.queries.GetDiseasesByIdQuery;

import java.util.Optional;

public interface DiseasesQueryService {
    Optional<Diseases> handle(GetDiseasesByIdQuery query);
}

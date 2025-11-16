package org.treatments.platform.u202121579.pc24341u202121579.diagnosis.application.internal.queryservices;

import org.springframework.stereotype.Service;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.aggregates.Diseases;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.queries.GetDiseasesByIdQuery;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.services.DiseasesQueryService;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.infrastructure.persistence.jpa.repositories.DiseasesRepository;
import org.treatments.platform.u202121579.pc24341u202121579.shared.domain.exceptions.NotFoundIdException;

import java.util.Optional;

@Service
public class DiseasesQueryServicesImpl implements DiseasesQueryService {
    private final DiseasesRepository diseasesRepository;

    public DiseasesQueryServicesImpl(DiseasesRepository diseasesRepository) {
        this.diseasesRepository = diseasesRepository;
    }


    @Override
    public Optional<Diseases> handle(GetDiseasesByIdQuery query) {
        return Optional.ofNullable(
                this.diseasesRepository.findById(query.diseasesId())
                        .orElseThrow(() -> new NotFoundIdException(Diseases.class, query.diseasesId())));
    }
}

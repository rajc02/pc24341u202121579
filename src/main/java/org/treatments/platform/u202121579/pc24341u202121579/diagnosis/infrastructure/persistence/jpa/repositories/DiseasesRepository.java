package org.treatments.platform.u202121579.pc24341u202121579.diagnosis.infrastructure.persistence.jpa.repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.aggregates.Diseases;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.valueobjects.CausativeAgentId;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.valueobjects.DiagnosisId;

import java.util.Optional;

public interface DiseasesRepository extends JpaRepository<Diseases, Long> {
    Optional<Diseases> findByDiseaseNameAndCausativeAgentIdAndDiagnosisId(
            String diseaseName,
            CausativeAgentId causativeAgentId,
            DiagnosisId diagnosisId
    );
}

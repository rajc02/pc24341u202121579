package org.treatments.platform.u202121579.pc24341u202121579.diagnosis.application.internal.commandservices;

import jakarta.persistence.PersistenceException;
import org.springframework.stereotype.Service;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.aggregates.Diseases;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.commands.CreateDiseasesCommand;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.valueobjects.*;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.services.DiseasesCommandService;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.infrastructure.persistence.jpa.repositories.DiseasesRepository;

/**
 * Implementation of DiseasesCommandService.
 *
 * @author Renso Anthony Julca Cruz
 */
@Service
public class DiseasesCommandServicesImpl implements DiseasesCommandService {
    private final DiseasesRepository diseasesRepository;

    /**
     * Constructor for DiseasesCommandServicesImpl.
     *
     * @param diseasesRepository the profile repository
     *
     * @author Renso Anthony Julca Cruz
     */
    public DiseasesCommandServicesImpl(DiseasesRepository diseasesRepository) {
        this.diseasesRepository = diseasesRepository;
    }

    @Override
    public Long handle(CreateDiseasesCommand command) {
        if (this.diseasesRepository.findByDiseaseNameAndCausativeAgentIdAndDiagnosisId(
                command.diseaseName(),
                command.causativeAgentId(),
                command.diagnosisId()).isPresent()) {
            throw new PersistenceException("Disease already exists with the same name, causative agent, and diagnosis.");
        }
        var diseases = new Diseases(command);

        try {
            this.diseasesRepository.save(diseases);
        } catch (Exception e) {
            throw new PersistenceException("[DiseasesCommandServiceImpl] Error while saving diseases: "
                    + e.getMessage());
        }
        return diseases.getId();
    }
}

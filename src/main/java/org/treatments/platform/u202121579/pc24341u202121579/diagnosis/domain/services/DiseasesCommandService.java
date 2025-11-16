package org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.services;

import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.commands.CreateDiseasesCommand;

/**
 * Service interface for handling disease-related commands.
 *
 * @author Renso Anthony Julca Cruz
 */
public interface DiseasesCommandService {
    /**
     * Handles the creation of a new disease based on the provided command.
     *
     * @param command the command containing the disease information
     * @return the ID of the newly created disease
     *
     * @author Renso Anthony Julca Cruz
     */
    Long handle(CreateDiseasesCommand command);
}

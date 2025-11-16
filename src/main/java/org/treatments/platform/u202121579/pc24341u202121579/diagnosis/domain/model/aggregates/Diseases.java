package org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.aggregates;

import com.fasterxml.jackson.annotation.JsonProperty;
import jakarta.persistence.*;
import jakarta.validation.constraints.*;
import lombok.Getter;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.commands.CreateDiseasesCommand;
import org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.valueobjects.*;
import org.treatments.platform.u202121579.pc24341u202121579.shared.domain.model.aggregates.AuditableAbstractAggregateRoot;

@Entity
@Table(name = "diseases")
public class Diseases extends AuditableAbstractAggregateRoot<Diseases> {
    @Getter
    @Column(name = "disease_name", length = 80, nullable = false)
    @NotBlank
    @Size(max = 80)
    private String diseaseName;

    @Getter
    @Embedded
    @AttributeOverride(
            name = "type",
            column = @Column(name = "category_id", nullable = false)
    )
    private Category category;

    @Getter
    @Embedded
    @AttributeOverride(
            name = "causativeAgentId",
            column = @Column(name = "causative_agent_id", nullable = false)
    )
    @JsonProperty("causative_agent_id")
    private CausativeAgentId causativeAgentId;

    @Getter
    @Embedded
    @AttributeOverride(
            name = "commonSymptomsId",
            column = @Column(name = "common_symptoms_id", nullable = false)
    )
    @JsonProperty("common_symptoms_id")
    private CommonSymptomsId commonSymptomsId;

    @Getter
    @Embedded
    @AttributeOverride(
            name = "transmissionMethodId",
            column = @Column(name = "transmission_method_id", nullable = false)
    )
    @JsonProperty("transmission_method_id")
    private TransmissionMethodId transmissionMethodId;

    @Getter
    @Column(name = "prevention_methods", length = 50, nullable = false)
    @NotBlank
    @Size(max = 50)
    private String preventionMethods;

    @Getter
    @Embedded
    @AttributeOverride(
            name = "diagnosisId",
            column = @Column(name = "diagnosis_id", nullable = false)
    )
    @JsonProperty("diagnosis_id")
    private DiagnosisId diagnosisId;

    @Getter
    @NotNull
    @DecimalMin(value = "0.0")
    @DecimalMax(value = "1.0")
    @Column(name = "mortality_rate_percent", columnDefinition = "float", nullable = false)
    private Float mortalityRatePercent;

    @Getter
    @NotNull
    @Column(name = "incidence_rate_per_100k", columnDefinition = "int", nullable = false)
    private Integer incidenceRatePer100k;

    /**
     * Default constructor for JPA.
     *
     * @author Renso Anthony Julca Cruz
     */
    public Diseases() {
    }

    /**
     * Constructs a Diseases instance from a CreateDiseasesCommand.
     *
     * @param command createDiseasesCommand containing disease details
     *
     * @author Renso Anthony Julca Cruz
     */
    public Diseases(CreateDiseasesCommand command) {
        this.diseaseName = command.diseaseName();
        this.category = command.category();
        this.causativeAgentId = command.causativeAgentId();
        this.commonSymptomsId = command.commonSymptomsId();
        this.transmissionMethodId = command.transmissionMethodId();
        this.preventionMethods = command.preventionMethods();
        this.diagnosisId = command.diagnosisId();
        this.mortalityRatePercent = command.mortalityRatePercent();
        this.incidenceRatePer100k = command.incidenceRatePer100k();
    }
}

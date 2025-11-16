package org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.valueobjects;

import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public record DiagnosisId(Long diagnosisId) {
    public DiagnosisId {
        if (Objects.isNull(diagnosisId)) {
            throw new IllegalArgumentException("[DiagnosisId] id cannot be null");
        }
        if (diagnosisId <= 0) {
            throw new IllegalArgumentException("[DiagnosisId] DiagnosisId cannot be negative");
        }
    }

    public DiagnosisId() {
        this(0L);
    }

    public Long getDiagnosisId() {
        return diagnosisId;
    }
}

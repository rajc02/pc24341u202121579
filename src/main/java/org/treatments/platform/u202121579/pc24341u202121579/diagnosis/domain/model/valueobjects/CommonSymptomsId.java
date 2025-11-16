package org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.valueobjects;

import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public record CommonSymptomsId(Long commonSymptomId) {
    public CommonSymptomsId {
        if (Objects.isNull(commonSymptomId)) {
            throw new IllegalArgumentException("[CommonSymptomsId] id cannot be null");
        }
        if (commonSymptomId <= 0) {
            throw new IllegalArgumentException("[CommonSymptomsId] commonSymptomId cannot be negative");
        }
    }

    public CommonSymptomsId() { this(0L); }

    public Long getCommonSymptomId() {
        return commonSymptomId;
    }
}

package org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.valueobjects;

import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public record TransmissionMethodId(Long transmissionMethodId) {
    public TransmissionMethodId {
        if (Objects.isNull(transmissionMethodId)) {
            throw new IllegalArgumentException("[TransmissionMethodId] transmissionMethodId cannot be null");
        }
        if (transmissionMethodId <= 0) {
            throw new IllegalArgumentException("[TransmissionMethodId] transmissionMethodId cannot be negative ");
        }
    }

    public TransmissionMethodId() { this(0L); }
    public Long getTransmissionMethodId() { return transmissionMethodId; }
}

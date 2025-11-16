package org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.valueobjects;

import jakarta.persistence.Embeddable;

import java.util.Objects;

@Embeddable
public record CausativeAgentId(Long causativeAgentId) {
    public CausativeAgentId {
        if (Objects.isNull(causativeAgentId)) {
            throw new IllegalArgumentException("[CausativeAgentId] id cannot be null");
        }
        if (causativeAgentId <= 0) {
            throw new IllegalArgumentException("[CausativeAgentId] causativeAgentId cannot be negative");
        }
    }

    public CausativeAgentId() { this(0L); }
    public Long getCausativeAgentId() { return causativeAgentId; }
}

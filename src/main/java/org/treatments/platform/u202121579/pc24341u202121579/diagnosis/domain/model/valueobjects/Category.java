package org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.valueobjects;

import jakarta.persistence.Embeddable;

import java.util.Objects;

import static org.treatments.platform.u202121579.pc24341u202121579.shared.utils.Util.CATEGORY_ID_MAX;
import static org.treatments.platform.u202121579.pc24341u202121579.shared.utils.Util.CATEGORY_ID_MIN;

/**
 * Value object representing Category.
 *
 * @param type identifier of the category
 *
 * @author Renso Anthony Julca Cruz
 */
@Embeddable
public record Category(CategoryTypes type) {

    public Category {
        if (Objects.isNull(type)) {
            throw new IllegalArgumentException("[Category] Category number cannot be null or blank");
        }
        if (type.getValue() < CATEGORY_ID_MIN || type.getValue() > CATEGORY_ID_MAX) {
            throw new IllegalArgumentException(
                    "[Category] categoryId must be between " + CATEGORY_ID_MIN + " and " + CATEGORY_ID_MAX +
                            ". Received: " + type.getValue()
            );
        }
    }

    /**
     * Default constructor for JPA.
     */
    public Category() { this(null); }

    /**
     * Retrieves the corresponding {@link CategoryTypes} enum value.
     *
     * @return the matching CategoryTypes enum value
     *
     * @author Renso Anthony Julca Cruz
     */
    public CategoryTypes getType() {
        return type;
    }
}

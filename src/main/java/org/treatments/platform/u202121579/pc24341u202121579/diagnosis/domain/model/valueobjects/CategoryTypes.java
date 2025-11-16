package org.treatments.platform.u202121579.pc24341u202121579.diagnosis.domain.model.valueobjects;

import java.util.Arrays;

public enum CategoryTypes {
     INFECTIOUS(1),
     CARDIOVASCULAR(2),
     GASTROINTESTINAL(3),
     MUSCULOSKELETAL(4),
     NEUROLOGICAL(5),
     RESPIRATORY(6),
     MENTAL(7),
     IMMUNE(8);

    private final int value;

    CategoryTypes(int value) {
        this.value = value;
    }

    public int getValue() {
        return value;
    }

    public static CategoryTypes fromValue(int value) {
        return Arrays.stream(CategoryTypes.values())
                .filter(dt -> dt.value == value)
                .findFirst()
                .orElseThrow(() ->
                        new IllegalArgumentException("[CategoryTypes] Invalid value for CategoryTypes: "
                                + value));
    }

    public static CategoryTypes fromName(String name) {
        return Arrays.stream(values())
                .filter(c -> c.name().equalsIgnoreCase(name))
                .findFirst()
                .orElseThrow(() -> new IllegalArgumentException(
                        "[CategoryType] Invalid category name: " + name
                ));
    }

}

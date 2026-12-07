package com.davgeoand.api.model.palworld;

import lombok.*;

@Getter
@Setter
//@ToString
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class WorkSuitabilityLevel {
    String workSuitability;
    int level;

    @Override
    public String toString() {
        return workSuitability + " - " + level;
    }
}

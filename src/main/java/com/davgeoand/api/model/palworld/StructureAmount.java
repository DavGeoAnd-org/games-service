package com.davgeoand.api.model.palworld;

import lombok.*;

@Getter
@Setter
//@ToString
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class StructureAmount {
    Structure structure;
    int amount = 0;

    @Override
    public String toString() {
        return structure + " - " + amount;
    }
}

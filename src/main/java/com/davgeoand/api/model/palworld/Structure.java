package com.davgeoand.api.model.palworld;

import com.davgeoand.api.model.serializer.RecordIdDeserializer;
import com.davgeoand.api.model.serializer.RecordIdSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.surrealdb.RecordId;
import lombok.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Getter
@Setter
//@ToString
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode
public class Structure {
    @JsonSerialize(using = RecordIdSerializer.class)
    @JsonDeserialize(using = RecordIdDeserializer.class)
    RecordId id;
    List<WorkSuitabilityLevel> workSuitabilities = new ArrayList<>();
    double countMultiplier = 0.5;

    @Override
    public String toString() {
        return id.getId().getString();
    }

    public Map<String, Object> updateMap(Structure other) {
        Map<String, Object> updateMap = new HashMap<>();
        if (!workSuitabilities.equals(other.workSuitabilities))
            updateMap.putAll(Map.of("workSuitabilities.old", workSuitabilities.toString(), "workSuitabilities.new", other.workSuitabilities.toString()));
        if (countMultiplier != other.countMultiplier)
            updateMap.putAll(Map.of("countMultiplier.old", countMultiplier, "countMultiplier.new", other.countMultiplier));
        return updateMap;
    }
}

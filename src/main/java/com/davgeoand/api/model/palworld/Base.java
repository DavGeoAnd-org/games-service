package com.davgeoand.api.model.palworld;

import com.davgeoand.api.model.serializer.RecordIdDeserializer;
import com.davgeoand.api.model.serializer.RecordIdSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.surrealdb.RecordId;
import lombok.*;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Base {
    @JsonSerialize(using = RecordIdSerializer.class)
    @JsonDeserialize(using = RecordIdDeserializer.class)
    RecordId id;
    int workerCount = 1;

    public Map<String, Object> updateMap(Base other) {
        Map<String, Object> updateMap = new HashMap<>();
        if (workerCount != other.workerCount)
            updateMap.putAll(Map.of("workerCount.old", workerCount, "workerCount.new", other.workerCount));
        return updateMap;
    }
}

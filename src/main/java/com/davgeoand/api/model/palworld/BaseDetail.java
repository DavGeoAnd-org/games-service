package com.davgeoand.api.model.palworld;

import lombok.*;
import lombok.extern.slf4j.Slf4j;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Slf4j
@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
@EqualsAndHashCode(callSuper = true)
public class BaseDetail extends Base {
    List<StructureAmount> structures = new ArrayList<>();

    public Map<String, Object> updateMap(BaseDetail other) {
        Map<String, Object> updateMap = new HashMap<>();
        if (!structures.equals(other.structures))
            updateMap.putAll(Map.of("structures.old", structures.toString(), "structures.new", other.structures.toString()));
        return updateMap;
    }

    public Base getBase() {
        return new Base(id, workerCount);
    }
}
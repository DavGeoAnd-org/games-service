package com.davgeoand.api.model.palworld;

import com.davgeoand.api.model.serializer.RecordIdDeserializer;
import com.davgeoand.api.model.serializer.RecordIdSerializer;
import com.fasterxml.jackson.databind.annotation.JsonDeserialize;
import com.fasterxml.jackson.databind.annotation.JsonSerialize;
import com.surrealdb.RecordId;
import lombok.*;

import java.util.*;

@Getter
@Setter
@ToString
@NoArgsConstructor
@AllArgsConstructor
public class Pal {
    @JsonSerialize(using = RecordIdSerializer.class)
    @JsonDeserialize(using = RecordIdDeserializer.class)
    RecordId id;
    String paldeck = "";
    int hp = 0, attack = 0, defense = 0, own = 0;
    List<String> elements = new ArrayList<>(), farmingItems = new ArrayList<>();
    List<WorkSuitabilityLevel> workSuitabilities = new ArrayList<>();

    public static Comparator<Pal> paldeckCompare() {
        return (o1, o2) -> {
            if (o1.paldeck.isEmpty()) return Integer.MAX_VALUE;
            else if (o2.paldeck.isEmpty()) return Integer.MIN_VALUE;
            else return o1.paldeck.compareTo(o2.paldeck);
        };
    }

    public Map<String, Object> updateMap(Pal other) {
        Map<String, Object> updateMap = new HashMap<>();
        if (!paldeck.equals(other.paldeck))
            updateMap.putAll(Map.of("number.old", paldeck, "number.new", other.paldeck));
        if (hp != other.hp) updateMap.putAll(Map.of("hp.old", hp, "hp.new", other.hp));
        if (attack != other.attack) updateMap.putAll(Map.of("attack.old", attack, "attack.new", other.attack));
        if (defense != other.defense) updateMap.putAll(Map.of("defense.old", defense, "defense.new", other.defense));
        if (own != other.own) updateMap.putAll(Map.of("own.old", own, "own.new", other.own));
        if (!elements.equals(other.elements))
            updateMap.putAll(Map.of("elements.old", elements.toString(), "elements.new", other.elements.toString()));
        if (!farmingItems.equals(other.farmingItems))
            updateMap.putAll(Map.of("farmingItems.old", farmingItems.toString(), "farmingItems.new", other.farmingItems.toString()));
        if (!workSuitabilities.equals(other.workSuitabilities))
            updateMap.putAll(Map.of("workSuitabilities.old", workSuitabilities.toString(), "workSuitabilities.new", other.workSuitabilities.toString()));
        return updateMap;
    }
}

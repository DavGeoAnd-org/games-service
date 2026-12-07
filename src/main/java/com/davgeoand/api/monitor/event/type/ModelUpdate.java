package com.davgeoand.api.monitor.event.type;

import com.influxdb.v3.client.Point;
import com.surrealdb.RecordId;
import lombok.*;

import java.util.HashMap;
import java.util.Map;

@Getter
@Setter
@ToString(callSuper = true)
@NoArgsConstructor
@AllArgsConstructor
public class ModelUpdate extends Event {
    private String game, model;
    private RecordId id;
    private Map<String, Object> updateMap = new HashMap<>();

    @Override
    public Point toPoint() {
        return Point.measurement("model.update")
                .setTag("game", game)
                .setTag("model", model)
                .setTag("id", id.toString())
                .setFields(updateMap)
                .setTimestamp(time);
    }
}

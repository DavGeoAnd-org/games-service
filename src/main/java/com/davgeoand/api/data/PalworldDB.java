package com.davgeoand.api.data;

import com.davgeoand.api.ServiceProperties;
import com.davgeoand.api.model.palworld.*;
import com.surrealdb.*;
import com.surrealdb.signin.RootCredential;
import io.opentelemetry.api.trace.SpanKind;
import io.opentelemetry.instrumentation.annotations.WithSpan;
import lombok.extern.slf4j.Slf4j;

import java.util.Iterator;
import java.util.Map;
import java.util.Optional;

@Slf4j
public class PalworldDB {
    public final Surreal driver;
    private final String SURREALDB_CONNECT = ServiceProperties.getProperty("surrealdb.connect");
    private final String SURREALDB_NAMESPACE = ServiceProperties.getProperty("surrealdb.namespace");
    private final String SURREALDB_USERNAME = ServiceProperties.getProperty("surrealdb.username");
    private final String SURREALDB_PASSWORD = ServiceProperties.getProperty("surrealdb.password");

    public PalworldDB() {
        try {
            log.info("Initializing Palworld db");
            driver = new Surreal();
            connect();
            log.debug("SurrealDB Server Version: {}", driver.version());
            log.info("Initialized Palworld db");
        } catch (Exception exception) {
            log.error("Issue initializing Palworld db", exception);
            throw new RuntimeException();
        }
    }

    @WithSpan(kind = SpanKind.CLIENT)
    private void connect() {
        log.info("Connecting to Palworld db");
        driver.connect(SURREALDB_CONNECT).useNs(SURREALDB_NAMESPACE).useDb("palworld").signin(new RootCredential(SURREALDB_USERNAME, SURREALDB_PASSWORD));
        log.info("Connected to Palworld db");
    }

    @WithSpan(kind = SpanKind.CLIENT)
    public Iterator<Pal> allPals() {
        return driver.select(Pal.class, "pals");
    }

    @WithSpan(kind = SpanKind.CLIENT)
    public Optional<Pal> pal(String id) {
        log.debug("id: {}", id);
        return driver.select(Pal.class, new RecordId("pals", id));
    }

    @WithSpan(kind = SpanKind.CLIENT)
    public void updatePal(Pal pal) {
        log.debug("pal: {}", pal);
        driver.update(Pal.class, pal.getId(), UpType.CONTENT, pal);
    }

    @WithSpan(kind = SpanKind.CLIENT)
    public Iterator<Structure> allStructures() {
        return driver.select(Structure.class, "structures");
    }

    @WithSpan(kind = SpanKind.CLIENT)
    public Structure addStructure(Structure structure) {
        log.debug("structure: {}", structure);
        return driver.create(Structure.class, structure.getId(), structure);
    }

    @WithSpan(kind = SpanKind.CLIENT)
    public Optional<Structure> structure(String id) {
        log.debug("id: {}", id);
        return driver.select(Structure.class, new RecordId("structures", id));
    }

    @WithSpan(kind = SpanKind.CLIENT)
    public void updateStructure(Structure structure) {
        log.debug("structure: {}", structure);
        driver.update(Structure.class, structure.getId(), UpType.CONTENT, structure);
    }

    @WithSpan(kind = SpanKind.CLIENT)
    public Iterator<Base> allBases() {
        return driver.select(Base.class, "bases");
    }

    @WithSpan(kind = SpanKind.CLIENT)
    public Optional<Base> base(String id) {
        log.debug("id: {}", id);
        return driver.select(Base.class, new RecordId("bases", id));
    }

    @WithSpan(kind = SpanKind.CLIENT)
    public BaseDetail baseDetail(RecordId id) {
        log.debug("id: {}", id);
        Response response = driver.query(
                """
                        SELECT *,
                        (
                            SELECT amount, out.* as structure
                            FROM $parent->base_structures
                            ORDER BY structure
                        ) AS structures
                        FROM ONLY $id;""",
                Map.of("id", id));
        return response.take(0).get(BaseDetail.class);
    }

    @WithSpan(kind = SpanKind.CLIENT)
    public Base addBase(Base base) {
        return driver.create(Base.class, base.getId(), base);
    }

    @WithSpan(kind = SpanKind.CLIENT)
    public void addBaseStructure(BaseStructure baseStructure) {
        log.debug("baseStructure: {}", baseStructure);
        driver.relate(baseStructure.getIn(), "base_structures", baseStructure.getOut(), baseStructure);
    }

    @WithSpan(kind = SpanKind.CLIENT)
    public void removeStructuresFromBase(RecordId id) {
        log.debug("id - {}", id);
        Response response = driver.query(
                "DELETE base_structures WHERE in = $id RETURN BEFORE;",
                Map.of("id", id));
        Array results = response.take(0).getArray();
        log.debug("results - {}", results);
        results.iterator(BaseStructure.class);
    }

    public void updateBase(Base base) {
        log.debug("base: {}", base);
        driver.update(Base.class, base.getId(), UpType.CONTENT, base);
    }
}

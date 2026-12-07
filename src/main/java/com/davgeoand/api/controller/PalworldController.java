package com.davgeoand.api.controller;

import com.davgeoand.api.model.palworld.BaseDetail;
import com.davgeoand.api.model.palworld.Pal;
import com.davgeoand.api.model.palworld.Structure;
import com.davgeoand.api.model.response.MessageResponse;
import com.davgeoand.api.model.response.RecordIdResponse;
import com.davgeoand.api.service.PalworldService;
import io.javalin.apibuilder.EndpointGroup;
import io.javalin.http.Context;
import io.javalin.http.HttpStatus;
import lombok.AccessLevel;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.lang3.StringUtils;
import org.jetbrains.annotations.NotNull;

import static io.javalin.apibuilder.ApiBuilder.*;

@Slf4j
@NoArgsConstructor(access = AccessLevel.PRIVATE)
public class PalworldController {
    public final static PalworldService palworldService = new PalworldService();

    public static @NotNull EndpointGroup endpoints() {
        return () -> {
            path("pals", () -> {
                get(PalworldController::allPals);
                path("{id}", () -> {
                    put(PalworldController::updatePal);
                });
            });
            path("structures", () -> {
                get(PalworldController::allStructures);
                post(PalworldController::addStructure);
                path("{id}", () -> {
                    put(PalworldController::updateStructure);
                });
            });
            path("bases", () -> {
                get(PalworldController::allBases);
                post(PalworldController::addBase);
                path("{id}", () -> {
                    get(PalworldController::base);
                    put(PalworldController::updateBase);
                });
            });
        };
    }

    private static void updateBase(@NotNull Context context) {
        log.debug("{} - {}", context.method(), context.path());
        String id = context.pathParam("id");
        log.debug("id: {}", id);
        BaseDetail baseDetail = context.bodyAsClass(BaseDetail.class);
        log.debug("baseDetail: {}", baseDetail);
        palworldService.updateBase(id, baseDetail.getBase());
        palworldService.updateBaseDetail(id, baseDetail);
        context.json(new MessageResponse("Updated Base"))
                .status(HttpStatus.OK);
    }

    private static void addBase(@NotNull Context context) {
        log.debug("{} - {}", context.method(), context.path());
        BaseDetail baseDetail = context.bodyAsClass(BaseDetail.class);
        log.debug("baseDetail: {}", baseDetail);
        context.json(new RecordIdResponse("Added Base", palworldService.addBaseDetail(baseDetail).getId()))
                .status(HttpStatus.CREATED);
    }

    private static void base(@NotNull Context context) {
        log.debug("{} - {}", context.method(), context.path());
        String id = context.pathParam("id");
        log.debug("id: {}", id);
        boolean appQueryParam = Boolean.parseBoolean(StringUtils.defaultIfBlank(context.queryParam("app"), "false"));
        log.debug("appQueryParam: {}", appQueryParam);
        context.json((appQueryParam) ? palworldService.baseApp(id) : palworldService.base(id))
                .status(HttpStatus.OK);
    }

    private static void allBases(@NotNull Context context) {
        log.debug("{} - {}", context.method(), context.path());
        context.json(palworldService.allBases())
                .status(HttpStatus.OK);
    }

    private static void updateStructure(@NotNull Context context) {
        log.debug("{} - {}", context.method(), context.path());
        String id = context.pathParam("id");
        log.debug("id: {}", id);
        Structure structure = context.bodyAsClass(Structure.class);
        log.debug("structure: {}", structure);
        palworldService.updateStructure(id, structure);
        context.json(new MessageResponse("Updated Structure"))
                .status(HttpStatus.OK);
    }

    private static void addStructure(@NotNull Context context) {
        log.debug("{} - {}", context.method(), context.path());
        Structure structure = context.bodyAsClass(Structure.class);
        log.debug("structure: {}", structure);
        context.json(new RecordIdResponse("Added Structure", palworldService.addStructure(structure).getId()))
                .status(HttpStatus.CREATED);
    }

    private static void allStructures(@NotNull Context context) {
        log.debug("{} - {}", context.method(), context.path());
        context.json(palworldService.allStructures())
                .status(HttpStatus.OK);
    }

    private static void updatePal(@NotNull Context context) {
        log.debug("{} - {}", context.method(), context.path());
        String id = context.pathParam("id");
        log.debug("id: {}", id);
        Pal pal = context.bodyAsClass(Pal.class);
        log.debug("pal: {}", pal);
        palworldService.updatePal(id, pal);
        context.json(new MessageResponse("Updated Pal"))
                .status(HttpStatus.OK);
    }

    private static void allPals(@NotNull Context context) {
        log.debug("{} - {}", context.method(), context.path());
        boolean appQueryParam = Boolean.parseBoolean(StringUtils.defaultIfBlank(context.queryParam("app"), "false"));
        log.debug("appQueryParam: {}", appQueryParam);
        context.json((appQueryParam) ? palworldService.allPalsApp() : palworldService.allPals())
                .status(HttpStatus.OK);
    }

}
package com.davgeoand.api.service;

import com.davgeoand.api.data.PalworldDB;
import com.davgeoand.api.exception.ServiceException;
import com.davgeoand.api.model.palworld.*;
import com.davgeoand.api.monitor.event.ServiceEventHandler;
import com.davgeoand.api.monitor.event.type.ModelUpdate;
import com.surrealdb.RecordId;
import lombok.NoArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.apache.commons.collections4.IteratorUtils;

import java.util.List;
import java.util.Map;

@Slf4j
@NoArgsConstructor
public class PalworldService {
    private final PalworldDB palworldDB = new PalworldDB();

    public List<Pal> allPals() {
        return IteratorUtils.toList(palworldDB.allPals());
    }

    public List<Pal> allPalsApp() {
        List<Pal> palList = allPals();
        palList.sort(Pal.paldeckCompare());
        return palList;
    }

    public void updatePal(String id, Pal pal) {
        log.debug("id: {}", id);
        log.debug("pal: {}", pal);
        if (!id.equals(pal.getId().getId().getString())) {
            throw new ServiceException.IdMismatchException("Id provided does not match Pal's id");
        }
        Pal existingPal = pal(id);
        log.debug("existingPal: {}", existingPal);
        palworldDB.updatePal(pal);
        Map<String, Object> updateMap = existingPal.updateMap(pal);
        log.debug("updateMap: {}", updateMap);
        if (!updateMap.isEmpty())
            ServiceEventHandler.addEvent(new ModelUpdate("Palworld", Pal.class.getSimpleName(), pal.getId(), updateMap));
    }

    private Pal pal(String id) {
        log.debug("id: {}", id);
        return palworldDB.pal(id).orElseThrow(() -> new ServiceException.IdNotExistException(id));
    }

    public List<Structure> allStructures() {
        return IteratorUtils.toList(palworldDB.allStructures());
    }

    public Structure addStructure(Structure structure) {
        log.debug("structure: {}", structure);
        structure.setId(new RecordId("structures", structure.getId().getId().getString().toUpperCase()));
        return palworldDB.addStructure(structure);
    }

    public void updateStructure(String id, Structure structure) {
        log.debug("id: {}", id);
        log.debug("structure: {}", structure);
        if (!id.equals(structure.getId().getId().getString())) {
            throw new ServiceException.IdMismatchException("Id provided does not match Structure's id");
        }
        Structure existingStructure = structure(id);
        log.debug("existingStructure: {}", existingStructure);
        palworldDB.updateStructure(structure);
        Map<String, Object> updateMap = existingStructure.updateMap(structure);
        log.debug("updateMap: {}", updateMap);
        if (!updateMap.isEmpty())
            ServiceEventHandler.addEvent(new ModelUpdate("Palworld", Structure.class.getSimpleName(), structure.getId(), updateMap));
    }

    private Structure structure(String id) {
        log.debug("id: {}", id);
        return palworldDB.structure(id).orElseThrow(() -> new ServiceException.IdNotExistException(id));
    }

    public List<Base> allBases() {
        return IteratorUtils.toList(palworldDB.allBases());
    }

    public Base base(String id) {
        log.debug("id: {}", id);
        return palworldDB.base(id).orElseThrow(() -> new ServiceException.IdNotExistException(id));
    }

    public BaseDetail baseApp(String id) {
        log.debug("id: {}", id);
        return baseDetail(id);
    }

    private BaseDetail baseDetail(String id) {
        log.debug("id: {}", id);
        RecordId baseId = base(id).getId();
        log.debug("baseId: {}", baseId);
        return palworldDB.baseDetail(baseId);
    }

    public Base addBaseDetail(BaseDetail baseDetail) {
        log.debug("baseDetail: {}", baseDetail);
        Base base = addBase(new Base(baseDetail.getId(), baseDetail.getWorkerCount()));
        log.debug("base: {}", base);
        baseDetail.getStructures().forEach((structureAmount) -> {
            log.debug("structureAmount: {}", structureAmount);
            RecordId structureId = structureAmount.getStructure().getId();
            log.debug("structureId: {}", structureId);
            BaseStructure baseStructure = new BaseStructure(null, base.getId(), structureId, structureAmount.getAmount());
            log.debug("baseStructure: {}", baseStructure);
            palworldDB.addBaseStructure(baseStructure);
        });
        return base;
    }

    private Base addBase(Base base) {
        log.debug("base: {}", base);
        base.setId(new RecordId("bases", base.getId().getId().getString().toUpperCase()));
        return palworldDB.addBase(base);
    }

    public void updateBaseDetail(String id, BaseDetail baseDetail) {
        log.debug("id: {}", id);
        log.debug("baseDetail: {}", baseDetail);
        if (!id.equals(baseDetail.getId().getId().getString())) {
            throw new ServiceException.IdMismatchException("Id provided does not match Base's id");
        }
        BaseDetail existingBaseDetail = baseDetail(id);
        log.debug("existingBaseDetail: {}", existingBaseDetail);
        palworldDB.removeStructuresFromBase(existingBaseDetail.getId());
        baseDetail.getStructures().forEach((structureAmount) -> {
            log.debug("structureAmount: {}", structureAmount);
            RecordId structureId = structureAmount.getStructure().getId();
            log.debug("structureId: {}", structureId);
            BaseStructure baseStructure = new BaseStructure(null, existingBaseDetail.getId(), structureId, structureAmount.getAmount());
            log.debug("baseStructure: {}", baseStructure);
            palworldDB.addBaseStructure(baseStructure);
        });
        Map<String, Object> updateMap = existingBaseDetail.updateMap(baseDetail);
        log.debug("updateMap: {}", updateMap);
        if (!updateMap.isEmpty())
            ServiceEventHandler.addEvent(new ModelUpdate("Palworld", BaseDetail.class.getSimpleName(), baseDetail.getId(), updateMap));
    }

    public void updateBase(String id, Base base) {
        log.debug("id: {}", id);
        log.debug("base: {}", base);
        if (!id.equals(base.getId().getId().getString())) {
            throw new ServiceException.IdMismatchException("Id provided does not match Base's id");
        }
        Base existingBase = base(id);
        log.debug("existingBase: {}", existingBase);
        palworldDB.updateBase(base);
        Map<String, Object> updateMap = existingBase.updateMap(base);
        log.debug("updateMap: {}", updateMap);
        if (!updateMap.isEmpty())
            ServiceEventHandler.addEvent(new ModelUpdate("Palworld", Base.class.getSimpleName(), base.getId(), updateMap));

    }
}

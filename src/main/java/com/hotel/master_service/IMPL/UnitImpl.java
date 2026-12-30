package com.hotel.master_service.IMPL;

import java.util.ArrayList;
import java.util.List;

import com.hotel.master_service.DTO.ItemSubCategoryEntityDTO;
import com.hotel.master_service.DTO.UnitDTO;
import com.hotel.master_service.Entity.ItemCategoryEntity;
import com.hotel.master_service.Entity.ItemSubCategoryEntity;
import com.hotel.master_service.Entity.UnitEntity;
import com.hotel.master_service.Repositories.ItemCategoryRepo;
import com.hotel.master_service.Repositories.ItemSubCategoryRepo;
import com.hotel.master_service.Repositories.UnitEntityRepo;
import com.hotel.master_service.Services.UnitEntityService;
import org.springframework.stereotype.Service;

@Service
public class UnitImpl implements UnitEntityService {
    private final UnitEntityRepo entityRepo;

    UnitImpl(UnitEntityRepo entityRepo) {
        this.entityRepo = entityRepo;

    }

    @Override
    public UnitDTO findById(Long Id) {
        UnitEntity item = entityRepo.findById(Id).orElse(null);

        UnitDTO dto = new UnitDTO();
        dto.setUnitId(item.getUnitId());
        dto.setUnit(item.getUnit());
        dto.setUnitCode(item.getUnitCode());
        dto.setUnitType(item.getUnitType());
        dto.setConversionFactor(item.getConversionFactor());
        return dto;
    }

    @Override
    public List<UnitDTO> getAllData() {
         List<UnitEntity> li = entityRepo.findAll();
          List<UnitDTO> list = new ArrayList<>();
         for(UnitEntity item : li){
            UnitDTO dto = new UnitDTO();
             dto.setUnitId(item.getUnitId());
        dto.setUnit(item.getUnit());
        dto.setUnitCode(item.getUnitCode());
        dto.setUnitType(item.getUnitType());
        dto.setConversionFactor(item.getConversionFactor());
            
            list.add(dto);
         }
        return list;
    }

    @Override
    public UnitDTO saveData(UnitDTO item) {
         UnitEntity entity = new UnitEntity();
            entity.setUnitId(item.getUnitId());
        entity.setUnit(item.getUnit());
        entity.setUnitCode(item.getUnitCode());
        entity.setUnitType(item.getUnitType());
        entity.setConversionFactor(item.getConversionFactor());
        entityRepo.save(entity);
        return item;
    }

}

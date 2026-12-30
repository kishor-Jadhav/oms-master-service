package com.hotel.master_service.IMPL;

import java.util.ArrayList;
import java.util.List;

import com.hotel.master_service.DTO.InventoryItemDTO;
import com.hotel.master_service.DTO.ItemCategoryDTO;
import com.hotel.master_service.DTO.ItemSubCategoryEntityDTO;
import com.hotel.master_service.Entity.InventoryItemEntity;
import com.hotel.master_service.Entity.ItemCategoryEntity;
import com.hotel.master_service.Entity.ItemSubCategoryEntity;
import com.hotel.master_service.Entity.UnitEntity;
import com.hotel.master_service.Repositories.InventoryItemRepo;
import com.hotel.master_service.Repositories.ItemSubCategoryRepo;
import com.hotel.master_service.Repositories.UnitEntityRepo;
import com.hotel.master_service.Services.InventoryItemService;
import org.springframework.stereotype.Service;

@Service
public class InventoryItemImpl implements InventoryItemService {
    private final InventoryItemRepo entityRepo;
    private final UnitEntityRepo unitRepo;
    private final ItemSubCategoryRepo subCatRepo;

    InventoryItemImpl(InventoryItemRepo entityRepo, UnitEntityRepo unitRepo, ItemSubCategoryRepo subCatRepo) {
        this.entityRepo = entityRepo;
        this.unitRepo = unitRepo;
        this.subCatRepo = subCatRepo;
    }

    @Override
    public InventoryItemDTO findById(Long Id) {
        InventoryItemEntity item = entityRepo.findById(Id).orElse(null);

        InventoryItemDTO dto = new InventoryItemDTO();
        dto.setItemId(item.getItemId());
        dto.setItemName(item.getItemName());
        dto.setItemCode(item.getItemCode());
        dto.setDescription(item.getDescription());
        dto.setMaxQuantity(item.getMaxQuantity());
        dto.setMinQuantity(item.getMinQuantity());

        ItemSubCategoryEntity subCat = subCatRepo.findById(item.getSubCategory().getSubCategoryId()).orElse(null);
        dto.setSubCategory(subCat);
        UnitEntity unit = unitRepo.findById(item.getUnit().getUnitId()).orElse(null);
        dto.setUnit(unit);
        return dto;

    }

    @Override
    public List<InventoryItemDTO> getAllData() {
        List<InventoryItemEntity> li = entityRepo.findAll();
          List<InventoryItemDTO> list = new ArrayList<>();
         for(InventoryItemEntity item : li){
            InventoryItemDTO dto = new InventoryItemDTO();
            dto.setItemId(item.getItemId());
            dto.setItemName(item.getItemName());
            dto.setItemCode(item.getItemCode());
            dto.setDescription(item.getDescription());
            dto.setMaxQuantity(item.getMaxQuantity());
            dto.setMinQuantity(item.getMinQuantity());

            ItemSubCategoryEntity subCat = subCatRepo.findById(item.getSubCategory().getSubCategoryId()).orElse(null);
            dto.setSubCategory(subCat);
            UnitEntity unit = unitRepo.findById(item.getUnit().getUnitId()).orElse(null);
            dto.setUnit(unit);
            
            list.add(dto);
         }
        return list;
    }

    @Override
    public InventoryItemDTO saveData(InventoryItemDTO dto) {
        InventoryItemEntity entity = new InventoryItemEntity();
          ItemSubCategoryEntity subCat = subCatRepo.findById(dto.getSubCategory().getSubCategoryId()).orElse(null);
            entity.setSubCategory(subCat);
            UnitEntity unit = unitRepo.findById(dto.getUnit().getUnitId()).orElse(null);
            entity.setUnit(unit);         
            entity.setItemId(dto.getItemId());
            entity.setItemName(dto.getItemName());
            entity.setItemCode(dto.getItemCode());
            entity.setDescription(dto.getDescription());
            entity.setMaxQuantity(dto.getMaxQuantity());
            entity.setMinQuantity(dto.getMinQuantity());
        entityRepo.save(entity);
        return dto;
    }

}

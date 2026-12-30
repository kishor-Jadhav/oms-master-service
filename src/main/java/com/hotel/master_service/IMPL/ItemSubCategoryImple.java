package com.hotel.master_service.IMPL;

import java.util.ArrayList;
import java.util.List;

import com.hotel.master_service.DTO.ItemCategoryDTO;
import com.hotel.master_service.DTO.ItemSubCategoryEntityDTO;
import com.hotel.master_service.Entity.ItemCategoryEntity;
import com.hotel.master_service.Entity.ItemSubCategoryEntity;
import com.hotel.master_service.Repositories.ItemCategoryRepo;
import com.hotel.master_service.Repositories.ItemSubCategoryRepo;
import com.hotel.master_service.Services.ItemSubCategoryService;
import org.springframework.stereotype.Service;

@Service
public class ItemSubCategoryImple implements ItemSubCategoryService {
 private final ItemSubCategoryRepo entityRepo ;
  private final ItemCategoryRepo catRepo ;
    ItemSubCategoryImple (ItemSubCategoryRepo entityRepo,ItemCategoryRepo catRepo ){
        this.entityRepo = entityRepo;
        this.catRepo = catRepo;
    }
    @Override
    public ItemSubCategoryEntityDTO findById(Long Id) {
          ItemSubCategoryEntity item = entityRepo.findById(Id).orElse(null);
           
         ItemSubCategoryEntityDTO dto = new ItemSubCategoryEntityDTO();
            dto.setSubCategoryId(item.getSubCategoryId());
            dto.setSubCategoryName(item.getSubCategoryName());
            dto.setClientAccountId(item.getClientAccountId());
            return  dto;
    }

    @Override
    public List<ItemSubCategoryEntityDTO> getAllData() {
        List<ItemSubCategoryEntity> li = entityRepo.findAll();
          List<ItemSubCategoryEntityDTO> list = new ArrayList<>();
         for(ItemSubCategoryEntity item : li){
            ItemSubCategoryEntityDTO dto = new ItemSubCategoryEntityDTO();
            dto.setSubCategoryId(item.getSubCategoryId());
            dto.setSubCategoryName(item.getSubCategoryName());
            dto.setClientAccountId(item.getClientAccountId());
            
            list.add(dto);
         }
        return list;
    }

    @Override
    public ItemSubCategoryEntityDTO saveData(ItemSubCategoryEntityDTO item) {
        ItemSubCategoryEntity entity = new ItemSubCategoryEntity();
          ItemCategoryEntity categoryOb = catRepo.findById(item.getCategory().getCategoryId()).orElse(null);
         
            entity.setSubCategoryId(item.getSubCategoryId());
            entity.setSubCategoryName(item.getSubCategoryName());
            entity.setClientAccountId(item.getClientAccountId());
            entity.setCategory(categoryOb);
        entityRepo.save(entity);
        return item;
    }
    
}

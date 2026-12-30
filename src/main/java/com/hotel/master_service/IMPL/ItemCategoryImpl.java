package com.hotel.master_service.IMPL;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.stereotype.Service;

import com.hotel.master_service.DTO.ItemCategoryDTO;
import com.hotel.master_service.Entity.ItemCategoryEntity;
import com.hotel.master_service.Events.ItemCategoryEvent;
import com.hotel.master_service.Producers.ItemCategoryPublisher;
import com.hotel.master_service.Repositories.ItemCategoryRepo;
import com.hotel.master_service.Services.ItemCategoryService;

import jakarta.transaction.Transactional;
@Service 
public class ItemCategoryImpl implements ItemCategoryService {
    
    private final ItemCategoryRepo itemCategoryRepo ;
    private final ItemCategoryPublisher itemCategoryPublisher;
    ItemCategoryImpl (ItemCategoryRepo itemCategoryRepo,ItemCategoryPublisher itemCategoryPublisher ){
        this.itemCategoryRepo =itemCategoryRepo;
        this.itemCategoryPublisher =itemCategoryPublisher;
    }
    @Override
    public List<ItemCategoryDTO> getAllData() {
         List<ItemCategoryEntity> li = itemCategoryRepo.findAll();
          List<ItemCategoryDTO> list = new ArrayList<>();
         for(ItemCategoryEntity item : li){
            ItemCategoryDTO dto = new ItemCategoryDTO();
            dto.setCategoryId(item.getCategoryId());
            dto.setCategoryName(item.getCategoryName());
            dto.setClientAccountId(item.getClientAccountId());
            list.add(dto);
         }
        return list;
    }

    @Override
    public ItemCategoryDTO findById(Long Id) {
        ItemCategoryEntity item = itemCategoryRepo.findById(Id).orElse(null);
           
         ItemCategoryDTO dto = new ItemCategoryDTO();
            dto.setCategoryId(item.getCategoryId());
            dto.setCategoryName(item.getCategoryName());
            dto.setClientAccountId(item.getClientAccountId());
            return  dto;
    }

    
    @Override
    public String editRecord(ItemCategoryDTO dto) {
        try{
         
        ItemCategoryEntity item = itemCategoryRepo.findById(dto.getCategoryId()).orElse(null);
           if(item != null){
            ItemCategoryEntity entity = new ItemCategoryEntity();
            entity.setCategoryId(item.getCategoryId());
            entity.setCategoryName(dto.getCategoryName());
            entity.setClientAccountId(dto.getClientAccountId());
            entity.setUpdatedDate(new Date());
            entity.setUpdatedBy("A");
             itemCategoryRepo.save(entity);
             // Kafka event
             ItemCategoryEvent event = new ItemCategoryEvent();
             event.setEventId(UUID.randomUUID().toString());
             event.setCategoryId(item.getCategoryId());
             event.setCategoryName(dto.getCategoryName());
             event.setUpdatedDate( entity.getUpdatedDate());
             event.setUpdatedBy(entity.getUpdatedBy());
             event.setCreatedDate(entity.getCreatedDate());
             event.setCreatedBy(entity.getCreatedBy()); 
             itemCategoryPublisher.publishItemCategoryEditEvent(event);
            return  "Success";
           } else {
             return  "Category Name not found";
           }
              
        } catch (Exception e){
         e.printStackTrace();
         return "error";
        }
        
    }

    @Override
    @Transactional
    public ItemCategoryDTO saveData(ItemCategoryDTO item) {
        ItemCategoryEntity entity = new ItemCategoryEntity();
        
        entity.setCategoryName(item.getCategoryName());
        entity.setClientAccountId(item.getClientAccountId());
        entity.setCreatedDate(new Date());
        entity.setUpdatedBy("B");
        itemCategoryRepo.save(entity);
        
        return item;
    }
    
}

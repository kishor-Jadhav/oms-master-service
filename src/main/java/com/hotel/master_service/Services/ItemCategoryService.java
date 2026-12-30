package com.hotel.master_service.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hotel.master_service.DTO.ItemCategoryDTO;
import com.hotel.master_service.Entity.ItemCategoryEntity;

@Service 
public interface ItemCategoryService {
    List<ItemCategoryDTO> getAllData();
    ItemCategoryDTO saveData(ItemCategoryDTO dto);
    ItemCategoryDTO findById(Long Id);
    String editRecord(ItemCategoryDTO dto);
}

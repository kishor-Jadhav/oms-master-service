package com.hotel.master_service.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hotel.master_service.DTO.ItemSubCategoryEntityDTO;
@Service 
public interface ItemSubCategoryService {
    List<ItemSubCategoryEntityDTO> getAllData();
    ItemSubCategoryEntityDTO saveData(ItemSubCategoryEntityDTO dto);
    ItemSubCategoryEntityDTO findById(Long Id);
}

package com.hotel.master_service.Services;

import java.util.List;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Service;

import com.hotel.master_service.DTO.ItemSubCategoryEntityDTO;
import com.hotel.master_service.DTO.MenuCategoryDTO;
import com.hotel.master_service.Entity.MenuCategoryEntity;

@Service 
public interface MenuCategoryService  {
    List<MenuCategoryDTO> getAllData();
    MenuCategoryDTO saveData(MenuCategoryDTO dto);
    MenuCategoryDTO findById(Long Id);
    
}  
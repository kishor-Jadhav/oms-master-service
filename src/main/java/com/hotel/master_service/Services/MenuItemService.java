package com.hotel.master_service.Services;

import com.hotel.master_service.DTO.MenuCategoryDTO;
import com.hotel.master_service.DTO.MenuItemDTO;

import java.util.List;

public interface MenuItemService {
    List<MenuItemDTO> getAllData();
    MenuItemDTO saveData(MenuItemDTO dto);
    MenuItemDTO findById(Long Id);
}

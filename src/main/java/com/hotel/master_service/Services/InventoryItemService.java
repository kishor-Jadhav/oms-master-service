package com.hotel.master_service.Services;

import java.util.List;

import com.hotel.master_service.DTO.InventoryItemDTO;
import com.hotel.master_service.DTO.ItemCategoryDTO;
import org.springframework.stereotype.Service;

@Service
public interface InventoryItemService {
    List<InventoryItemDTO> getAllData();
    InventoryItemDTO saveData(InventoryItemDTO dto);
    InventoryItemDTO findById(Long Id);
}

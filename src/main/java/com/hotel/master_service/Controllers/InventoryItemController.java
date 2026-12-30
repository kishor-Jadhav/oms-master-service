package com.hotel.master_service.Controllers;

import com.hotel.master_service.DTO.InventoryItemDTO;
import com.hotel.master_service.DTO.ItemSubCategoryEntityDTO;
import com.hotel.master_service.Services.InventoryItemService;
import com.hotel.master_service.Services.ItemSubCategoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v3/master/inventory-item")
public class InventoryItemController {
    private static final Logger log = LoggerFactory.getLogger(UnitMasterController.class);
    @Autowired
    InventoryItemService entityService;
    @GetMapping("/getAll")
    public List<InventoryItemDTO> getAll() {
        return  entityService.getAllData();
    }

    @GetMapping("/getitem")
    public InventoryItemDTO getUnit(@RequestParam Long Id) {
        log.info("Id:-" +String.valueOf(Id));
        return  entityService.findById(Id);
    }

    @PostMapping("/save")
    public InventoryItemDTO save(@RequestBody InventoryItemDTO data) {
        log.info(String.valueOf(data));
        return  entityService.saveData(data);
    }
}

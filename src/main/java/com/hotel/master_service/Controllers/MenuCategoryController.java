package com.hotel.master_service.Controllers;

import com.hotel.master_service.DTO.InventoryItemDTO;
import com.hotel.master_service.DTO.MenuCategoryDTO;
import com.hotel.master_service.Services.InventoryItemService;
import com.hotel.master_service.Services.MenuCategoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v3/master/menu-category")
public class MenuCategoryController {
    private static final Logger log = LoggerFactory.getLogger(UnitMasterController.class);
    @Autowired
    MenuCategoryService entityService;
    @GetMapping("/getAll")
    public List<MenuCategoryDTO> getAll() {
        return  entityService.getAllData();
    }

    @GetMapping("/getmenucategory")
    public MenuCategoryDTO getUnit(@RequestParam Long Id) {
        log.info("Id:-" +String.valueOf(Id));
        return  entityService.findById(Id);
    }

    @PostMapping("/save")
    public MenuCategoryDTO save(@RequestBody MenuCategoryDTO data) {
        log.info(String.valueOf(data));
        return  entityService.saveData(data);
    }
}

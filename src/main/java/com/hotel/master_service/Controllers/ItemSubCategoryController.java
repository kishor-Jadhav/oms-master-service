package com.hotel.master_service.Controllers;

import com.hotel.master_service.DTO.ItemCategoryDTO;
import com.hotel.master_service.DTO.ItemSubCategoryEntityDTO;
import com.hotel.master_service.Services.ItemCategoryService;
import com.hotel.master_service.Services.ItemSubCategoryService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v3/master/item-sub-category")
public class ItemSubCategoryController {
    private static final Logger log = LoggerFactory.getLogger(UnitMasterController.class);
    @Autowired
    ItemSubCategoryService entityService;
    @GetMapping("/getAll")
    public List<ItemSubCategoryEntityDTO> getAll() {
        return  entityService.getAllData();
    }

    @GetMapping("/getsubcategory")
    public ItemSubCategoryEntityDTO getUnit(@RequestParam Long Id) {
        log.info("Id:-" +String.valueOf(Id));
        return  entityService.findById(Id);
    }

    @PostMapping("/save")
    public ItemSubCategoryEntityDTO save(@RequestBody ItemSubCategoryEntityDTO data) {
        log.info(String.valueOf(data));
        return  entityService.saveData(data);
    }
}

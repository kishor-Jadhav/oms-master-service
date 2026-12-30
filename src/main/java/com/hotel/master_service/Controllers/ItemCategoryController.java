package com.hotel.master_service.Controllers;

import com.hotel.master_service.DTO.ItemCategoryDTO;
import com.hotel.master_service.DTO.UnitDTO;
import com.hotel.master_service.Services.ItemCategoryService;
import com.hotel.master_service.Services.UnitEntityService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v3/master/item-category")
public class ItemCategoryController {
    private static final Logger log = LoggerFactory.getLogger(UnitMasterController.class);
    @Autowired
    ItemCategoryService entityService;
    @GetMapping("/getAll")
    public List<ItemCategoryDTO> getAll() {
        return  entityService.getAllData();
    }

    @GetMapping("/getcategory")
    public ItemCategoryDTO getUnit(@RequestParam Long Id) {
        log.info("Id:-" +String.valueOf(Id));
        return  entityService.findById(Id);
    }

    @PostMapping("/save")
    public ItemCategoryDTO save(@RequestBody ItemCategoryDTO data) {
        log.info(String.valueOf(data));
        return  entityService.saveData(data);
    }

     @PostMapping("/edit")
    public ResponseEntity<?> edit(@RequestBody ItemCategoryDTO data) {
        log.info(String.valueOf(data));
        String msg =  entityService.editRecord(data);
        if(msg == "Success"){
         return ResponseEntity.ok(msg);
        } else {
           return ResponseEntity.status(HttpStatus.NOT_FOUND)
                .body("Item category not found with Name: " + data.getCategoryName());
        }
        
    }
}

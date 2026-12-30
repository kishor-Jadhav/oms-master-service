package com.hotel.master_service.Controllers;

import com.hotel.master_service.DTO.UnitDTO;
import com.hotel.master_service.Services.UnitEntityService;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/v3/master/unit")
public class UnitMasterController {
    private static final Logger log = LoggerFactory.getLogger(UnitMasterController.class);
    @Autowired
    UnitEntityService entityService;
    @GetMapping("/getAll")
    public List<UnitDTO> getAll() {
        return  entityService.getAllData();
    }

    @GetMapping("/getunit")
    public UnitDTO getUnit(@RequestParam Long Id) {
        log.info("Id:-" +String.valueOf(Id));
        return  entityService.findById(Id);
    }

    @PostMapping("/save")
    public UnitDTO save(@RequestBody UnitDTO data) {
        log.info(String.valueOf(data));
        return  entityService.saveData(data);
    }
}

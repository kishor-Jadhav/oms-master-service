package com.hotel.master_service.Services;

import java.util.List;

import org.springframework.stereotype.Service;

import com.hotel.master_service.DTO.UnitDTO;
@Service 
public interface UnitEntityService {
     List<UnitDTO> getAllData();
    UnitDTO saveData(UnitDTO item);
    UnitDTO findById(Long Id);
}

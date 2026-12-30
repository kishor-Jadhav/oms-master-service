package com.hotel.master_service.Services;

import com.hotel.master_service.DTO.TableMasterDTO;
import com.hotel.master_service.DTO.UnitDTO;
import org.springframework.stereotype.Service;

import java.util.List;
@Service
public interface TableMasterService {
    List<TableMasterDTO> getAllData();
    TableMasterDTO saveData(TableMasterDTO item);
    TableMasterDTO findById(Long Id);
}

package com.hotel.master_service.IMPL;

import com.hotel.master_service.DTO.ItemCategoryDTO;
import com.hotel.master_service.DTO.TableMasterDTO;
import com.hotel.master_service.Entity.ItemCategoryEntity;
import com.hotel.master_service.Entity.TableMasterEntity;
import com.hotel.master_service.Repositories.TableMasterRepo;
import com.hotel.master_service.Services.TableMasterService;
import org.springframework.beans.factory.annotation.Autowired;

import java.util.ArrayList;
import java.util.List;

public class TableMasterImpl implements TableMasterService {
    @Autowired
    TableMasterRepo entityRepo;
    @Override
    public List<TableMasterDTO> getAllData() {
        List<TableMasterEntity> li = entityRepo.findAll();
        List<TableMasterDTO> list = new ArrayList<>();
        for(TableMasterEntity item : li){
            TableMasterDTO dto = new TableMasterDTO();
            dto.setTableName(item.getTableName());
            dto.setTableCode(item.getTableCode());
            dto.setStatus(item.getStatus());
            list.add(dto);
        }
        return list;
    }

    @Override
    public TableMasterDTO saveData(TableMasterDTO item) {
        TableMasterEntity entity = new TableMasterEntity();
        entity.setTableName(item.getTableName());
        entity.setTableCode(item.getTableCode());
        entity.setStatus(item.getStatus());
        entityRepo.save(entity);
        return item;
    }

    @Override
    public TableMasterDTO findById(Long Id) {
        TableMasterEntity item = entityRepo.findById(Id).orElse(null);

        TableMasterDTO dto = new TableMasterDTO();
        dto.setTableName(item.getTableName());
        dto.setTableCode(item.getTableCode());
        dto.setStatus(item.getStatus());
        return  dto;
    }
}

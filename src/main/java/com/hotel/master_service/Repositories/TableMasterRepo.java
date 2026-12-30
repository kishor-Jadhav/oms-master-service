package com.hotel.master_service.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotel.master_service.Entity.TableMasterEntity;

public interface TableMasterRepo extends JpaRepository<TableMasterEntity,Long> {
    
}

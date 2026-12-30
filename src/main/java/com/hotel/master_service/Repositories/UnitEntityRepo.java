package com.hotel.master_service.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotel.master_service.Entity.UnitEntity;

public interface UnitEntityRepo extends  JpaRepository<UnitEntity,Long>{
    
}

package com.hotel.master_service.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotel.master_service.Entity.InventoryItemEntity;

public interface InventoryItemRepo extends JpaRepository<InventoryItemEntity,Long>{

    
}  

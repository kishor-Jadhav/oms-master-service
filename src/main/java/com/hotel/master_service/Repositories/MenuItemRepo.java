package com.hotel.master_service.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotel.master_service.Entity.MenuItemEntity;

public interface MenuItemRepo extends JpaRepository<MenuItemEntity,Long>{
    
}

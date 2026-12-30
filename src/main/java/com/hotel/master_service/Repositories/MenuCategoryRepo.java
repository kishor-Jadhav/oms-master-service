package com.hotel.master_service.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotel.master_service.Entity.MenuCategoryEntity;

public interface MenuCategoryRepo extends JpaRepository< MenuCategoryEntity,Long> {
    
}

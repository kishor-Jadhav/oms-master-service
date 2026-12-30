package com.hotel.master_service.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;

import com.hotel.master_service.Entity.ItemCategoryEntity;

public interface ItemCategoryRepo extends JpaRepository<ItemCategoryEntity,Long>{

    ItemCategoryEntity findByCategoryName(String categoryName);
}  

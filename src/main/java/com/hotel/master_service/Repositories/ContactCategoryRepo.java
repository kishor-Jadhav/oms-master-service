package com.hotel.master_service.Repositories;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.hotel.master_service.Entity.ContactCategoryEntity;

 
public interface ContactCategoryRepo extends JpaRepository<ContactCategoryEntity,Long> {

    
}  

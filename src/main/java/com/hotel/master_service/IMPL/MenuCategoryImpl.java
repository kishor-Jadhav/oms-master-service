package com.hotel.master_service.IMPL;

import java.util.ArrayList;
import java.util.List;

import org.springframework.stereotype.Service;

import com.hotel.master_service.DTO.ItemSubCategoryEntityDTO;
import com.hotel.master_service.DTO.MenuCategoryDTO;
import com.hotel.master_service.Entity.ItemCategoryEntity;
import com.hotel.master_service.Entity.ItemSubCategoryEntity;
import com.hotel.master_service.Entity.MenuCategoryEntity;
import com.hotel.master_service.Repositories.MenuCategoryRepo;
import com.hotel.master_service.Services.MenuCategoryService;

@Service
public class MenuCategoryImpl implements MenuCategoryService {
    private final MenuCategoryRepo entityRepo;

    MenuCategoryImpl(MenuCategoryRepo entityRepo) {
        this.entityRepo = entityRepo;
    }

    @Override
    public MenuCategoryDTO findById(Long Id) {
        MenuCategoryEntity item = entityRepo.findById(Id).orElse(null);
        MenuCategoryDTO dto = new MenuCategoryDTO();
        dto.setMenucategoryId(item.getMenucategoryId());
        dto.setMenuCategoryName(item.getMenuCategoryName());
        dto.setMenuCategoryCode(item.getMenuCategoryCode());
        dto.setStatus(item.getStatus());
        dto.setClientAccountId(item.getClientAccountId());
        return dto;
    }

    @Override
    public List<MenuCategoryDTO> getAllData() {
        List<MenuCategoryEntity> li = entityRepo.findAll();
        List<MenuCategoryDTO> list = new ArrayList<>();
        for (MenuCategoryEntity item : li) {
            MenuCategoryDTO dto = new MenuCategoryDTO();
            dto.setMenucategoryId(item.getMenucategoryId());
            dto.setMenuCategoryName(item.getMenuCategoryName());
            dto.setMenuCategoryCode(item.getMenuCategoryCode());
            dto.setStatus(item.getStatus());
            dto.setClientAccountId(item.getClientAccountId());

            list.add(dto);
        }
        return list;
    }

    @Override
    public MenuCategoryDTO saveData(MenuCategoryDTO item) {
        MenuCategoryEntity entity = new MenuCategoryEntity();
        entity.setMenucategoryId(item.getMenucategoryId());
        entity.setMenuCategoryName(item.getMenuCategoryName());
        entity.setMenuCategoryCode(item.getMenuCategoryCode());
        entity.setStatus(item.getStatus());
        entity.setClientAccountId(item.getClientAccountId());

        entityRepo.save(entity);
        return item;
    }

}

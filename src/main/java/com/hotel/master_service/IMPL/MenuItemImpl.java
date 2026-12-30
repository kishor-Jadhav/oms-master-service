package com.hotel.master_service.IMPL;

import com.hotel.master_service.DTO.InventoryItemDTO;
import com.hotel.master_service.DTO.MenuCategoryDTO;
import com.hotel.master_service.DTO.MenuItemDTO;
import com.hotel.master_service.Entity.*;
import com.hotel.master_service.Repositories.MenuCategoryRepo;
import com.hotel.master_service.Repositories.MenuItemRepo;
import com.hotel.master_service.Services.MenuItemService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.awt.*;
import java.util.ArrayList;
import java.util.List;

@Service
public class MenuItemImpl implements MenuItemService {
    @Autowired
    MenuItemRepo entityRepo;

    @Autowired
    MenuCategoryRepo menuCatRepo;

    @Override
    public List<MenuItemDTO> getAllData() {
        List<MenuItemEntity> li = entityRepo.findAll();
        List<MenuItemDTO> list = new ArrayList<>();
        for(MenuItemEntity item : li){
            MenuItemDTO dto = new MenuItemDTO();
            dto.setMenuId(item.getMenuId());
            dto.setMenuName(item.getMenuName());
            dto.setMenuCode(item.getMenuCode());
            dto.setDesc(item.getDescription());
            dto.setImgUrl(item.getImgUrl());
            dto.setBasePrice(item.getBasePrice());
            dto.setDeliveryPrice(item.getDeliveryPrice());
            dto.setIsAvailble(item.getIsAvailble());
            dto.setIsVegan(item.getIsVegan());
            dto.setIsVegitarian(item.getIsVegitarian());
            dto.setStatus(item.getStatus());
            dto.setRoomServicePrice(item.getRoomServicePrice());
            dto.setTakeawayPrice(item.getTakeawayPrice());

            MenuCategoryEntity menuCat = menuCatRepo.findById(item.getMenuCategoryDetails().getMenucategoryId()).orElse(null);
            MenuCategoryDTO menuCatDTO = new MenuCategoryDTO();
            menuCatDTO.setMenuCategoryName(menuCat.getMenuCategoryName());

            dto.setMenuCategoryDetails(menuCatDTO);


            list.add(dto);
        }
        return list;
    }

    @Override
    public MenuItemDTO saveData(MenuItemDTO item) {
        MenuItemEntity entity = new MenuItemEntity();
        MenuCategoryEntity subCat = menuCatRepo.findById(item.getMenuCategoryDetails().getMenucategoryId()).orElse(null);
        entity.setMenuCategoryDetails(subCat);



        entity.setMenuId(item.getMenuId());
        entity.setMenuName(item.getMenuName());
        entity.setMenuCode(item.getMenuCode());
        entity.setDescription(item.getDesc());
        entity.setImgUrl(item.getImgUrl());
        entity.setBasePrice(item.getBasePrice());
        entity.setDeliveryPrice(item.getDeliveryPrice());
        entity.setIsAvailble(item.getIsAvailble());
        entity.setIsVegan(item.getIsVegan());
        entity.setIsVegitarian(item.getIsVegitarian());
        entity.setStatus(item.getStatus());
        entity.setRoomServicePrice(item.getRoomServicePrice());
        entity.setTakeawayPrice(item.getTakeawayPrice());
        entityRepo.save(entity);
        return item;
    }

    @Override
    public MenuItemDTO findById(Long Id) {
        MenuItemEntity item = entityRepo.findById(Id).orElse(null);

        MenuItemDTO dto = new MenuItemDTO();

        dto.setMenuId(item.getMenuId());
        dto.setMenuName(item.getMenuName());
        dto.setMenuCode(item.getMenuCode());
        dto.setDesc(item.getDescription());
        dto.setImgUrl(item.getImgUrl());
        dto.setBasePrice(item.getBasePrice());
        dto.setDeliveryPrice(item.getDeliveryPrice());
        dto.setIsAvailble(item.getIsAvailble());
        dto.setIsVegan(item.getIsVegan());
        dto.setIsVegitarian(item.getIsVegitarian());
        dto.setStatus(item.getStatus());
        dto.setRoomServicePrice(item.getRoomServicePrice());
        dto.setTakeawayPrice(item.getTakeawayPrice());

        MenuCategoryEntity menuCat = menuCatRepo.findById(item.getMenuCategoryDetails().getMenucategoryId()).orElse(null);
        MenuCategoryDTO menuCatDTO = new MenuCategoryDTO();
        menuCatDTO.setMenuCategoryName(menuCat.getMenuCategoryName());

        dto.setMenuCategoryDetails(menuCatDTO);
        return dto;
    }
}

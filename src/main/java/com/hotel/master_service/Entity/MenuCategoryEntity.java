package com.hotel.master_service.Entity;

import java.util.List;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "menu_category")
public class MenuCategoryEntity extends RecordStatusEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long menucategoryId;
    @Column(name = "menu_category_name")
    String menuCategoryName;
    String imgUrl;
    String menuCategoryCode;
    String status;
    String description;

    @OneToMany(mappedBy = "menuCategoryDetails") 
    List<MenuItemEntity> menuItems;

    private Long clientAccountId;

}

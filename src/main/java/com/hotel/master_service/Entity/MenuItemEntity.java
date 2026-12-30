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
@Table(name = "menu_item_master")
public class MenuItemEntity extends RecordStatusEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long menuId;
    String menuName;
    String menuCode;
    String description;
    @ManyToOne()
    @JoinColumn(name = "menu_category_id")
    MenuCategoryEntity menuCategoryDetails;
    Double basePrice;
    Double deliveryPrice;
    Double takeawayPrice;
    Double roomServicePrice;
    String imgUrl;
    Integer preparationTime;
    Boolean isVegitarian;
    Boolean isVegan;
    Boolean isAvailble;
    String status;
    private Long clientAccountId;
}

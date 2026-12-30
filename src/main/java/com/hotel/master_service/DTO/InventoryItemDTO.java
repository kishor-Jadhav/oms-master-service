package com.hotel.master_service.DTO;

import com.hotel.master_service.Entity.ItemSubCategoryEntity;
import com.hotel.master_service.Entity.UnitEntity;

 
import lombok.*;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class InventoryItemDTO {
    Long itemId;
    String itemName;
    String itemCode;
    String description;
    Double maxQuantity;
    Double minQuantity;
    UnitEntity unit;
    ItemSubCategoryEntity subCategory;

    Long clientAccountId;
}

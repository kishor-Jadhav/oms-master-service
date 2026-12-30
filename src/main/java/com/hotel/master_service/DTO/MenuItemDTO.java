package com.hotel.master_service.DTO;
 
import lombok.*;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class MenuItemDTO {
    Long menuId;
    String menuName;
    String menuCode;
    String desc;    
    MenuCategoryDTO menuCategoryDetails;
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

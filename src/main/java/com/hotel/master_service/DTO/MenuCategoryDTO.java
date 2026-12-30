package com.hotel.master_service.DTO;
import com.hotel.master_service.Entity.MenuItemEntity;

 
import lombok.*;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class MenuCategoryDTO {
     Long menucategoryId;
   
    String menuCategoryName;
    String imgUrl;
    String menuCategoryCode;
    String status;
    String desc;

     


    private Long clientAccountId;
}

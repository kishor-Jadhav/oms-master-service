package com.hotel.master_service.DTO;
 
import lombok.*;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ItemSubCategoryEntityDTO {
    Long subCategoryId;
     String subCategoryName;
    ItemCategoryDTO category;
    Long clientAccountId;
}

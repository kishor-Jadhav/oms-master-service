package com.hotel.master_service.DTO;
import java.util.List;

 
import lombok.*;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ItemCategoryDTO {
     Long categoryId;
    
     String categoryName;

      Long clientAccountId;
}

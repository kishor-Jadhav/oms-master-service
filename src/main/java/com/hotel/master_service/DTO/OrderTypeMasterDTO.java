package com.hotel.master_service.DTO;
import lombok.*;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class OrderTypeMasterDTO {
     Long orderTypeId; 
    String orderType;  
   private Long clientAccountId;
}

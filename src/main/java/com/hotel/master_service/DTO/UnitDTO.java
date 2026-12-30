package com.hotel.master_service.DTO;

import java.util.List;

 import lombok.*;
@NoArgsConstructor
@AllArgsConstructor
@Data
 

public class UnitDTO {
      Long unitId;
   
    String unit;
    String unitCode;
    String unitType;
    String conversionFactor;
    private Long clientAccountId;
}

package com.hotel.master_service.DTO;
 
import java.sql.Date;

import lombok.*;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ItemTaxDTO {
      Long taxId;
    String taxName;
    String taxCode;
    Double taxPercentage;
    String taxType;
    Date effectiveFrom;
    Date effectiveTo;
    String status;
    private Long clientAccountId;
}

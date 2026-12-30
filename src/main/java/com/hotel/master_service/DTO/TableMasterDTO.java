package com.hotel.master_service.DTO;
import lombok.*;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class TableMasterDTO {
     Long tableId;
    String tableName;
    String tableCode;
    String sectionCode;
    String sectionNo;
    String floorNumber;
    Integer capacity;
    String status;
    private Long clientAccountId;
}

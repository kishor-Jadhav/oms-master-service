package com.hotel.master_service.DTO;

import lombok.*;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ContactMasterDTO {
     Long contactId;     
    String contactName;
    String contactCode;
    String contactNo;
    String emailId;
    String address;
    ContactCategoryDTO category;
    private Long clientAccountId;
}

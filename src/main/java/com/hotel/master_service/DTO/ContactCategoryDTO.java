package com.hotel.master_service.DTO;

import java.util.List;
 

import lombok.AllArgsConstructor;
import lombok.Data;
 
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Data
//@EqualsAndHashCode(callSuper = true)
public class ContactCategoryDTO   {
     Long contactCategoryId;
     String contactCategory;
     List<ContactMasterDTO> contactDetails;
     private Long clientAccountId;
}

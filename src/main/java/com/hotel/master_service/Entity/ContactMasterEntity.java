package com.hotel.master_service.Entity;
import java.util.List;

import jakarta.persistence.*;
import jakarta.validation.Valid;
import lombok.*;
@Getter 
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "contact_master")
public class ContactMasterEntity extends RecordStatusEntity{
    @Id 
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    Long contactId;     
    String contactName;
    String contactCode;
    String contactNo;
    String emailId;
    String address;
    @ManyToOne (fetch=FetchType.LAZY)
    @JoinColumn(name = "contact_category_id")
    ContactCategoryEntity category;
    private Long clientAccountId;
}

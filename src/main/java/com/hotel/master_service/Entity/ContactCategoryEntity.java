package com.hotel.master_service.Entity;
import java.util.List;

import jakarta.persistence.*; 
import lombok.*;
@Getter 
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "contact_category")
public class ContactCategoryEntity extends RecordStatusEntity{
    @Id 
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    Long contactCategoryId;
    String contactCategory;
    @OneToMany(mappedBy = "category")
    List<ContactMasterEntity> contactDetails;
    private Long clientAccountId;
}

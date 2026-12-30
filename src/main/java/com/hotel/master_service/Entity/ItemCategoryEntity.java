package com.hotel.master_service.Entity;
import java.util.List;

import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*; 
import lombok.*;
@Getter 
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "item_category")
public class ItemCategoryEntity extends RecordStatusEntity {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long categoryId;

    @Column(name = "category_name")  
     String categoryName;

     @OneToMany(mappedBy = "category", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<ItemSubCategoryEntity> itemSubCategoryDetails;

     private Long clientAccountId;

}

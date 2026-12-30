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
@Table(name = "item_sub_category")
public  class ItemSubCategoryEntity extends RecordStatusEntity{
@Id 
@GeneratedValue(strategy = GenerationType.IDENTITY)
Long subCategoryId;
String subCategoryName;

    @ManyToOne (fetch=FetchType.LAZY)
    @JoinColumn(name = "category_id")
    ItemCategoryEntity category;

    @OneToMany(mappedBy = "subCategory", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    private List<InventoryItemEntity> InventoryItemDetails;

    private Long clientAccountId;


}
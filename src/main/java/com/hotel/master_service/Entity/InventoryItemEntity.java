package com.hotel.master_service.Entity;

import io.swagger.v3.core.util.ValidatorProcessor.MODE;
import jakarta.persistence.*; 
import lombok.*;

@Entity 
@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Table(name = "inventory_item")
public class InventoryItemEntity extends RecordStatusEntity {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long itemId;    
    @Column(name = "item_name")
    String itemName;
    @Column(name = "item_code")
    String itemCode;
    @Column(name = "item_desc")
    String description;
    @Column(name = "max_qnt")
    Double maxQuantity;
    @Column(name = "min_qnt")
    Double minQuantity;
    @ManyToOne (fetch=FetchType.LAZY)
    @JoinColumn(name = "unit_id")
    UnitEntity unit;
   
 
    @ManyToOne (fetch=FetchType.LAZY)
    @JoinColumn(name = "sub_category_id")
    ItemSubCategoryEntity subCategory;

     private Long clientAccountId;


    
}

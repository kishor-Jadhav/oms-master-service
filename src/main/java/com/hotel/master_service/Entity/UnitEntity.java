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
@Table(name = "unit_master")
public class UnitEntity extends RecordStatusEntity {
    @Id 
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    Long unitId;
    @Column(name = "unit")
    String unit;
    String unitCode;
    String unitType;
    String conversionFactor;
    @OneToMany(mappedBy = "unit", cascade = CascadeType.ALL, fetch = FetchType.LAZY)
    List<InventoryItemEntity> itemDetails;
    private Long clientAccountId;
}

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
@Table(name = "table_master")
public class TableMasterEntity extends  RecordStatusEntity{
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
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

package com.hotel.master_service.Entity;
import java.util.List;
import java.sql.Date;
import java.util.HashSet;
import java.util.Set;

import jakarta.persistence.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Entity
@Table(name = "item_tax")
public class ItemTaxEntity extends RecordStatusEntity{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    Long taxId;
    String taxName;
    String taxCode;
    Double taxPercentage;
    String taxType;
    Date effectiveFrom;
    Date effectiveTo;
    String status;
    private Long clientAccountId;

}

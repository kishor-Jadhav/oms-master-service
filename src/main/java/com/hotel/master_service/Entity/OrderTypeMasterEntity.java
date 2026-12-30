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
@Table(name = "order_type_master")
public class OrderTypeMasterEntity extends RecordStatusEntity{
    @Id 
    @GeneratedValue(strategy =  GenerationType.IDENTITY)
    Long orderTypeId; 
    String orderType;  
   private Long clientAccountId;
}
package com.hotel.master_service.Events;
import com.hotel.master_service.Entity.RecordStatusEntity;

import lombok.*;
@NoArgsConstructor
@AllArgsConstructor
@Data
public class ItemCategoryEvent extends RecordStatusEntity  {
    String eventId;

    Long categoryId;
    
    String categoryName;

    Long clientAccountId;
}

package com.hotel.master_service.Producers;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.hotel.master_service.Events.ItemCategoryEvent;

@Service
public class ItemCategoryPublisher {
    private final Logger logger = LoggerFactory.getLogger(ItemCategoryPublisher.class);
    private final KafkaTemplate<String,Object> kafkaTemp;
    private final String Topic ="audit-itemCategory-record";
   
    public ItemCategoryPublisher(KafkaTemplate<String, Object> kafkaTemp) {
        this.kafkaTemp = kafkaTemp;
    }
    
    public void publishItemCategoryEditEvent(ItemCategoryEvent itemCatEvent){
        this.kafkaTemp.send(Topic,itemCatEvent);
        logger.info("Edit item category " + itemCatEvent);
    }
}

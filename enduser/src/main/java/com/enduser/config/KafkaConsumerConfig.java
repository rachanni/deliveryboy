package com.enduser.config;


import com.enduser.constants.ConsumerConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.annotation.KafkaListener;

@Configuration
public class KafkaConsumerConfig {

//    private Logger logger = LoggerFactory.getLogger(KafkaConsumerConfig.class);

    @KafkaListener(topics = ConsumerConstants.LOCATION_UPDATE_TOPIC, groupId = ConsumerConstants.GROUP_ID)
    public void consumeUpdatedLocation(String updatedLocation) {


        System.out.println(updatedLocation); // event will be printed on console

    }
}

package com.deliveryboy.service;

import com.deliveryboy.constants.KafkaConstants;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

//import java.util.logging.Logger;


@Service
public class KafkaProducerService {

    private KafkaTemplate<String, String> kafkaTemplate;

    private Logger logger = LoggerFactory.getLogger(KafkaProducerService.class);

    public KafkaProducerService(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public boolean updateLocation(String location){

        kafkaTemplate.send(KafkaConstants.LOCATION_TOPIC_NAME, location);
        logger.info("event produced");
        return true;
    }


}

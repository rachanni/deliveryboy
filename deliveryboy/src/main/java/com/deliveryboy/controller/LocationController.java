package com.deliveryboy.controller;

import com.deliveryboy.service.KafkaProducerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/location") // defining end point
public class LocationController {


    private KafkaProducerService kafkaProducerService;

    public LocationController(KafkaProducerService kafkaProducerService) {
        this.kafkaProducerService = kafkaProducerService;
    }

//    defining controller method

//    @PostMapping("/update")
//    public ResponseEntity<?> updateLocation(){
//
//        kafkaService.updateLocation("(" + Math.random() * 100 + "," + Math.random() * 100 + ")");
//        return new ResponseEntity<>(Map.of("message", "Location updated") , HttpStatus.OK);
//
//    }


//    producing 100000 event to the broker

    @PostMapping("/update")
    public ResponseEntity<?> updateLocation(){


        for(int i = 0; i < 100000 ; i++ ) {

            kafkaProducerService.updateLocation("(" + Math.random() * 100 + "," + Math.random() * 100 + ")");

        }
        return new ResponseEntity<>(Map.of("message", "Location updated") , HttpStatus.OK);

    }
}

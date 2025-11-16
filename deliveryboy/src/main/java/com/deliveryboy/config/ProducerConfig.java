package com.deliveryboy.config;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;


// Annotate this class with Configuration because it is Configuration class
@Configuration
public class ProducerConfig {


//    create a new topic
    @Bean
    public NewTopic topic(){

        return TopicBuilder
                .name("location-update-topic")
//                .partitions()  // customise partition
//                .replicas()    // pass number of replicas
                .build();
    }
}

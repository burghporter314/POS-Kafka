package com.porter.hisingestion.producer;

import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

@Service
public class MessageProducer {
    private final KafkaTemplate<String, String> kafkaTemplate;

    public MessageProducer(KafkaTemplate<String, String> kafkaTemplate) {
        this.kafkaTemplate = kafkaTemplate;
    }

    public void send(String key, String value) {
        kafkaTemplate.send("demo-topic", key, value)
                .whenComplete((result, ex) -> {
                    if(ex != null) {
                        System.err.println("Send failed: " + ex.getMessage());
                    } else {
                        var meta = result.getRecordMetadata();
                        System.out.printf("Sent to partition %d, offset %d%n",
                                meta.partition(), meta.offset());
                    }
                });
    }
}

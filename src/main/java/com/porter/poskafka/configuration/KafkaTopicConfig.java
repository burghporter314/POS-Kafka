package com.porter.poskafka.configuration;

import org.apache.kafka.clients.admin.NewTopic;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.kafka.config.TopicBuilder;

@Configuration
public class KafkaTopicConfig {

    /**
     *
     * Regimentation of POS System to topics
     *
     */

    /*
    Create a topic for each session event:
    Delete, Edit, Create - Allow for the partitions to only contain via
    hashing to guarantee accurate processing
     */

    @Bean
    public NewTopic sessionEvents() {
        return TopicBuilder.name("pos.session.events")
                .partitions(1)
                .replicas(1)
                .build();
    }

    /*
    Events such as logging in, logging out, manager override
     */
    @Bean
    public NewTopic systemEvents() {
        return TopicBuilder.name("pos.system.events")
                .partitions(1)
                .replicas(1)
                .build();
    }

    /*
    Changes to product data such as name, price, etc
     */
    @Bean
    public NewTopic productEvents() {
        return TopicBuilder.name("pos.product.events")
                .partitions(1)
                .replicas(1)
                .build();
    }

    /*
    Payment success, payment failure, payment refunded, payment date
     */
    @Bean
    public NewTopic paymentEvents() {
        return TopicBuilder.name("pos.payment.events")
                .partitions(1)
                .replicas(1)
                .build();
    }

    /*
    Errors during processing made for a dead letter queue for later processing.
    These errors can be human and system errors.
    */
    @Bean
    public NewTopic errorEvents() {
        return TopicBuilder.name("pos.error.events")
                .partitions(1)
                .replicas(1)
                .build();
    }
}
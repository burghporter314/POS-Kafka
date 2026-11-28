package com.porter.poskafka.runner;

import com.porter.poskafka.producer.MessageProducer;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class StartupSender implements CommandLineRunner{
    private final MessageProducer producer;

    public StartupSender(MessageProducer producer) {
        this.producer = producer;
    }

    @Override
    public void run(String... args) {
        for (int i = 0; i < 5; i++) {
            producer.send("key-" + i, "hello " + i);
        }
    }
}

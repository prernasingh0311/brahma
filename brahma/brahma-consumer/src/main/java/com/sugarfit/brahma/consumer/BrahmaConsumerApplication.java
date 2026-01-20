package com.sugarfit.brahma.consumer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.kafka.annotation.EnableKafka;

@SpringBootApplication(scanBasePackages = "com.sugarfit.brahma")
@EntityScan(basePackages = "com.sugarfit.brahma.common.model.entity")
@EnableJpaRepositories(basePackages = "com.sugarfit.brahma.common.repository")
@EnableKafka
public class BrahmaConsumerApplication {

    public static void main(String[] args) {
        SpringApplication.run(BrahmaConsumerApplication.class, args);
    }
}

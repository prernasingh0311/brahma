package com.sugarfit.brahma.scheduler;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication(scanBasePackages = "com.sugarfit.brahma")
@EntityScan(basePackages = "com.sugarfit.brahma.common.model.entity")
@EnableJpaRepositories(basePackages = "com.sugarfit.brahma.common.repository")
@EnableScheduling
public class BrahmaSchedulerApplication {

    public static void main(String[] args) {
        SpringApplication.run(BrahmaSchedulerApplication.class, args);
    }
}

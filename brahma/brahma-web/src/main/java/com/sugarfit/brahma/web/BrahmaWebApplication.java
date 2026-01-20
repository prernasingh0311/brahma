package com.sugarfit.brahma.web;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.domain.EntityScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.sugarfit.brahma")
@EntityScan(basePackages = "com.sugarfit.brahma.common.model.entity")
@EnableJpaRepositories(basePackages = "com.sugarfit.brahma.common.repository")
public class BrahmaWebApplication {

    public static void main(String[] args) {
        SpringApplication.run(BrahmaWebApplication.class, args);
    }
}

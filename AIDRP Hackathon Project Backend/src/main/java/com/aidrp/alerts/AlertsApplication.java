package com.aidrp.alerts;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

@SpringBootApplication
@EnableJpaAuditing
public class AlertsApplication {
    public static void main(String[] args) {
        SpringApplication.run(AlertsApplication.class, args);
    }
}




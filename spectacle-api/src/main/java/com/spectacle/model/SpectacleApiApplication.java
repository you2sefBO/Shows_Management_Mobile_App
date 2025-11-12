package com.spectacle.model;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@ComponentScan(basePackages = {"com.spectacle.model"})
public class SpectacleApiApplication {
    public static void main(String[] args) {
        SpringApplication.run(SpectacleApiApplication.class, args);
    }
}
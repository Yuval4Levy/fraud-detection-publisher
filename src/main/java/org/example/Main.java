package org.example;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

/**
 * Main entry point for the Fraud Detection Service Spring Boot application.
 *
 * This application is responsible for handling transaction events and publishing
 * them to a RabbitMQ message broker for fraud detection processing.
 */
@SpringBootApplication
@ComponentScan(basePackages = {"api"})
public class Main {

    public static void main(String[] args) {
        SpringApplication.run(Main.class, args);
    }
}
package com.caterpillar.platform.u202319440;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.data.jpa.repository.config.EnableJpaAuditing;

/**
 * Main entry point for the Caterpillar Mining Platform Spring Boot application.
 * Enables JPA auditing support for auditable aggregate roots.
 *
 * @author Dilsen
 * @since 1.0
 */
@EnableJpaAuditing
@SpringBootApplication
public class Pc27349u202319440Application {

    /**
     * Starts the Spring Boot application.
     *
     * @param args command-line arguments
     */
    public static void main(String[] args) {
        SpringApplication.run(Pc27349u202319440Application.class, args);
    }
}

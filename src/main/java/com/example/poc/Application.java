package com.example.poc;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class Application extends SpringBootServletInitializer {

    private static final Logger logger = LoggerFactory.getLogger(Application.class);

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder builder) {
        logger.info("Configuring application for WAR deployment");
        return builder.sources(Application.class);
    }

    public static void main(String[] args) {
        logger.info("Starting Application");
        SpringApplication.run(Application.class, args);
        logger.info("Application started successfully");
    }

    @Bean
    CommandLineRunner logStartupInfo() {
        return args -> {
            logger.info("=== Application Startup Summary ===");
            logger.info("Java version: {}", System.getProperty("java.version"));
            logger.info("OS: {} {}", System.getProperty("os.name"), System.getProperty("os.version"));
            logger.info("Available processors: {}", Runtime.getRuntime().availableProcessors());
            logger.info("Max memory: {} MB", Runtime.getRuntime().maxMemory() / (1024 * 1024));
            logger.debug("User directory: {}", System.getProperty("user.dir"));
            logger.debug("Java home: {}", System.getProperty("java.home"));
            logger.info("=== Ready to serve requests ===");
        };
    }
}

package com.example.dev69.config;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.context.event.ApplicationReadyEvent;
import org.springframework.context.event.EventListener;
import org.springframework.core.env.Environment;
import org.springframework.stereotype.Component;

import java.util.Arrays;

@Component
public class StartupLogger {
    private static final Logger log = LoggerFactory.getLogger(StartupLogger.class);

    private final Environment env;

    @Value("${spring.application.name}")
    private String appName;

    public StartupLogger(Environment env) {
        this.env = env;
    }

    @EventListener(ApplicationReadyEvent.class)
    public void logStartup() {

        log.info("====================================");
        log.info("Application Name : {}", appName);
        log.info("Active Profiles  : {}", Arrays.toString(env.getActiveProfiles()));
        log.info("Server Port      : {}", env.getProperty("server.port"));
        log.info("Datasource URL   : {}", env.getProperty("spring.datasource.url"));
        log.info("Swagger Enabled  : {}", env.getProperty("springdoc.swagger-ui.enabled"));
        log.info("====================================");
    }
}

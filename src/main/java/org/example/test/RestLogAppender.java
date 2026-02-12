package org.example.test;

import ch.qos.logback.classic.spi.ILoggingEvent;
import ch.qos.logback.core.AppenderBase;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

public class RestLogAppender extends AppenderBase<ILoggingEvent> {

    private final RestTemplate restTemplate = new RestTemplate();
    private final String agentUrl = "http://localhost:8080/api/logs"; // Projet B

    @Override
    protected void append(ILoggingEvent eventObject) {
        try {
            Map<String, String> log = new HashMap<>();
            log.put("level", eventObject.getLevel().toString());
            log.put("logger", eventObject.getLoggerName());
            log.put("message", eventObject.getFormattedMessage());

            restTemplate.postForObject(agentUrl, log, String.class);
        } catch (Exception e) {
            System.err.println("Impossible d'envoyer le log : " + e.getMessage());
        }
    }
}

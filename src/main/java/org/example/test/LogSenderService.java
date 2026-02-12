package org.example.test;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.HashMap;
import java.util.Map;

@Service
public class LogSenderService {

    private static final Logger logger = LoggerFactory.getLogger(LogSenderService.class);

    private final RestTemplate restTemplate = new RestTemplate();

    // URL de l'agent B
    private final String agentUrl = "http://localhost:8080/api/logs";

    public void sendLog(String level, String message) {
        try {
            Map<String, String> log = new HashMap<>();
            log.put("level", level);
            log.put("message", message);

            restTemplate.postForObject(agentUrl, log, String.class);
        } catch (Exception e) {
            logger.error("Impossible d'envoyer le log à l'agent", e);
        }
    }
}

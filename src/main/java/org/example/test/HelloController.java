package org.example.test;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {

    private final LogSenderService logSenderService;

    public HelloController(LogSenderService logSenderService) {
        this.logSenderService = logSenderService;
    }

    @GetMapping("/hello")
    public String hello() {
        return "Bonjour Spring Boot 👋";
    }
}

package com.vidal.webhook.runner;

import com.vidal.webhook.service.WebhookService;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class Runner implements CommandLineRunner {

    private final WebhookService webhookService;

    public Runner(WebhookService webhookService) {
        this.webhookService = webhookService;
    }


    @Override
    public void run(String... args) throws Exception {
        webhookService.executeFlow();
    }
}

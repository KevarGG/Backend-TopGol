package com.topgol.store.service;

import com.fasterxml.jackson.databind.JsonNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.MediaType;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestClient;

import java.util.Map;

@Service
public class WhatsAppService {

    @Value("${whatsapp.token}")
    private String token;

    @Value("${whatsapp.phone-id}")
    private String phoneId;

    private final RestClient http = RestClient.create();

    @Async
    public void procesar(JsonNode body) {
        JsonNode msg = body.at("/entry/0/changes/0/value/messages/0");
        if (msg.isMissingNode()) return;
        String from = msg.path("from").asText();
        String texto = msg.at("/text/body").asText("");
        enviar(from, "Eco: " + texto);
    }

    public void enviar(String to, String texto) {
        http.post()
            .uri("https://graph.facebook.com/v25.0/{id}/messages", phoneId)
            .header("Authorization", "Bearer " + token)
            .contentType(MediaType.APPLICATION_JSON)
            .body(Map.of(
                "messaging_product", "whatsapp",
                "to", to,
                "type", "text",
                "text", Map.of("body", texto)))
            .retrieve()
            .toBodilessEntity();
    }
}

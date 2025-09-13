package com.bancoldex.cobrojuridico.infrastructure.clients;

import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpMethod;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.Map;

/**
 * Cliente para servicio backend.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Component
public class BackendServiceClient implements BackendServicePort {

    private static final Logger logger = LoggerFactory.getLogger(BackendServiceClient.class);
    
    private final WebClient webClient;
    private final String backendServiceUrl;

    public BackendServiceClient(@Value("${services.backend.url}") String backendServiceUrl) {
        this.backendServiceUrl = backendServiceUrl;
        this.webClient = WebClient.builder()
                .baseUrl(backendServiceUrl)
                .build();
    }

    @Override
    public Map<String, Object> forwardRequest(String endpoint, String method, Object body, String applicationToken) {
        try {
            logger.debug("Enviando {} a: {}{}", method, backendServiceUrl, endpoint);
            
            Map<String, Object> response;
            
            if (method.equalsIgnoreCase("GET") || method.equalsIgnoreCase("DELETE")) {
                response = webClient.method(HttpMethod.valueOf(method.toUpperCase()))
                        .uri(endpoint)
                        .header("Authorization", "Bearer " + applicationToken)
                        .retrieve()
                        .bodyToMono(Map.class)
                        .block();
            } else {
                response = webClient.method(HttpMethod.valueOf(method.toUpperCase()))
                        .uri(endpoint)
                        .header("Authorization", "Bearer " + applicationToken)
                        .bodyValue(body != null ? body : "{}")
                        .retrieve()
                        .bodyToMono(Map.class)
                        .block();
            }
            
            logger.debug("Respuesta recibida del backend: success={}", response != null ? response.get("success") : "null");
            return response != null ? response : Map.of("success", false, "message", "Respuesta nula del backend");
            
        } catch (Exception e) {
            logger.error("Error en comunicación con backend {}{}: {}", backendServiceUrl, endpoint, e.getMessage(), e);
            throw new RuntimeException("Error al comunicarse con el backend: " + e.getMessage(), e);
        }
    }
}
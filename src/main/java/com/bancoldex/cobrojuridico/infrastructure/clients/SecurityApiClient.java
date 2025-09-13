package com.bancoldex.cobrojuridico.infrastructure.clients;

import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

import java.util.List;
import java.util.Map;

/**
 * Cliente para API de seguridad.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Component
public class SecurityApiClient {

    private static final Logger logger = LoggerFactory.getLogger(SecurityApiClient.class);
    
    private final WebClient webClient;
    private final String username;
    private final String password;
    private final String targetRole;

    public SecurityApiClient(@Value("${services.security.url}") String securityUrl,
                           @Value("${services.security.username}") String username,
                           @Value("${services.security.password}") String password,
                           @Value("${services.security.target-role}") String targetRole) {
        this.webClient = WebClient.builder().baseUrl(securityUrl).build();
        this.username = username;
        this.password = password;
        this.targetRole = targetRole;
    }

    public String getApplicationToken() {
        try {
            logger.debug("Obteniendo token de aplicación para usuario: {}", username);
            
            Map<String, Object> response = webClient.post()
                    .uri(uriBuilder -> uriBuilder
                            .path("/apiseguridad/login")
                            .queryParam("username", username)
                            .queryParam("password", password)
                            .build())
                    .header("Content-Type", "application/json")
                    .retrieve()
                    .bodyToMono(Map.class)
                    .block();

            logger.debug("Respuesta del API de seguridad recibida");

            if (response != null && response.containsKey("permisosRol")) {
                List<Map<String, Object>> permisos = (List<Map<String, Object>>) response.get("permisosRol");
                
                String token = permisos.stream()
                        .filter(permiso -> targetRole.equals(permiso.get("rol")))
                        .map(permiso -> (String) permiso.get("jwt"))
                        .findFirst()
                        .orElse(null);
                        
                if (token != null) {
                    logger.info("Token de aplicación obtenido exitosamente para rol: {}", targetRole);
                } else {
                    logger.warn("No se encontró token para el rol: {}", targetRole);
                }
                return token;
            }
            
            logger.warn("Respuesta del API de seguridad no contiene permisosRol");
            return null;
        } catch (Exception e) {
            logger.error("Error al obtener token de aplicación: {}", e.getMessage(), e);
            throw new RuntimeException("Error al obtener token de aplicación", e);
        }
    }
}
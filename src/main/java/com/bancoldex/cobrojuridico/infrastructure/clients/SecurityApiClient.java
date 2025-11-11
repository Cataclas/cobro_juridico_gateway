/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.stereotype.Component
 *  org.springframework.web.reactive.function.client.WebClient
 *  org.springframework.web.reactive.function.client.WebClient$RequestBodySpec
 */
package com.bancoldex.cobrojuridico.infrastructure.clients;

import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

@Component
public class SecurityApiClient {
    private static final Logger logger = LoggerFactory.getLogger(SecurityApiClient.class);
    private final WebClient webClient;
    private final String username;
    private final String password;
    private final String targetRole;

    public SecurityApiClient(@Value(value="${services.security.url}") String securityUrl, @Value(value="${services.security.username}") String username, @Value(value="${services.security.password}") String password, @Value(value="${services.security.target-role}") String targetRole) {
        this.webClient = WebClient.builder().baseUrl(securityUrl).build();
        this.username = username;
        this.password = password;
        this.targetRole = targetRole;
    }

    public String getApplicationToken() {
        try {
            logger.debug("Obteniendo token de aplicaci\u00f3n para usuario: {}", (Object)this.username);
            Map<String, Object> response = (Map<String, Object>)((WebClient.RequestBodySpec)((WebClient.RequestBodySpec)this.webClient.post().uri(uriBuilder -> uriBuilder.path("/apiseguridad/login").queryParam("username", new Object[]{this.username}).queryParam("password", new Object[]{this.password}).build(new Object[0]))).header("Content-Type", new String[]{"application/json"})).retrieve().bodyToMono(Map.class).block();
            logger.debug("Respuesta del API de seguridad recibida");
            if (response != null && response.containsKey("permisosRol")) {
                List<Map<String, Object>> permisos = (List<Map<String, Object>>)response.get("permisosRol");
                String token = permisos.stream().filter(permiso -> this.targetRole.equals(permiso.get("rol"))).map(permiso -> (String)permiso.get("jwt")).findFirst().orElse(null);
                if (token != null) {
                    logger.info("Token de aplicaci\u00f3n obtenido exitosamente para rol: {}", (Object)this.targetRole);
                } else {
                    logger.warn("No se encontr\u00f3 token para el rol: {}", (Object)this.targetRole);
                }
                return token;
            }
            logger.warn("Respuesta del API de seguridad no contiene permisosRol");
            return null;
        }
        catch (Exception e) {
            logger.error("Error al obtener token de aplicaci\u00f3n: {}", (Object)e.getMessage(), (Object)e);
            throw new RuntimeException("Error al obtener token de aplicaci\u00f3n", e);
        }
    }

    public Map<String, Object> getUsuario(String usuarioId) {
        try {
            logger.debug("Obteniendo informaci\u00f3n del usuario: {}", (Object)usuarioId);
            String appToken = this.getApplicationToken();
            if (appToken == null) {
                logger.warn("No se pudo obtener token de aplicaci\u00f3n para consultar usuario");
                return null;
            }
            Map<String, Object> response = (Map<String, Object>)this.webClient.get().uri("/apiseguridad/usuarios/" + usuarioId, new Object[0]).header("Authorization", new String[]{"Bearer " + appToken}).retrieve().bodyToMono(Map.class).block();
            logger.debug("Informaci\u00f3n del usuario obtenida exitosamente");
            return response;
        }
        catch (Exception e) {
            logger.error("Error al obtener informaci\u00f3n del usuario {}: {}", (Object)usuarioId, (Object)e.getMessage());
            return null;
        }
    }
}


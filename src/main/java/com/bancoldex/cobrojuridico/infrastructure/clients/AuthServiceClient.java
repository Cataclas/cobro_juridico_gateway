/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.http.HttpEntity
 *  org.springframework.http.HttpHeaders
 *  org.springframework.http.HttpMethod
 *  org.springframework.http.ResponseEntity
 *  org.springframework.stereotype.Component
 *  org.springframework.util.MultiValueMap
 *  org.springframework.web.client.RestTemplate
 */
package com.bancoldex.cobrojuridico.infrastructure.clients;

import com.bancoldex.cobrojuridico.application.ports.AuthServicePort;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpEntity;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpMethod;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;

@Component
public class AuthServiceClient
implements AuthServicePort {
    private final RestTemplate restTemplate;
    private final String authServiceUrl;

    public AuthServiceClient(RestTemplate restTemplate, @Value(value="${services.auth.url}") String authServiceUrl) {
        this.restTemplate = restTemplate;
        this.authServiceUrl = authServiceUrl;
    }

    @Override
    public Map<String, Object> forwardRequest(String endpoint, String method, Object body, String token) {
        try {
            String url = this.authServiceUrl + endpoint;
            HttpHeaders headers = new HttpHeaders();
            headers.set("Content-Type", "application/json");
            if (token != null) {
                headers.set("Authorization", "Bearer " + token);
            }
            HttpEntity entity = new HttpEntity(body, (MultiValueMap)headers);
            HttpMethod httpMethod = HttpMethod.valueOf((String)method.toUpperCase());
            System.out.println("\ud83d\udd17 Enviando " + method + " a Auth Service: " + url);
            ResponseEntity response = this.restTemplate.exchange(url, httpMethod, entity, Map.class, new Object[0]);
            System.out.println("\u2705 Respuesta recibida del Auth Service: success=" + String.valueOf(response.getBody() != null ? ((Map)response.getBody()).get("success") : "null"));
            return (Map)response.getBody();
        }
        catch (Exception e) {
            System.out.println("\u274c Error en comunicaci\u00f3n con Auth Service " + this.authServiceUrl + endpoint + ": " + e.getMessage());
            throw new RuntimeException("Error de comunicaci\u00f3n con servicio de autenticaci\u00f3n: " + e.getMessage(), e);
        }
    }

    @Override
    public boolean validateUserToken(String token) {
        try {
            String url = this.authServiceUrl + "/auth/validate";
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Bearer " + token);
            HttpEntity entity = new HttpEntity(null, (MultiValueMap)headers);
            ResponseEntity response = this.restTemplate.exchange(url, HttpMethod.GET, entity, Map.class, new Object[0]);
            return response.getStatusCode().is2xxSuccessful() && response.getBody() != null && Boolean.TRUE.equals(((Map)response.getBody()).get("success"));
        }
        catch (Exception e) {
            System.out.println("\u26a0\ufe0f Error validando token: " + e.getMessage());
            return false;
        }
    }

    @Override
    public Map<String, Object> validateAndGetUserInfo(String token) {
        try {
            Map body;
            String url = this.authServiceUrl + "/auth/validate";
            HttpHeaders headers = new HttpHeaders();
            headers.set("Authorization", "Bearer " + token);
            HttpEntity entity = new HttpEntity(null, (MultiValueMap)headers);
            ResponseEntity response = this.restTemplate.exchange(url, HttpMethod.GET, entity, Map.class, new Object[0]);
            if (response.getStatusCode().is2xxSuccessful() && response.getBody() != null && Boolean.TRUE.equals((body = (Map)response.getBody()).get("success")) && body.get("data") instanceof Map) {
                return (Map)body.get("data");
            }
            return null;
        }
        catch (Exception e) {
            System.out.println("\u26a0\ufe0f Error obteniendo info del usuario: " + e.getMessage());
            return null;
        }
    }
}


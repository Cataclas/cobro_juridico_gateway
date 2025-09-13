package com.bancoldex.cobrojuridico.infrastructure.clients;

import com.bancoldex.cobrojuridico.application.ports.AuthServicePort;
import com.bancoldex.cobrojuridico.domain.entities.UserSession;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.reactive.function.client.WebClient;

/**
 * Cliente para servicio de autenticación.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Component
public class AuthServiceClient implements AuthServicePort {

    private final WebClient webClient;
    private final String authServiceUrl;

    public AuthServiceClient(@Value("${services.auth.url}") String authServiceUrl) {
        this.authServiceUrl = authServiceUrl;
        this.webClient = WebClient.builder()
                .baseUrl(authServiceUrl)
                .build();
    }

    @Override
    public UserSession validateToken(String token) {
        try {
            var response = webClient.get()
                    .uri("/api/auth/validate")
                    .header("Authorization", "Bearer " + token)
                    .retrieve()
                    .bodyToMono(ValidateTokenResponse.class)
                    .block();

            if (response != null && response.isValid()) {
                return new UserSession(response.getUserId(), response.getEmail(), token);
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    @Override
    public String generateApplicationToken(String userId) {
        // Este método ahora se delega al SecurityApiClient
        return null;
    }

    @Override
    public boolean validateUserToken(String token) {
        try {
            System.out.println("Validando token con: " + authServiceUrl + "/api/auth/validate");
            
            java.util.Map<String, Object> response = webClient.get()
                    .uri("/api/auth/validate")
                    .header("Authorization", "Bearer " + token)
                    .retrieve()
                    .onStatus(status -> status.is4xxClientError() || status.is5xxServerError(),
                             clientResponse -> {
                                 System.err.println("Error HTTP: " + clientResponse.statusCode());
                                 return clientResponse.bodyToMono(String.class)
                                         .map(body -> new RuntimeException("Error validando token: " + body));
                             })
                    .bodyToMono(java.util.Map.class)
                    .block();

            System.out.println("Respuesta validación: " + response);

            if (response != null && response.containsKey("data")) {
                return Boolean.TRUE.equals(response.get("data"));
            }
            return false;
        } catch (Exception e) {
            System.err.println("Error validando token: " + e.getMessage());
            return false;
        }
    }

    // Clases internas para respuestas
    private static class ValidateTokenResponse {
        private boolean valid;
        private String userId;
        private String email;

        public boolean isValid() { return valid; }
        public void setValid(boolean valid) { this.valid = valid; }

        public String getUserId() { return userId; }
        public void setUserId(String userId) { this.userId = userId; }

        public String getEmail() { return email; }
        public void setEmail(String email) { this.email = email; }
    }

    private static class AppTokenRequest {
        private String userId;

        public AppTokenRequest(String userId) { this.userId = userId; }

        public String getUserId() { return userId; }
        public void setUserId(String userId) { this.userId = userId; }
    }

    private static class AppTokenResponse {
        private String token;

        public String getToken() { return token; }
        public void setToken(String token) { this.token = token; }
    }
}
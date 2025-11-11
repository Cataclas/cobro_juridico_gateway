package com.bancoldex.cobrojuridico.infrastructure.services;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.Map;
import java.util.UUID;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.web.reactive.function.client.WebClient;

@Service
public class ErrorTrackingService {
    private static final Logger logger = LoggerFactory.getLogger(ErrorTrackingService.class);
    @Value(value="${services.email.url:http://localhost:8082}")
    private String emailServiceUrl;
    @Value(value="${error.notification.email:caanclasan@gmail.com}")
    private String notificationEmail;
    private final WebClient webClient = WebClient.builder().build();

    public String generateTraceId() {
        return "ERR-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase();
    }

    public void logError(String traceId, Exception ex, String userContext) {
        logger.error("\ud83d\udd34 ERROR [{}] - Usuario: {} - Excepci\u00f3n: {} - Mensaje: {}", new Object[]{traceId, userContext, ex.getClass().getSimpleName(), ex.getMessage(), ex});
    }
    
    public void sendErrorNotification(String traceId, Exception ex, String userContext) {
        try {
            String timestamp = LocalDateTime.now().format(DateTimeFormatter.ofPattern("yyyy-MM-dd HH:mm:ss"));
            Map<String, Object> emailData = Map.of(
                "to", this.notificationEmail,
                "subject", "🚨 Error Crítico - Sistema Cobro Jurídico [" + traceId + "]",
                "body", this.buildErrorEmailBody(traceId, ex, userContext, timestamp),
                "isHtml", true
            );

            this.webClient.post()
                .uri(this.emailServiceUrl + "/api/email/send")
                .bodyValue(emailData)
                .retrieve()
                .bodyToMono(String.class)
                .subscribe(
                    response -> logger.info("Notificación de error enviada para traceId: {}", traceId),
                    error -> logger.warn("Error enviando notificación para traceId: {} - {}", traceId, error.getMessage())
                );
        } catch (Exception e) {
            logger.warn("Error enviando notificación de error: {}", e.getMessage());
        }
    }


    private String buildErrorEmailBody(String traceId, Exception ex, String userContext, String timestamp) {
        return String.format("<html>\n<body style=\"font-family: Arial, sans-serif;\">\n    <h2 style=\"color: #d32f2f;\">\ud83d\udea8 Error Cr\u00edtico Detectado</h2>\n\n    <div style=\"background-color: #f5f5f5; padding: 15px; border-radius: 5px; margin: 10px 0;\">\n        <h3>Informaci\u00f3n del Error</h3>\n        <p><strong>C\u00f3digo de Traza:</strong> <code>%s</code></p>\n        <p><strong>Timestamp:</strong> %s</p>\n        <p><strong>Usuario/Contexto:</strong> %s</p>\n        <p><strong>Tipo de Excepci\u00f3n:</strong> %s</p>\n        <p><strong>Mensaje:</strong> %s</p>\n    </div>\n\n    <div style=\"background-color: #fff3cd; padding: 15px; border-radius: 5px; margin: 10px 0;\">\n        <h3>Acciones Requeridas</h3>\n        <ul>\n            <li>Revisar logs del sistema con el c\u00f3digo de traza: <code>%s</code></li>\n            <li>Verificar estado de servicios externos</li>\n            <li>Contactar al usuario si es necesario</li>\n        </ul>\n    </div>\n\n    <p style=\"color: #666; font-size: 12px;\">\n        Este es un mensaje autom\u00e1tico del Sistema de Cobro Jur\u00eddico.<br>\n        Para m\u00e1s detalles, busque el c\u00f3digo de traza en los logs del sistema.\n    </p>\n</body>\n</html>\n", traceId, timestamp, userContext, ex.getClass().getSimpleName(), ex.getMessage(), traceId);
    }
}


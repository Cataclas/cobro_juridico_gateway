/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.servlet.http.HttpServletRequest
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.stereotype.Service
 */
package com.bancoldex.cobrojuridico.infrastructure.services;

import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import jakarta.servlet.http.HttpServletRequest;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class AuditService {
    @Value(value="${services.backend.url}")
    private String backendServiceUrl;
    private final BackendServicePort backendServicePort;
    private final SecurityApiClient securityApiClient;

    public AuditService(BackendServicePort backendServicePort, SecurityApiClient securityApiClient) {
        this.backendServicePort = backendServicePort;
        this.securityApiClient = securityApiClient;
    }

    public String iniciarAuditoria(HttpServletRequest request, String userId, String action, String module) {
        try {
            String appToken = this.securityApiClient.getApplicationToken();
            if (appToken == null) {
                return null;
            }
            Map<String, Object> auditData = Map.of(
                "endpoint", request.getRequestURI(),
                "metodoHttp", request.getMethod(),
                "idUsuario", userId != null ? userId : "anonymous",
                "ipCliente", this.getClientIp(request),
                "accion", action,
                "modulo", module
            );
            Map<String, Object> response = this.backendServicePort.forwardRequest("/auditoria/iniciar", "POST", auditData, appToken);
            return (String) response.get("id");
        } catch (Exception e) {
            System.err.println("Error iniciando auditoría: " + e.getMessage());
            return null;
        }
    }

    public void finalizarAuditoria(String auditId, long executionTime, int statusCode, String errorMessage) {
        if (auditId == null) return;
        
        try {
            String appToken = this.securityApiClient.getApplicationToken();
            if (appToken == null) {
                return;
            }
            Map<String, Object> resultData = Map.of(
                "tiempoEjecucionMs", executionTime,
                "estadoRespuesta", statusCode,
                "mensajeError", errorMessage != null ? errorMessage : ""
            );
            this.backendServicePort.forwardRequest("/auditoria/finalizar/" + auditId, "PUT", resultData, appToken);
        } catch (Exception e) {
            System.err.println("Error finalizando auditoría: " + e.getMessage());
        }
    }

    @Deprecated
    public void auditRequest(HttpServletRequest request, String userId, String action, String module, long executionTime, int statusCode, String errorMessage) {
        // Método legacy - usar iniciarAuditoria() y finalizarAuditoria() por separado
        String auditId = iniciarAuditoria(request, userId, action, module);
        finalizarAuditoria(auditId, executionTime, statusCode, errorMessage);
    }

    private String getClientIp(HttpServletRequest request) {
        String xForwardedFor = request.getHeader("X-Forwarded-For");
        if (xForwardedFor != null && !xForwardedFor.isEmpty()) {
            return xForwardedFor.split(",")[0].trim();
        }
        String xRealIp = request.getHeader("X-Real-IP");
        if (xRealIp != null && !xRealIp.isEmpty()) {
            return xRealIp;
        }
        return request.getRemoteAddr();
    }
}


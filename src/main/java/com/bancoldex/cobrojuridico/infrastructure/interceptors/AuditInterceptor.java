package com.bancoldex.cobrojuridico.infrastructure.interceptors;

import com.bancoldex.cobrojuridico.infrastructure.services.AuditService;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class AuditInterceptor implements HandlerInterceptor {
    
    private final AuditService auditService;
    private static final String AUDIT_ID_ATTRIBUTE = "auditId";
    private static final String START_TIME_ATTRIBUTE = "startTime";

    public AuditInterceptor(AuditService auditService) {
        this.auditService = auditService;
    }

    @Override
    public boolean preHandle(HttpServletRequest request, HttpServletResponse response, Object handler) {
        // Solo auditar endpoints que no sean de Swagger/actuator
        String uri = request.getRequestURI();
        if (shouldAudit(uri)) {
            long startTime = System.currentTimeMillis();
            Authentication auth = SecurityContextHolder.getContext().getAuthentication();
            String userId = auth != null ? auth.getName() : "anonymous";
            
            String action = determineAction(request.getMethod(), uri);
            String module = determineModule(uri);
            
            String auditId = auditService.iniciarAuditoria(request, userId, action, module);
            
            request.setAttribute(AUDIT_ID_ATTRIBUTE, auditId);
            request.setAttribute(START_TIME_ATTRIBUTE, startTime);
        }
        return true;
    }

    @Override
    public void afterCompletion(HttpServletRequest request, HttpServletResponse response, Object handler, Exception ex) {
        String auditId = (String) request.getAttribute(AUDIT_ID_ATTRIBUTE);
        Long startTime = (Long) request.getAttribute(START_TIME_ATTRIBUTE);
        
        if (auditId != null && startTime != null) {
            long executionTime = System.currentTimeMillis() - startTime;
            String errorMessage = ex != null ? ex.getMessage() : null;
            int statusCode = response.getStatus();
            
            auditService.finalizarAuditoria(auditId, executionTime, statusCode, errorMessage);
        }
    }

    private boolean shouldAudit(String uri) {
        return !uri.startsWith("/swagger") && 
               !uri.startsWith("/v3/api-docs") && 
               !uri.startsWith("/actuator") &&
               !uri.startsWith("/webjars") &&
               !uri.equals("/favicon.ico") &&
               !uri.equals("/error");
    }

    private String determineAction(String method, String uri) {
        String[] parts = uri.split("/");
        String resource = parts.length > 1 ? parts[1].toUpperCase() : "UNKNOWN";
        
        switch (method.toUpperCase()) {
            case "GET": return "CONSULTAR_" + resource;
            case "POST": return "CREAR_" + resource;
            case "PUT": return "ACTUALIZAR_" + resource;
            case "DELETE": return "ELIMINAR_" + resource;
            default: return method.toUpperCase() + "_" + resource;
        }
    }

    private String determineModule(String uri) {
        String[] parts = uri.split("/");
        if (parts.length > 1) {
            switch (parts[1].toLowerCase()) {
                case "casos": return "CASOS";
                case "auth": return "AUTH";
                case "documentos": return "DOCUMENTOS";
                case "usuarios": return "USUARIOS";
                case "catalogs": return "CATALOGOS";
                case "historico": return "HISTORICO";
                case "locations": return "UBICACIONES";
                case "parametros": return "PARAMETROS";
                default: return parts[1].toUpperCase();
            }
        }
        return "GENERAL";
    }
}
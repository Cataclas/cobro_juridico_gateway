/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  com.fasterxml.jackson.databind.ObjectMapper
 *  jakarta.servlet.http.HttpServletRequest
 *  jakarta.servlet.http.HttpServletResponse
 *  org.springframework.security.access.AccessDeniedException
 *  org.springframework.security.web.access.AccessDeniedHandler
 *  org.springframework.stereotype.Component
 */
package com.bancoldex.cobrojuridico.infrastructure.security;

import com.bancoldex.cobrojuridico.application.dtos.ApiResponseDTO;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import org.springframework.security.access.AccessDeniedException;
import org.springframework.security.web.access.AccessDeniedHandler;
import org.springframework.stereotype.Component;

@Component
public class CustomAccessDeniedHandler
implements AccessDeniedHandler {
    private final ObjectMapper objectMapper = new ObjectMapper();

    public void handle(HttpServletRequest request, HttpServletResponse response, AccessDeniedException accessDeniedException) throws IOException {
        response.setStatus(403);
        response.setContentType("application/json");
        response.setCharacterEncoding("UTF-8");
        ApiResponseDTO errorResponse = new ApiResponseDTO(false, "No tiene los permisos necesarios para realizar esta acci\u00f3n. Contacte al administrador si considera que esto es un error.");
        response.getWriter().write(this.objectMapper.writeValueAsString(errorResponse));
    }
}


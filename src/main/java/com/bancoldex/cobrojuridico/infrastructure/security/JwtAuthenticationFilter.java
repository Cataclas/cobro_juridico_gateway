package com.bancoldex.cobrojuridico.infrastructure.security;

import com.bancoldex.cobrojuridico.application.ports.AuthServicePort;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;
import java.util.ArrayList;

/**
 * Filtro de autenticación JWT.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Component
public class JwtAuthenticationFilter extends OncePerRequestFilter {

    private static final Logger logger = LoggerFactory.getLogger(JwtAuthenticationFilter.class);
    private final AuthServicePort authServicePort;

    public JwtAuthenticationFilter(AuthServicePort authServicePort) {
        this.authServicePort = authServicePort;
    }

    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, 
                                  FilterChain filterChain) throws ServletException, IOException {
        
        String token = extractTokenFromCookie(request);
        logger.debug("Token extraído: {}", token != null ? "SÍ" : "NO");
        
        if (token != null) {
            try {
                // Validar token con el servicio de auth
                boolean isValid = authServicePort.validateUserToken(token);
                
                if (isValid) {
                    // Token válido, crear autenticación simple
                    UsernamePasswordAuthenticationToken authentication = 
                        new UsernamePasswordAuthenticationToken("user", null, new ArrayList<>());
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                    logger.debug("Token válido, usuario autenticado");
                } else {
                    logger.debug("Token inválido");
                }
            } catch (Exception e) {
                logger.debug("Error validando token: {}", e.getMessage());
            }
        }
        
        filterChain.doFilter(request, response);
    }

    private String extractTokenFromCookie(HttpServletRequest request) {
        logger.debug("Extrayendo token de cookies");
        if (request.getCookies() != null) {
            logger.debug("Encontradas {} cookies", request.getCookies().length);
            for (Cookie cookie : request.getCookies()) {
                logger.debug("Cookie: {} = {}", cookie.getName(), cookie.getValue().substring(0, Math.min(20, cookie.getValue().length())) + "...");
                if ("auth_token".equals(cookie.getName())) {
                    logger.debug("Token encontrado en cookie");
                    return cookie.getValue();
                }
            }
        } else {
            logger.debug("No se encontraron cookies");
        }
        
        // Fallback: intentar header Authorization
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            logger.debug("Token encontrado en header Authorization");
            return authHeader.substring(7);
        }
        
        return null;
    }
}
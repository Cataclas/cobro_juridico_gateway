package com.bancoldex.cobrojuridico.infrastructure.security;

import com.bancoldex.cobrojuridico.application.ports.AuthServicePort;
import com.fasterxml.jackson.databind.ObjectMapper;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Base64;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

@Component
public class JwtAuthenticationFilter
extends OncePerRequestFilter {
    private static final Logger logger = LoggerFactory.getLogger(JwtAuthenticationFilter.class);
    private final AuthServicePort authServicePort;

    public JwtAuthenticationFilter(AuthServicePort authServicePort) {
        this.authServicePort = authServicePort;
    }

    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        String requestPath = request.getRequestURI();
        if (this.isPublicPath(requestPath)) {
            logger.debug("Ruta p\u00fablica detectada: {}, omitiendo validaci\u00f3n JWT", (Object)requestPath);
            filterChain.doFilter((ServletRequest)request, (ServletResponse)response);
            return;
        }
        String token = this.extractTokenFromCookie(request);
        logger.debug("Token extra\u00eddo: {}", (Object)(token != null ? "S\u00cd" : "NO"));
        if (token != null) {
            try {
                String[] parts = token.split("\\.");
                if (parts.length == 3) {
                    String payload = new String(Base64.getUrlDecoder().decode(parts[1]));
                    ObjectMapper mapper = new ObjectMapper();
                    Map<String, Object> claims = (Map<String, Object>)mapper.readValue(payload, Map.class);
                    String userId = (String)claims.get("sub");
                    List<String> roles = (List<String>)claims.get("roles");
                    if (userId != null && roles != null) {
                        List<SimpleGrantedAuthority> authorities = roles.stream().map(role -> new SimpleGrantedAuthority(role)).collect(Collectors.toList());
                        UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken((Object)userId, null, authorities);
                        SecurityContextHolder.getContext().setAuthentication((Authentication)authentication);
                        logger.debug("Token decodificado, usuario: {} con roles: {}", (Object)userId, (Object)roles);
                    }
                }
            }
            catch (Exception e) {
                logger.debug("Error decodificando token: {}", (Object)e.getMessage());
            }
        }
        filterChain.doFilter((ServletRequest)request, (ServletResponse)response);
    }

    private String extractTokenFromCookie(HttpServletRequest request) {
        String authHeader = request.getHeader("Authorization");
        if (authHeader != null && authHeader.startsWith("Bearer ")) {
            logger.debug("Token encontrado en header Authorization");
            return authHeader.substring(7);
        }
        logger.debug("No se encontr\u00f3 token en header Authorization");
        return null;
    }

    private boolean isPublicPath(String path) {
        return path.equals("/api/v1/auth/login") || path.equals("/api/v1/auth/logout") || path.equals("/api/v1/auth/forgot-password") || path.equals("/api/v1/auth/reset-password") || path.startsWith("/swagger-ui") || path.startsWith("/api-docs") || path.equals("/swagger-ui.html") || path.startsWith("/v3/api-docs") || path.startsWith("/swagger-resources") || path.startsWith("/webjars");
    }
}


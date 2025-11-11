/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  jakarta.servlet.Filter
 *  jakarta.servlet.FilterChain
 *  jakarta.servlet.ServletException
 *  jakarta.servlet.ServletRequest
 *  jakarta.servlet.ServletResponse
 *  jakarta.servlet.http.Cookie
 *  jakarta.servlet.http.HttpServletRequest
 *  jakarta.servlet.http.HttpServletRequestWrapper
 *  jakarta.servlet.http.HttpServletResponse
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.core.annotation.Order
 *  org.springframework.stereotype.Component
 */
package com.bancoldex.cobrojuridico.infrastructure.security;

import jakarta.servlet.Filter;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.ServletRequest;
import jakarta.servlet.ServletResponse;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletRequestWrapper;
import jakarta.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.util.Arrays;
import java.util.Collections;
import java.util.Enumeration;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.core.annotation.Order;
import org.springframework.stereotype.Component;

@Component
@Order(value=1)
public class CookieToHeaderFilter
implements Filter {
    private static final Logger logger = LoggerFactory.getLogger(CookieToHeaderFilter.class);

    public void doFilter(ServletRequest request, ServletResponse response, FilterChain chain) throws IOException, ServletException {
        HttpServletRequest httpRequest = (HttpServletRequest)request;
        HttpServletResponse httpResponse = (HttpServletResponse)response;
        String requestPath = httpRequest.getRequestURI();
        if (this.isPublicPath(requestPath)) {
            logger.debug("Ruta p\u00fablica detectada: {}, omitiendo procesamiento de cookie", (Object)requestPath);
            chain.doFilter(request, response);
            return;
        }
        final String token = this.extractTokenFromCookie(httpRequest);
        if (token != null) {
            logger.debug("Token encontrado en cookie, agregando header Authorization");
            HttpServletRequestWrapper wrappedRequest = new HttpServletRequestWrapper(httpRequest){

                public String getHeader(String name) {
                    if ("Authorization".equalsIgnoreCase(name)) {
                        return "Bearer " + token;
                    }
                    return super.getHeader(name);
                }

                public Enumeration<String> getHeaders(String name) {
                    if ("Authorization".equalsIgnoreCase(name)) {
                        return Collections.enumeration(Arrays.asList("Bearer " + token));
                    }
                    return super.getHeaders(name);
                }
            };
            chain.doFilter((ServletRequest)wrappedRequest, (ServletResponse)httpResponse);
        } else {
            logger.debug("No se encontr\u00f3 token en cookie");
            chain.doFilter(request, response);
        }
    }

    private String extractTokenFromCookie(HttpServletRequest request) {
        if (request.getCookies() != null) {
            for (Cookie cookie : request.getCookies()) {
                if (!"auth_token".equals(cookie.getName())) continue;
                logger.debug("Token encontrado en cookie auth_token");
                return cookie.getValue();
            }
        }
        return null;
    }

    private boolean isPublicPath(String path) {
        return path.equals("/api/v1/auth/login") || path.equals("/api/v1/auth/logout") || path.equals("/api/v1/auth/forgot-password") || path.equals("/api/v1/auth/reset-password") || path.startsWith("/swagger-ui") || path.startsWith("/api-docs") || path.equals("/swagger-ui.html") || path.startsWith("/v3/api-docs") || path.startsWith("/swagger-resources") || path.startsWith("/webjars");
    }
}


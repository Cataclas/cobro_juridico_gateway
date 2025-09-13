package com.bancoldex.cobrojuridico.infrastructure.controllers;

import com.bancoldex.cobrojuridico.application.dtos.ApiResponseDTO;
import com.bancoldex.cobrojuridico.application.dtos.LoginRequestDTO;
import com.bancoldex.cobrojuridico.application.ports.AuthServicePort;
import com.bancoldex.cobrojuridico.domain.entities.UserSession;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.Cookie;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

/**
 * Controlador de autenticación.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@RestController
@RequestMapping("/api/v1/auth")
@Tag(name = "Autenticación", description = "Gestión de autenticación y cookies")
public class AuthController {

    private final AuthServicePort authServicePort;
    private final boolean cookieSecure;
    private final int cookieMaxAge;

    public AuthController(AuthServicePort authServicePort,
                         @Value("${cookie.secure}") boolean cookieSecure,
                         @Value("${cookie.max-age}") int cookieMaxAge) {
        this.authServicePort = authServicePort;
        this.cookieSecure = cookieSecure;
        this.cookieMaxAge = cookieMaxAge;
    }

    @Operation(summary = "Iniciar sesión", description = "Autentica usuario y establece cookie segura")
    @PostMapping("/login")
    public ResponseEntity<ApiResponseDTO> login(@Valid @RequestBody LoginRequestDTO loginRequest,
                                              HttpServletResponse response) {
        try {
            // Llamar al servicio de autenticación real
            UserSession userSession = authenticateUser(loginRequest);
            
            if (userSession != null) {
                Cookie authCookie = new Cookie("auth_token", userSession.getToken());
                authCookie.setHttpOnly(true);
                authCookie.setSecure(cookieSecure);
                authCookie.setPath("/");
                authCookie.setMaxAge(cookieMaxAge);
                authCookie.setAttribute("SameSite", "Strict");
                
                response.addCookie(authCookie);
                
                return ResponseEntity.ok(new ApiResponseDTO(true, "Login exitoso", userSession));
            }
            
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ApiResponseDTO(false, "Credenciales inválidas"));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponseDTO(false, "Error interno del servidor"));
        }
    }
    
    private UserSession authenticateUser(LoginRequestDTO loginRequest) {
        try {
            // Simulación temporal - reemplazar con llamada real al servicio
            // TODO: Implementar llamada real al servicio de autenticación
            if ("admin@bancoldex.com".equals(loginRequest.getEmail()) && "admin123".equals(loginRequest.getPassword())) {
                String token = "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9.eyJzdWIiOiJhZG1pbiIsImVtYWlsIjoiYWRtaW5AYmFuY29sZGV4LmNvbSIsImlhdCI6MTczNzU2NzIwMCwiZXhwIjoxNzM3NjUzNjAwfQ.test";
                return new UserSession("admin-id", loginRequest.getEmail(), token);
            }
            return null;
        } catch (Exception e) {
            return null;
        }
    }

    @Operation(summary = "Cerrar sesión", description = "Elimina cookie de autenticación")
    @PostMapping("/logout")
    public ResponseEntity<ApiResponseDTO> logout(HttpServletResponse response) {
        Cookie authCookie = new Cookie("auth_token", "");
        authCookie.setHttpOnly(true);
        authCookie.setSecure(cookieSecure);
        authCookie.setPath("/");
        authCookie.setMaxAge(0);
        
        response.addCookie(authCookie);
        
        return ResponseEntity.ok(new ApiResponseDTO(true, "Logout exitoso"));
    }
}
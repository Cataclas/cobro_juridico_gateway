package com.bancoldex.cobrojuridico.infrastructure.controllers;

import com.bancoldex.cobrojuridico.infrastructure.services.AuditService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.util.Map;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping(value={"/auth"})
@Tag(name="Auth Gateway", description="Proxy para servicio de autenticación")
@CrossOrigin(origins={"http://localhost:4200"}, allowCredentials="true")
public class AuthController {
    @Value(value="${services.auth.url}")
    private String authServiceUrl;
    private final WebClient.Builder webClientBuilder;
    private final AuditService auditService;

    public AuthController(WebClient.Builder webClientBuilder, AuditService auditService) {
        this.webClientBuilder = webClientBuilder;
        this.auditService = auditService;
    }

    @PostMapping(value={"/login"})
    @Operation(summary="Login de usuario", description="Autentica un usuario con email y contraseña", requestBody=@io.swagger.v3.oas.annotations.parameters.RequestBody(description="Credenciales de login", content={@Content(mediaType="application/json", examples={@ExampleObject(name="Login ejemplo", value="{\"correoElectronico\": \"adminabogex@yopmail.com\", \"contrasenia\": \"admin123**\"}")})}), responses={@ApiResponse(responseCode="200", description="Login exitoso", content={@Content(mediaType="application/json", examples={@ExampleObject(value="{\"success\": true, \"message\": \"Login exitoso\", \"data\": {\"accessToken\": \"eyJ...\", \"userId\": \"123\", \"roles\": [\"ADMIN\"]}}")})}), @ApiResponse(responseCode="401", description="Credenciales inválidas", content={@Content(mediaType="application/json", examples={@ExampleObject(value="{\"success\": false, \"error\": \"Credenciales inválidas\"}")})})})
    public Mono<ResponseEntity<Object>> login(@RequestBody Object loginRequest, HttpServletResponse response, HttpServletRequest request) {
        long startTime = System.currentTimeMillis();
        String auditId = auditService.iniciarAuditoria(request, "anonymous", "LOGIN", "AUTH");
        String targetUrl = this.authServiceUrl + "/auth/login";
        System.out.println("=== LOGIN REQUEST ===");
        System.out.println("Target URL: " + targetUrl);
        System.out.println("Request Body: " + String.valueOf(loginRequest));
        return ((WebClient.RequestBodySpec)((WebClient.RequestBodySpec)this.webClientBuilder.build().post().uri(targetUrl, new Object[0])).header("Content-Type", new String[]{"application/json"})).bodyValue(loginRequest).exchangeToMono(clientResponse -> {
            System.out.println("Response Status: " + String.valueOf(clientResponse.statusCode()));
            return clientResponse.toEntity(Object.class).doOnNext(entity -> {
                System.out.println("Response Body: " + String.valueOf(entity.getBody()));
                if (entity.getHeaders().containsKey((Object)"Set-Cookie")) {
                    entity.getHeaders().get((Object)"Set-Cookie").forEach(cookie -> response.addHeader("Set-Cookie", cookie));
                }
                long executionTime = System.currentTimeMillis() - startTime;
                auditService.finalizarAuditoria(auditId, executionTime, clientResponse.statusCode().value(), null);
            });
        }).doOnError(error -> {
            System.out.println("=== ERROR EN LOGIN ===");
            System.out.println("Error Type: " + error.getClass().getSimpleName());
            System.out.println("Error Message: " + error.getMessage());
            error.printStackTrace();
            long executionTime = System.currentTimeMillis() - startTime;
            auditService.finalizarAuditoria(auditId, executionTime, 500, error.getMessage());
        }).onErrorReturn(ResponseEntity.status(500).body(Map.of("success", false, "message", "Error de comunicación con servicio externo")));
    }

    @PostMapping(value={"/logout"})
    @Operation(summary="Logout de usuario")
    public Mono<ResponseEntity<Object>> logout(HttpServletRequest request, HttpServletResponse response) {
        long startTime = System.currentTimeMillis();
        String auditId = auditService.iniciarAuditoria(request, "anonymous", "LOGOUT", "AUTH");
        return ((WebClient.RequestBodySpec)((WebClient.RequestBodySpec)this.webClientBuilder.build().post().uri(this.authServiceUrl + "/auth/logout", new Object[0])).headers(headers -> {
            String authHeader = request.getHeader("Authorization");
            if (authHeader != null) {
                headers.set("Authorization", authHeader);
            }
        })).retrieve().toEntity(Object.class).doOnNext(entity -> {
            response.addHeader("Set-Cookie", "auth_token=; Path=/; HttpOnly; SameSite=Strict; Max-Age=0");
            long executionTime = System.currentTimeMillis() - startTime;
            auditService.finalizarAuditoria(auditId, executionTime, entity.getStatusCode().value(), null);
        }).doOnError(error -> {
            long executionTime = System.currentTimeMillis() - startTime;
            auditService.finalizarAuditoria(auditId, executionTime, 500, error.getMessage());
        });
    }

    @GetMapping(value={"/validate"})
    @Operation(summary="Validar token", description="Valida el token JWT y devuelve información del usuario", responses={@ApiResponse(responseCode="200", description="Token válido", content={@Content(mediaType="application/json", examples={@ExampleObject(value="{\"success\": true, \"data\": {\"userId\": \"123\", \"email\": \"user@email.com\", \"roles\": [\"ADMIN\"]}}")})})})
    public Mono<ResponseEntity<Object>> validateToken(HttpServletRequest request) {
        return this.webClientBuilder.build().get().uri(this.authServiceUrl + "/auth/validate", new Object[0]).headers(headers -> {
            String authHeader = request.getHeader("Authorization");
            if (authHeader != null) {
                headers.set("Authorization", authHeader);
            }
        }).retrieve().toEntity(Object.class);
    }

    @PostMapping(value={"/change-password"})
    @Operation(summary="Cambiar contraseña", description="Permite al usuario cambiar su contraseña", requestBody=@io.swagger.v3.oas.annotations.parameters.RequestBody(description="Datos para cambio de contraseña", content={@Content(mediaType="application/json", examples={@ExampleObject(value="{\"contrasenaActual\": \"admin123**\", \"contrasenaNueva\": \"nuevaPass123**\"}")})}))
    public Mono<ResponseEntity<Object>> changePassword(@RequestBody Object request, HttpServletRequest httpRequest) {
        long startTime = System.currentTimeMillis();
        String auditId = auditService.iniciarAuditoria(httpRequest, "anonymous", "CAMBIAR_PASSWORD", "AUTH");
        return ((WebClient.RequestBodySpec)this.webClientBuilder.build().post().uri(this.authServiceUrl + "/auth/change-password", new Object[0])).bodyValue(request).headers(headers -> {
            String authHeader = httpRequest.getHeader("Authorization");
            if (authHeader != null) {
                headers.set("Authorization", authHeader);
            }
        }).retrieve().toEntity(Object.class).doOnNext(entity -> {
            long executionTime = System.currentTimeMillis() - startTime;
            auditService.finalizarAuditoria(auditId, executionTime, entity.getStatusCode().value(), null);
        }).doOnError(error -> {
            long executionTime = System.currentTimeMillis() - startTime;
            auditService.finalizarAuditoria(auditId, executionTime, 500, error.getMessage());
        });
    }

    @PostMapping(value={"/forgot-password"})
    @Operation(summary="Recuperar contraseña")
    public Mono<ResponseEntity<Object>> forgotPassword(@RequestParam String email) {
        return ((WebClient.RequestBodySpec)this.webClientBuilder.build().post().uri(this.authServiceUrl + "/auth/forgot-password?email=" + email, new Object[0])).retrieve().toEntity(Object.class);
    }

    @PostMapping(value={"/reset-password"})
    @Operation(summary="Restablecer contraseña", description="Restablece la contraseña usando código OTP", requestBody=@io.swagger.v3.oas.annotations.parameters.RequestBody(description="Datos para restablecer contraseña", content={@Content(mediaType="application/json", examples={@ExampleObject(value="{\"email\": \"usuario@yopmail.com\", \"otpCode\": \"123456\", \"nuevaContrasena\": \"nuevaPass123**\"}")})}))
    public Mono<ResponseEntity<Object>> resetPassword(@RequestBody Object request) {
        return ((WebClient.RequestBodySpec)this.webClientBuilder.build().post().uri(this.authServiceUrl + "/auth/reset-password", new Object[0])).bodyValue(request).retrieve().toEntity(Object.class);
    }

    @PostMapping(value={"/refresh"})
    @Operation(summary="Renovar token")
    public Mono<ResponseEntity<Object>> refreshToken(@RequestParam String refreshToken) {
        return ((WebClient.RequestBodySpec)this.webClientBuilder.build().post().uri(this.authServiceUrl + "/auth/refresh?refreshToken=" + refreshToken, new Object[0])).retrieve().toEntity(Object.class);
    }

    @GetMapping(value={"/permissions"})
    @Operation(summary="Obtener permisos del usuario")
    public Mono<ResponseEntity<Object>> getPermissions(HttpServletRequest request) {
        return this.webClientBuilder.build().get().uri(this.authServiceUrl + "/auth/permissions", new Object[0]).headers(headers -> {
            String authHeader = request.getHeader("Authorization");
            if (authHeader != null) {
                headers.set("Authorization", authHeader);
            }
        }).retrieve().toEntity(Object.class);
    }

    @GetMapping(value={"/debug-hash"})
    @Operation(summary="Debug hash")
    public Mono<ResponseEntity<Object>> debugHash() {
        return this.webClientBuilder.build().get().uri(this.authServiceUrl + "/auth/debug-hash", new Object[0]).retrieve().toEntity(Object.class);
    }
}
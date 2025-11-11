/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.v3.oas.annotations.Operation
 *  io.swagger.v3.oas.annotations.tags.Tag
 *  jakarta.servlet.http.HttpServletRequest
 *  org.springframework.beans.factory.annotation.Value
 *  org.springframework.http.ResponseEntity
 *  org.springframework.web.bind.annotation.CrossOrigin
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.PostMapping
 *  org.springframework.web.bind.annotation.PutMapping
 *  org.springframework.web.bind.annotation.RequestBody
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 *  org.springframework.web.reactive.function.client.WebClient$Builder
 *  org.springframework.web.reactive.function.client.WebClient$RequestBodySpec
 *  reactor.core.publisher.Mono
 */
package com.bancoldex.cobrojuridico.infrastructure.controllers;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.reactive.function.client.WebClient;
import reactor.core.publisher.Mono;

@RestController
@RequestMapping(value={"/usuarios"})
@Tag(name="Usuario Gateway", description="Proxy para servicio de usuarios")
@CrossOrigin(origins={"http://localhost:4200"}, allowCredentials="true")
public class UsuarioController {
    @Value(value="${services.auth.url}")
    private String authServiceUrl;
    private final WebClient.Builder webClientBuilder;

    public UsuarioController(WebClient.Builder webClientBuilder) {
        this.webClientBuilder = webClientBuilder;
    }

    @GetMapping(value={"/{id}"})
    @Operation(summary="Obtener usuario por ID")
    public Mono<ResponseEntity<Object>> getUsuario(@PathVariable String id, HttpServletRequest request) {
        return this.webClientBuilder.build().get().uri(this.authServiceUrl + "/users/" + id, new Object[0]).headers(headers -> {
            String authHeader = request.getHeader("Authorization");
            if (authHeader != null) {
                headers.set("Authorization", authHeader);
            }
        }).retrieve().toEntity(Object.class);
    }

    @GetMapping
    @Operation(summary="Listar usuarios")
    public Mono<ResponseEntity<Object>> getUsuarios(HttpServletRequest request, @RequestParam(required=false) String search) {
        String uri = this.authServiceUrl + "/users";
        if (search != null && !search.trim().isEmpty()) {
            uri = uri + "?search=" + search;
        }
        return this.webClientBuilder.build().get().uri(uri, new Object[0]).headers(headers -> {
            String authHeader = request.getHeader("Authorization");
            if (authHeader != null) {
                headers.set("Authorization", authHeader);
            }
        }).retrieve().toEntity(Object.class);
    }

    @PostMapping
    @Operation(summary="Crear usuario")
    public Mono<ResponseEntity<Object>> createUser(@RequestBody Object request, HttpServletRequest httpRequest) {
        return ((WebClient.RequestBodySpec)this.webClientBuilder.build().post().uri(this.authServiceUrl + "/users", new Object[0])).bodyValue(request).headers(headers -> {
            String authHeader = httpRequest.getHeader("Authorization");
            if (authHeader != null) {
                headers.set("Authorization", authHeader);
            }
        }).retrieve().toEntity(Object.class);
    }

    @PutMapping(value={"/{id}/activate"})
    @Operation(summary="Activar usuario")
    public Mono<ResponseEntity<Object>> activateUser(@PathVariable String id, HttpServletRequest request) {
        return ((WebClient.RequestBodySpec)((WebClient.RequestBodySpec)this.webClientBuilder.build().put().uri(this.authServiceUrl + "/users/" + id + "/activate", new Object[0])).headers(headers -> {
            String authHeader = request.getHeader("Authorization");
            if (authHeader != null) {
                headers.set("Authorization", authHeader);
            }
        })).retrieve().toEntity(Object.class);
    }

    @PutMapping(value={"/{id}/deactivate"})
    @Operation(summary="Desactivar usuario")
    public Mono<ResponseEntity<Object>> deactivateUser(@PathVariable String id, HttpServletRequest request) {
        return ((WebClient.RequestBodySpec)((WebClient.RequestBodySpec)this.webClientBuilder.build().put().uri(this.authServiceUrl + "/users/" + id + "/deactivate", new Object[0])).headers(headers -> {
            String authHeader = request.getHeader("Authorization");
            if (authHeader != null) {
                headers.set("Authorization", authHeader);
            }
        })).retrieve().toEntity(Object.class);
    }
}


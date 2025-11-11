package com.bancoldex.cobrojuridico.infrastructure.controllers;

import com.bancoldex.cobrojuridico.application.dtos.ApiResponseDTO;
import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
@RequestMapping("/auditoria")
@Tag(name = "Auditoría", description = "Consulta de registros de auditoría")
public class AuditoriaController {

    private final BackendServicePort backendServicePort;
    private final SecurityApiClient securityApiClient;

    public AuditoriaController(BackendServicePort backendServicePort, SecurityApiClient securityApiClient) {
        this.backendServicePort = backendServicePort;
        this.securityApiClient = securityApiClient;
    }

    @Operation(summary = "Listar auditorías", description = "Obtiene el historial de auditorías con paginación y filtros")
    @GetMapping
    public ResponseEntity<ApiResponseDTO> listarAuditorias(
            @RequestParam(defaultValue = "0") @Parameter(description = "Número de página") int page,
            @RequestParam(defaultValue = "20") @Parameter(description = "Tamaño de página") int size,
            @RequestParam(required = false) @Parameter(description = "Filtrar por usuario") String usuario,
            @RequestParam(required = false) @Parameter(description = "Filtrar por módulo") String modulo,
            @RequestParam(required = false) @Parameter(description = "Filtrar por acción") String accion,
            @RequestParam(required = false) @Parameter(description = "Fecha desde (yyyy-MM-dd)") String fechaDesde,
            @RequestParam(required = false) @Parameter(description = "Fecha hasta (yyyy-MM-dd)") String fechaHasta,
            Authentication authentication,
            HttpServletRequest request) {
        
        try {
            String appToken = securityApiClient.getApplicationToken();
            if (appToken == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ApiResponseDTO(false, "No se pudo obtener token de aplicación"));
            }

            StringBuilder queryParams = new StringBuilder("?page=" + page + "&size=" + size);
            if (usuario != null) queryParams.append("&usuario=").append(usuario);
            if (modulo != null) queryParams.append("&modulo=").append(modulo);
            if (accion != null) queryParams.append("&accion=").append(accion);
            if (fechaDesde != null) queryParams.append("&fechaDesde=").append(fechaDesde);
            if (fechaHasta != null) queryParams.append("&fechaHasta=").append(fechaHasta);

            Map<String, Object> response = backendServicePort.forwardRequest(
                "/auditoria" + queryParams.toString(), 
                "GET", 
                null, 
                appToken
            );

            return ResponseEntity.ok(new ApiResponseDTO(true, "Auditorías obtenidas exitosamente", response));
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponseDTO(false, "Error al obtener auditorías: " + e.getMessage()));
        }
    }

    @Operation(summary = "Estadísticas de auditoría", description = "Obtiene estadísticas de uso del sistema")
    @GetMapping("/estadisticas")
    public ResponseEntity<ApiResponseDTO> obtenerEstadisticas(
            @RequestParam(required = false) @Parameter(description = "Fecha desde (yyyy-MM-dd)") String fechaDesde,
            @RequestParam(required = false) @Parameter(description = "Fecha hasta (yyyy-MM-dd)") String fechaHasta,
            Authentication authentication) {
        
        try {
            String appToken = securityApiClient.getApplicationToken();
            if (appToken == null) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(new ApiResponseDTO(false, "No se pudo obtener token de aplicación"));
            }

            StringBuilder queryParams = new StringBuilder("?");
            if (fechaDesde != null) queryParams.append("fechaDesde=").append(fechaDesde).append("&");
            if (fechaHasta != null) queryParams.append("fechaHasta=").append(fechaHasta);

            Map<String, Object> response = backendServicePort.forwardRequest(
                "/auditoria/estadisticas" + queryParams.toString(), 
                "GET", 
                null, 
                appToken
            );

            return ResponseEntity.ok(new ApiResponseDTO(true, "Estadísticas obtenidas exitosamente", response));
            
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponseDTO(false, "Error al obtener estadísticas: " + e.getMessage()));
        }
    }
}
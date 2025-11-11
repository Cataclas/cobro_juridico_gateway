package com.bancoldex.cobrojuridico.infrastructure.controllers;

import com.bancoldex.cobrojuridico.application.dtos.ApiResponseDTO;
import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import com.bancoldex.cobrojuridico.infrastructure.services.AuditService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import org.springframework.core.io.Resource;
import org.springframework.http.*;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.Map;

/**
 * Controlador para gestión de documentos de etapas.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@RestController
@RequestMapping("/documentos")
@Tag(name = "Documentos", description = "Gestión de documentos de etapas de casos")
public class DocumentoController {

    private final BackendServicePort backendServicePort;
    private final SecurityApiClient securityApiClient;
    private final AuditService auditService;

    public DocumentoController(BackendServicePort backendServicePort, 
                              SecurityApiClient securityApiClient,
                              AuditService auditService) {
        this.backendServicePort = backendServicePort;
        this.securityApiClient = securityApiClient;
        this.auditService = auditService;
    }

    @Operation(summary = "Subir documento a etapa", 
               description = "Permite a los abogados externos subir documentos a etapas específicas")
    @PostMapping(value = "/etapa/{idEtapaCaso}", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<ApiResponseDTO> uploadDocumento(
            @PathVariable String idEtapaCaso,
            @RequestParam("archivo") MultipartFile archivo,
            @RequestParam(value = "descripcion", required = false) String descripcion,
            Authentication authentication,
            HttpServletRequest request) {
        
        long startTime = System.currentTimeMillis();
        String userId = authentication.getName();
        String auditId = auditService.iniciarAuditoria(request, userId, "SUBIR_DOCUMENTO", "DOCUMENTOS");
        String errorMessage = null;
        int statusCode = 201;
        
        try {
            String appToken = securityApiClient.getApplicationToken();
            
            // Forward multipart request to backend
            Map<String, Object> response = backendServicePort.forwardMultipartRequest(
                "/documentos-etapa/upload?idEtapaCaso=" + idEtapaCaso, 
                "POST", 
                archivo, 
                Map.of("descripcion", descripcion != null ? descripcion : ""),
                appToken,
                userId
            );
            
            boolean success = (Boolean) response.get("success");
            if (!success) {
                statusCode = 400;
                errorMessage = (String) response.get("error");
            }
            
            return success ? 
                ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponseDTO<>(true, "Documento subido exitosamente", response.get("data"))) :
                ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponseDTO<>(false, errorMessage));
                
        } catch (Exception e) {
            statusCode = 500;
            errorMessage = e.getMessage();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponseDTO<>(false, "Error al subir documento: " + e.getMessage()));
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            auditService.finalizarAuditoria(auditId, executionTime, statusCode, errorMessage);
        }
    }

    @Operation(summary = "Listar documentos de etapa")
    @GetMapping("/etapa/{idEtapaCaso}")
    public ResponseEntity<ApiResponseDTO> getDocumentosByEtapa(
            @PathVariable String idEtapaCaso,
            Authentication authentication,
            HttpServletRequest request) {
        
        long startTime = System.currentTimeMillis();
        String userId = authentication.getName();
        String auditId = auditService.iniciarAuditoria(request, userId, "LISTAR_DOCUMENTOS_ETAPA", "DOCUMENTOS");
        String errorMessage = null;
        int statusCode = 200;
        
        try {
            String appToken = securityApiClient.getApplicationToken();
            
            Map<String, Object> response = backendServicePort.forwardRequest(
                "/documentos-etapa/etapa-caso/" + idEtapaCaso, 
                "GET", 
                null, 
                appToken
            );
            
            return ResponseEntity.ok(new ApiResponseDTO<>(true, "Documentos obtenidos exitosamente", response.get("data")));
            
        } catch (Exception e) {
            statusCode = 500;
            errorMessage = e.getMessage();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponseDTO<>(false, "Error al obtener documentos: " + e.getMessage()));
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            auditService.finalizarAuditoria(auditId, executionTime, statusCode, errorMessage);
        }
    }

    @Operation(summary = "Descargar documento")
    @GetMapping("/{idDocumento}/download")
    public ResponseEntity<Resource> downloadDocumento(
            @PathVariable String idDocumento,
            Authentication authentication,
            HttpServletRequest request) {
        
        long startTime = System.currentTimeMillis();
        String userId = authentication.getName();
        String auditId = auditService.iniciarAuditoria(request, userId, "DESCARGAR_DOCUMENTO", "DOCUMENTOS");
        String errorMessage = null;
        int statusCode = 200;
        
        try {
            String appToken = securityApiClient.getApplicationToken();
            
            // Obtener información del documento
            Map<String, Object> docInfo = backendServicePort.forwardRequest(
                "/documentos-etapa/" + idDocumento, 
                "GET", 
                null, 
                appToken
            );
            
            String nombreArchivo = "documento";
            if (docInfo.get("success").equals(true) && docInfo.get("data") != null) {
                Map<String, Object> data = (Map<String, Object>) docInfo.get("data");
                nombreArchivo = (String) data.get("nombreDocumento");
            }
            
            // Descargar archivo
            Resource resource = backendServicePort.forwardDownloadRequest(
                "/documentos-etapa/download/" + idDocumento, 
                appToken
            );
            
            return ResponseEntity.ok()
                    .contentType(MediaType.APPLICATION_OCTET_STREAM)
                    .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=\"" + nombreArchivo + "\"")
                    .body(resource);
                    
        } catch (Exception e) {
            statusCode = 404;
            errorMessage = e.getMessage();
            return ResponseEntity.notFound().build();
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            auditService.finalizarAuditoria(auditId, executionTime, statusCode, errorMessage);
        }
    }

    @Operation(summary = "Eliminar documento")
    @DeleteMapping("/{idDocumento}")
    public ResponseEntity<ApiResponseDTO> deleteDocumento(
            @PathVariable String idDocumento,
            Authentication authentication,
            HttpServletRequest request) {
        
        long startTime = System.currentTimeMillis();
        String userId = authentication.getName();
        String auditId = auditService.iniciarAuditoria(request, userId, "ELIMINAR_DOCUMENTO", "DOCUMENTOS");
        String errorMessage = null;
        int statusCode = 200;
        
        try {
            String appToken = securityApiClient.getApplicationToken();
            
            Map<String, Object> response = backendServicePort.forwardRequest(
                "/documentos-etapa/" + idDocumento, 
                "DELETE", 
                null, 
                appToken,
                userId
            );
            
            boolean success = (Boolean) response.get("success");
            if (!success) {
                statusCode = 400;
                errorMessage = (String) response.get("error");
            }
            
            return success ? 
                ResponseEntity.ok(new ApiResponseDTO<>(true, "Documento eliminado exitosamente")) :
                ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponseDTO<>(false, errorMessage));
                
        } catch (Exception e) {
            statusCode = 500;
            errorMessage = e.getMessage();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(new ApiResponseDTO<>(false, "Error al eliminar documento: " + e.getMessage()));
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            auditService.finalizarAuditoria(auditId, executionTime, statusCode, errorMessage);
        }
    }
}
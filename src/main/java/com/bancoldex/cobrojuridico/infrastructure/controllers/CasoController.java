package com.bancoldex.cobrojuridico.infrastructure.controllers;

import com.bancoldex.cobrojuridico.application.dtos.ApiResponseDTO;
import com.bancoldex.cobrojuridico.application.dtos.CasoCompletoDTO;
import com.bancoldex.cobrojuridico.application.dtos.CreateCasoUnificadoDTO;
import com.bancoldex.cobrojuridico.application.dtos.ExportCasosFilterDTO;
import com.bancoldex.cobrojuridico.application.dtos.UpdateCasoUnificadoDTO;
import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.infrastructure.clients.BackendServiceClient;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import com.bancoldex.cobrojuridico.application.usecases.CreateCasoUnificadoUseCase;
import com.bancoldex.cobrojuridico.application.usecases.GetCasoCompletoUseCase;
import com.bancoldex.cobrojuridico.application.usecases.GetTrazabilidadCasosUseCase;
import com.bancoldex.cobrojuridico.application.usecases.ListCasosEnriquecidosUseCase;
import com.bancoldex.cobrojuridico.application.usecases.ListCasosResumenUseCase;
import com.bancoldex.cobrojuridico.application.usecases.UpdateCasoConPermisosUseCase;
import com.bancoldex.cobrojuridico.application.usecases.UpdateCasoUnificadoConPermisosUseCase;
import com.bancoldex.cobrojuridico.application.usecases.UpdateCasoUnificadoUseCase;
import com.bancoldex.cobrojuridico.infrastructure.services.AuditService;
import com.fasterxml.jackson.databind.ObjectMapper;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.media.ExampleObject;
import io.swagger.v3.oas.annotations.parameters.RequestBody;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.validation.Valid;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;
import org.springframework.core.io.Resource;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.GrantedAuthority;
import org.springframework.web.bind.annotation.CookieValue;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RequestPart;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

@RestController
@RequestMapping("/casos")
@Tag(name = "Casos", description = "Gestión unificada de casos")
public class CasoController {
    private final CreateCasoUnificadoUseCase createCasoUnificadoUseCase;
    private final GetCasoCompletoUseCase getCasoCompletoUseCase;
    private final ListCasosEnriquecidosUseCase listCasosEnriquecidosUseCase;
    private final UpdateCasoUnificadoUseCase updateCasoUnificadoUseCase;
    private final ListCasosResumenUseCase listCasosResumenUseCase;
    private final UpdateCasoConPermisosUseCase updateCasoConPermisosUseCase;
    private final UpdateCasoUnificadoConPermisosUseCase updateCasoUnificadoConPermisosUseCase;
    private final GetTrazabilidadCasosUseCase getTrazabilidadCasosUseCase;
    private final BackendServicePort backendServicePort;
    private final SecurityApiClient securityApiClient;
    private final AuditService auditService;
    private final ObjectMapper objectMapper;

    public CasoController(CreateCasoUnificadoUseCase createCasoUnificadoUseCase, 
                         GetCasoCompletoUseCase getCasoCompletoUseCase, 
                         ListCasosEnriquecidosUseCase listCasosEnriquecidosUseCase, 
                         UpdateCasoUnificadoUseCase updateCasoUnificadoUseCase, 
                         ListCasosResumenUseCase listCasosResumenUseCase, 
                         UpdateCasoConPermisosUseCase updateCasoConPermisosUseCase, 
                         UpdateCasoUnificadoConPermisosUseCase updateCasoUnificadoConPermisosUseCase, 
                         GetTrazabilidadCasosUseCase getTrazabilidadCasosUseCase, 
                         BackendServicePort backendServicePort,
                         SecurityApiClient securityApiClient,
                         AuditService auditService) {
        this.createCasoUnificadoUseCase = createCasoUnificadoUseCase;
        this.getCasoCompletoUseCase = getCasoCompletoUseCase;
        this.listCasosEnriquecidosUseCase = listCasosEnriquecidosUseCase;
        this.updateCasoUnificadoUseCase = updateCasoUnificadoUseCase;
        this.listCasosResumenUseCase = listCasosResumenUseCase;
        this.updateCasoConPermisosUseCase = updateCasoConPermisosUseCase;
        this.updateCasoUnificadoConPermisosUseCase = updateCasoUnificadoConPermisosUseCase;
        this.getTrazabilidadCasosUseCase = getTrazabilidadCasosUseCase;
        this.backendServicePort = backendServicePort;
        this.securityApiClient = securityApiClient;
        this.auditService = auditService;
        this.objectMapper = new ObjectMapper()
            .findAndRegisterModules()
            .disable(com.fasterxml.jackson.databind.SerializationFeature.WRITE_DATES_AS_TIMESTAMPS);
    }

    @Operation(
        summary = "Crear caso completo", 
        description = "Crea un caso junto con todas sus entidades relacionadas y genera automáticamente etapas_casos y valores_campos_etapa. También procesa campos dinámicos si están configurados en la tabla campos con campo_json."
    )
    @RequestBody(
        description = "Datos del caso y entidades relacionadas. Puede incluir campos dinámicos adicionales que se mapearán automáticamente si están configurados.", 
        content = {
            @Content(examples = {
                @ExampleObject(
                    name = "Ejemplo completo", 
                    summary = "Caso con todas las entidades y campos dinámicos", 
                    value = """
                    {
                      "idTipoProceso": "4DB8A847-0CCA-F298-44F7-B8D45D64BF79",
                      "grupo": "COMERCIAL",
                      "jurisdiccion": "BOGOTA",
                      "idAccion": "AC86B3C3-D430-AB0F-1B3A-00FCF882F811",
                      "descripcionActivo": "Préstamo comercial incumplido",
                      "idAbogadoExterno": "9A20ADA6-27FC-678A-0AE5-16C56B6B8241",
                      "fechaRadicacionInterna": "2024-01-15",
                      "fechaEnvioAbogadoExterno": "2024-01-20",
                      "valPretensiones": 50000000,
                      "valProvision": 25000000,
                      "valContingencia": 10000000,
                      "castigado": "N",
                      "calificacionRiesgo": "ALTO",
                      "indice": 85.5,
                      "idCiudad": "uuid-ciudad",
                      "observaciones": "Caso prioritario",
                      "estadoInventario": "ACTIVO",
                      "fechaEstadoProceso": "2024-01-15",
                      "fechaAdmisionConcursal": "2024-02-01",
                      "entidadEncargada": "Superintendencia",
                      "numeroExpediente": "EXP-2024-001",
                      "valorCertificacionCartera": 45000000,
                      "juzgadoInicial": "Juzgado Civil del Circuito",
                      "juzgadoActual": "Juzgado Civil del Circuito",
                      "numeroProceso": "PROC-2024-001",
                      "estadoRama": "EN_TRAMITE",
                      "numeroEkogui": "EKO-2024-001",
                      "fechaMandamientoAdmision": "2024-03-01",
                      "fechaPresentacionDemanda": "2024-02-15",
                      "abogadoInterno": "Juan Pérez",
                      "borrador": "S",
                      "desc_medidas_cautelares": "Embargo preventivo sobre bienes inmuebles",
                      "valor_embargo": 30000000,
                      "contrapartes": [{
                        "tipoIdentificacion": "NIT",
                        "numIdentificacion": "900123456-7",
                        "nombreCompleto": "EMPRESA XYZ S.A.S.",
                        "razonSocial": "EMPRESA XYZ S.A.S."
                      }],
                      "avalistas": [{
                        "tipoIdentificacion": "CC",
                        "numIdentificacion": "12345678",
                        "nombreCompleto": "Juan Pérez García"
                      }],
                      "contratos": [{
                        "claseContrato": "PRESTAMO",
                        "numContrato": "CT-2024-001"
                      }]
                    }
                    """
                )
            })
        }
    )
    @PostMapping
    public ResponseEntity<ApiResponseDTO> createCasoCompleto(
            @org.springframework.web.bind.annotation.RequestBody Map<String, Object> requestData, 
            Authentication authentication, 
            HttpServletRequest request) {
        long startTime = System.currentTimeMillis();
        String userId = authentication.getName();
        String auditId = auditService.iniciarAuditoria(request, userId, "CREAR_CASO_COMPLETO", "CASOS");
        String errorMessage = null;
        int statusCode = 201;
        
        try {
            // Convertir Map a DTO para validación
            CreateCasoUnificadoDTO dto = objectMapper.convertValue(requestData, CreateCasoUnificadoDTO.class);
            
            Map<String, Object> result = createCasoUnificadoUseCase.execute(dto, userId);
            boolean success = (Boolean) result.get("success");
            String message = (String) result.get("message");
            Object data = result.get("data");
            
            ApiResponseDTO<Object> response = new ApiResponseDTO<>(success, message, data);
            
            if (!success) {
                statusCode = 400;
                errorMessage = message;
            }
            
            return success ? 
                ResponseEntity.status(HttpStatus.CREATED).body(response) : 
                ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
        } catch (Exception e) {
            statusCode = 500;
            errorMessage = e.getMessage();
            throw e;
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            auditService.finalizarAuditoria(auditId, executionTime, statusCode, errorMessage);
        }
    }

    @Operation(
        summary = "Obtener caso completo", 
        description = "Obtiene el caso completo con TODAS las entidades relacionadas (etapas, campos, documentos, etc.)"
    )
    @GetMapping("/{id}/completo")
    public ResponseEntity<ApiResponseDTO> getCasoCompleto(
            @PathVariable String id, 
            @CookieValue(value = "auth_token", required = false) @Parameter(hidden = true) String userToken, 
            HttpServletRequest request) {
        long startTime = System.currentTimeMillis();
        String userId = "anonymous";
        String auditId = auditService.iniciarAuditoria(request, userId, "OBTENER_CASO_COMPLETO", "CASOS");
        String errorMessage = null;
        int statusCode = 200;
        
        try {
            CasoCompletoDTO casoCompleto = getCasoCompletoUseCase.execute(id, userToken);
            return ResponseEntity.ok(new ApiResponseDTO<>(true, "Caso completo obtenido exitosamente", casoCompleto));
        } catch (Exception e) {
            statusCode = 404;
            errorMessage = e.getMessage();
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(new ApiResponseDTO<>(false, e.getMessage()));
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            auditService.finalizarAuditoria(auditId, executionTime, statusCode, errorMessage);
        }
    }

    @Operation(
        summary = "Listar casos enriquecidos", 
        description = "Lista todos los casos con paginación y datos relacionados (contrapartes, avalistas, contratos, abogados)"
    )
    @GetMapping
    public ResponseEntity<ApiResponseDTO> listCasos(
            @RequestParam(defaultValue = "0") int page, 
            @RequestParam(defaultValue = "10") int size, 
            Authentication authentication, 
            HttpServletRequest request) {
        long startTime = System.currentTimeMillis();
        String userId = authentication.getName();
        String auditId = auditService.iniciarAuditoria(request, userId, "LISTAR_CASOS_ENRIQUECIDOS", "CASOS");
        String errorMessage = null;
        int statusCode = 200;
        
        try {
            Map<String, Object> result = listCasosEnriquecidosUseCase.execute(page, size);
            return ResponseEntity.ok(new ApiResponseDTO<>(true, "Casos enriquecidos obtenidos exitosamente", result.get("data")));
        } catch (Exception e) {
            statusCode = 400;
            errorMessage = e.getMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponseDTO<>(false, e.getMessage()));
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            auditService.finalizarAuditoria(auditId, executionTime, statusCode, errorMessage);
        }
    }

    @Operation(
        summary = "Listar casos resumidos", 
        description = "Lista casos según el rol: todos para ADMIN/ABOGADO_INTERNO, asignados para ABOGADO_EXTERNO"
    )
    @GetMapping("/resumen")
    public ResponseEntity<ApiResponseDTO> listCasosResumen(
            @RequestParam(defaultValue = "0") int page, 
            @RequestParam(defaultValue = "10") int size, 
            @CookieValue(value = "auth_token", required = false) @Parameter(hidden = true) String userToken, 
            Authentication authentication, 
            HttpServletRequest request) {
        long startTime = System.currentTimeMillis();
        String userId = authentication.getName();
        String auditId = auditService.iniciarAuditoria(request, userId, "LISTAR_CASOS_RESUMEN", "CASOS");
        String errorMessage = null;
        int statusCode = 200;
        
        try {
            List<String> userRoles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .map(role -> role.startsWith("ROLE_") ? role.substring(5) : role)
                .collect(Collectors.toList());
            
            Map<String, Object> result = listCasosResumenUseCase.execute(userToken, userRoles, userId, page, size);
            return ResponseEntity.ok(new ApiResponseDTO<>(true, "Casos obtenidos exitosamente", result.get("data")));
        } catch (Exception e) {
            statusCode = 400;
            errorMessage = e.getMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponseDTO<>(false, e.getMessage()));
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            auditService.finalizarAuditoria(auditId, executionTime, statusCode, errorMessage);
        }
    }

    @Operation(
        summary = "Actualizar caso unificado con permisos", 
        description = "Actualiza caso completo con validación de permisos por rol"
    )
    @PutMapping("/unificado")
    public ResponseEntity<ApiResponseDTO> updateCasoUnificadoConPermisos(
            @org.springframework.web.bind.annotation.RequestBody @Valid UpdateCasoUnificadoDTO updateDTO, 
            Authentication authentication, 
            HttpServletRequest request) {
        long startTime = System.currentTimeMillis();
        String userId = authentication.getName();
        String auditId = auditService.iniciarAuditoria(request, userId, "ACTUALIZAR_CASO_UNIFICADO", "CASOS");
        String errorMessage = null;
        int statusCode = 200;
        
        try {
            List<String> userRoles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());
            
            String casoId = updateDTO.getIdCaso();
            Map<String, Object> result = updateCasoUnificadoConPermisosUseCase.execute(casoId, updateDTO, userRoles, userId, null, null);
            
            boolean success = (Boolean) result.get("success");
            String message = (String) result.get("message");
            
            if (!success) {
                statusCode = 403;
                errorMessage = message;
            }
            
            return success ? 
                ResponseEntity.ok(new ApiResponseDTO<>(true, message)) : 
                ResponseEntity.status(HttpStatus.FORBIDDEN).body(new ApiResponseDTO<>(false, message));
        } catch (Exception e) {
            statusCode = 400;
            errorMessage = e.getMessage();
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponseDTO<>(false, e.getMessage()));
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            auditService.finalizarAuditoria(auditId, executionTime, statusCode, errorMessage);
        }
    }

    @Operation(
        summary = "Subir documentos a etapa", 
        description = "Sube archivos y los asocia a una etapa específica del caso"
    )
    @PostMapping(value = "/documentos", consumes = "multipart/form-data")
    public ResponseEntity<ApiResponseDTO> uploadDocumentos(
            @RequestPart("archivos") List<MultipartFile> archivos, 
            @RequestPart("idEtapaCaso") String idEtapaCaso, 
            @RequestPart("idCaso") String idCaso, 
            @RequestPart("tipoDocumento") String tipoDocumento, 
            @RequestPart(value = "descripcion", required = false) String descripcion, 
            Authentication authentication, 
            HttpServletRequest request) {
        long startTime = System.currentTimeMillis();
        String userId = authentication.getName();
        String auditId = auditService.iniciarAuditoria(request, userId, "SUBIR_DOCUMENTOS_ETAPA", "CASOS");
        String errorMessage = null;
        int statusCode = 200;

        try {
            UpdateCasoUnificadoDTO dto = new UpdateCasoUnificadoDTO();
            dto.setIdCaso(idCaso);
            
            UpdateCasoUnificadoDTO.EtapaCasoDTO etapa = new UpdateCasoUnificadoDTO.EtapaCasoDTO();
            etapa.setIdEtapaCaso(idEtapaCaso);
            
            ArrayList<UpdateCasoUnificadoDTO.DocumentoDTO> documentos = new ArrayList<>();
            for (int i = 0; i < archivos.size(); i++) {
                MultipartFile archivo = archivos.get(i);
                UpdateCasoUnificadoDTO.DocumentoDTO doc = new UpdateCasoUnificadoDTO.DocumentoDTO();
                doc.setArchivoKey("doc_" + System.currentTimeMillis() + "_" + i);
                doc.setOperacion("CREATE");
                doc.setNombreArchivo(archivo.getOriginalFilename());
                doc.setTipoArchivo(tipoDocumento);
                doc.setIdEtapaCaso(idEtapaCaso);
                documentos.add(doc);
            }
            
            etapa.setDocumentos(documentos);
            dto.setEtapasConCampos(List.of(etapa));
            
            List<String> userRoles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .collect(Collectors.toList());
            
            Map<String, Object> result = updateCasoUnificadoConPermisosUseCase.execute(idCaso, dto, userRoles, userId, archivos, null);
            
            boolean success = (Boolean) result.get("success");
            String message = (String) result.get("message");
            
            if (!success) {
                statusCode = 400;
                errorMessage = message;
            }
            
            return success ? 
                ResponseEntity.ok(new ApiResponseDTO<>(true, message)) : 
                ResponseEntity.status(HttpStatus.BAD_REQUEST).body(new ApiResponseDTO<>(false, message));
        } catch (Exception e) {
            statusCode = 500;
            errorMessage = e.getMessage();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(new ApiResponseDTO<>(false, e.getMessage()));
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            auditService.finalizarAuditoria(auditId, executionTime, statusCode, errorMessage);
        }
    }

    @Operation(
        summary = "Obtener trazabilidad de casos", 
        description = "Obtiene la trazabilidad de cambios realizados en todos los casos"
    )
    @GetMapping("/trazabilidad")
    public ResponseEntity<Map<String, Object>> getTrazabilidad(
            @RequestParam(defaultValue = "0") int page, 
            @RequestParam(defaultValue = "20") int size, 
            @RequestParam(defaultValue = "false") boolean conDescripciones, 
            Authentication authentication, 
            HttpServletRequest request) {
        long startTime = System.currentTimeMillis();
        String userId = authentication != null ? authentication.getName() : "anonymous";
        String auditId = auditService.iniciarAuditoria(request, userId, "OBTENER_TRAZABILIDAD_CASOS", "CASOS");
        String errorMessage = null;
        int statusCode = 200;
        
        try {
            Map<String, Object> result = conDescripciones ? 
                getTrazabilidadCasosUseCase.executeWithDescription(page, size) : 
                getTrazabilidadCasosUseCase.execute(page, size);
            return ResponseEntity.ok(result);
        } catch (Exception e) {
            statusCode = 500;
            errorMessage = e.getMessage();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                .body(Map.of("success", false, "message", "Error al obtener trazabilidad: " + e.getMessage()));
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            auditService.finalizarAuditoria(auditId, executionTime, statusCode, errorMessage);
        }
    }

    @Operation(
        summary = "Exportar casos a Excel", 
        description = "Genera y descarga un archivo Excel con la lista consolidada de casos aplicando filtros opcionales"
    )
    @RequestBody(
        description = "Filtros opcionales para la exportación",
        content = {
            @Content(examples = {
                @ExampleObject(
                    name = "Filtros de ejemplo",
                    summary = "Ejemplo de filtros para exportación",
                    value = """
                    {
                      "numCaso": "2024",
                      "grupo": "COMERCIAL",
                      "jurisdiccion": "BOGOTA",
                      "estadoInventario": "ACTIVO",
                      "abogadoExterno": "uuid-abogado",
                      "abogadoInterno": "Juan Pérez",
                      "borrador": "N",
                      "fechaEnvioAbogadoExternoDesde": "2024-01-01",
                      "fechaEnvioAbogadoExternoHasta": "2024-12-31"
                    }
                    """
                )
            })
        }
    )
    @PostMapping("/export/excel")
    public ResponseEntity<Resource> exportCasosExcel(
            @org.springframework.web.bind.annotation.RequestBody(required = false) ExportCasosFilterDTO filters,
            @CookieValue(value = "auth_token", required = false) @Parameter(hidden = true) String userToken,
            Authentication authentication,
            HttpServletRequest request) {
        long startTime = System.currentTimeMillis();
        String userId = authentication != null ? authentication.getName() : "anonymous";
        String auditId = auditService.iniciarAuditoria(request, userId, "EXPORTAR_CASOS_EXCEL", "CASOS");
        String errorMessage = null;
        int statusCode = 200;
        
        try {
            List<String> userRoles = authentication.getAuthorities().stream()
                .map(GrantedAuthority::getAuthority)
                .map(role -> role.startsWith("ROLE_") ? role.substring(5) : role)
                .collect(Collectors.toList());
            
            // Validar y ajustar filtros según el rol
            ExportCasosFilterDTO finalFilters = validateAndAdjustFilters(filters, userRoles, userId);
            
            Resource excelFile = ((BackendServiceClient) backendServicePort)
                .forwardDownloadRequest("/casos/export/excel", userToken, finalFilters);
            
            return ResponseEntity.ok()
                .contentType(MediaType.APPLICATION_OCTET_STREAM)
                .header(HttpHeaders.CONTENT_DISPOSITION, "attachment; filename=casos_export.xlsx")
                .body(excelFile);
        } catch (Exception e) {
            statusCode = 500;
            errorMessage = e.getMessage();
            throw new RuntimeException("Error al exportar casos: " + e.getMessage(), e);
        } finally {
            long executionTime = System.currentTimeMillis() - startTime;
            auditService.finalizarAuditoria(auditId, executionTime, statusCode, errorMessage);
        }
    }

    private ExportCasosFilterDTO validateAndAdjustFilters(ExportCasosFilterDTO filters, List<String> userRoles, String userId) {
        // Si no hay filtros, crear objeto vacío
        if (filters == null) {
            filters = new ExportCasosFilterDTO();
        }
        
        // ADMIN y ABOGADO_INTERNO pueden usar cualquier filtro
        if (userRoles.contains("ADMIN") || userRoles.contains("ABOGADO_INTERNO")) {
            return filters;
        }
        
        // ABOGADO_EXTERNO solo puede ver sus casos asignados
        if (userRoles.contains("ABOGADO_EXTERNO")) {
            String abogadoExternoId = getAbogadoExternoByUserId(userId);
            if (abogadoExternoId != null) {
                filters.setAbogadoExterno(abogadoExternoId);
                filters.setBorrador("N"); // Solo casos no borrador
            } else {
                throw new RuntimeException("No se encontró abogado externo asociado al usuario");
            }
        }
        
        return filters;
    }

    private String getAbogadoExternoByUserId(String userId) {
        try {
            String appToken = securityApiClient.getApplicationToken();
            Map<String, Object> response = backendServicePort.forwardRequest("/abogados-externos/usuario/" + userId, "GET", null, appToken);
            
            if ((Boolean) response.get("success") && response.get("data") != null) {
                Map<String, Object> abogado = (Map<String, Object>) response.get("data");
                return (String) abogado.get("idAbogadoExterno");
            }
        } catch (Exception e) {
            // Log error but don't throw to avoid breaking the flow
        }
        return null;
    }
}
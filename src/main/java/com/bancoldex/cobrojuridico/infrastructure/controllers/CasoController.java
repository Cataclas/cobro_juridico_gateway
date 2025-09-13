package com.bancoldex.cobrojuridico.infrastructure.controllers;

import com.bancoldex.cobrojuridico.application.dtos.ApiResponseDTO;
import com.bancoldex.cobrojuridico.application.dtos.CasoDetalleDTO;
import com.bancoldex.cobrojuridico.application.dtos.CreateCasoUnificadoDTO;
import com.bancoldex.cobrojuridico.application.usecases.CreateCasoUnificadoUseCase;
import com.bancoldex.cobrojuridico.application.usecases.GetCasoDetalleUseCase;
import com.bancoldex.cobrojuridico.application.usecases.ListCasosEnriquecidosUseCase;
import com.bancoldex.cobrojuridico.application.usecases.UpdateCasoUnificadoUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

/**
 * Controlador para gestión de casos.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@RestController
@RequestMapping("/api/v1/casos")
@Tag(name = "Casos", description = "Gestión unificada de casos")
public class CasoController {

    private final CreateCasoUnificadoUseCase createCasoUnificadoUseCase;
    private final GetCasoDetalleUseCase getCasoDetalleUseCase;
    private final ListCasosEnriquecidosUseCase listCasosEnriquecidosUseCase;
    private final UpdateCasoUnificadoUseCase updateCasoUnificadoUseCase;

    public CasoController(CreateCasoUnificadoUseCase createCasoUnificadoUseCase,
                         GetCasoDetalleUseCase getCasoDetalleUseCase,
                         ListCasosEnriquecidosUseCase listCasosEnriquecidosUseCase,
                         UpdateCasoUnificadoUseCase updateCasoUnificadoUseCase) {
        this.createCasoUnificadoUseCase = createCasoUnificadoUseCase;
        this.getCasoDetalleUseCase = getCasoDetalleUseCase;
        this.listCasosEnriquecidosUseCase = listCasosEnriquecidosUseCase;
        this.updateCasoUnificadoUseCase = updateCasoUnificadoUseCase;
    }

    @Operation(summary = "Crear caso unificado", 
               description = "Crea un caso junto con todas sus entidades relacionadas (contrapartes, avalistas, contratos, FNG)")
    @PostMapping
    public ResponseEntity<ApiResponseDTO> createCasoUnificado(@Valid @RequestBody CreateCasoUnificadoDTO dto) {
        Map<String, Object> result = createCasoUnificadoUseCase.execute(dto);
        
        boolean success = (Boolean) result.get("success");
        String message = (String) result.get("message");
        Object data = result.get("data");

        ApiResponseDTO response = new ApiResponseDTO(success, message, data);
        
        return success ? 
            ResponseEntity.status(HttpStatus.CREATED).body(response) :
            ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }

    @Operation(summary = "Obtener detalle de caso", 
               description = "Obtiene el detalle completo de un caso con todas sus entidades relacionadas")
    @GetMapping("/{id}")
    public ResponseEntity<ApiResponseDTO> getCasoDetalle(@PathVariable String id) {
        try {
            CasoDetalleDTO detalle = getCasoDetalleUseCase.execute(id);
            return ResponseEntity.ok(new ApiResponseDTO(true, "Caso obtenido exitosamente", detalle));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponseDTO(false, e.getMessage()));
        }
    }

    @Operation(summary = "Listar casos enriquecidos", 
               description = "Lista todos los casos con paginación y datos relacionados (contrapartes, avalistas, contratos, abogados, FNG)")
    @GetMapping
    public ResponseEntity<ApiResponseDTO> listCasos(@RequestParam(defaultValue = "0") int page,
                                                   @RequestParam(defaultValue = "10") int size) {
        try {
            Map<String, Object> result = listCasosEnriquecidosUseCase.execute(page, size);
            return ResponseEntity.ok(new ApiResponseDTO(true, "Casos enriquecidos obtenidos exitosamente", result.get("data")));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body(new ApiResponseDTO(false, e.getMessage()));
        }
    }

    @Operation(summary = "Buscar caso por número", 
               description = "Busca casos por número de caso")
    @GetMapping("/numero/{numCaso}")
    public ResponseEntity<ApiResponseDTO> getCasoByNumero(@PathVariable String numCaso) {
        try {
            // Usar getCasoDetalle que ya existe y funciona
            CasoDetalleDTO detalle = getCasoDetalleUseCase.execute(numCaso);
            return ResponseEntity.ok(new ApiResponseDTO(true, "Caso encontrado", detalle));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(new ApiResponseDTO(false, e.getMessage()));
        }
    }

    @Operation(summary = "Actualizar caso unificado", 
               description = "Actualiza un caso y sus entidades relacionadas")
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponseDTO> updateCasoUnificado(@PathVariable String id,
                                                            @Valid @RequestBody CreateCasoUnificadoDTO dto) {
        Map<String, Object> result = updateCasoUnificadoUseCase.execute(id, dto);
        
        boolean success = (Boolean) result.get("success");
        String message = (String) result.get("message");

        ApiResponseDTO response = new ApiResponseDTO(success, message);
        
        return success ? 
            ResponseEntity.ok(response) :
            ResponseEntity.status(HttpStatus.BAD_REQUEST).body(response);
    }
}
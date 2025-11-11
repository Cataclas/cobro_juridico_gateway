/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.v3.oas.annotations.Operation
 *  io.swagger.v3.oas.annotations.Parameter
 *  io.swagger.v3.oas.annotations.tags.Tag
 *  org.springframework.http.ResponseEntity
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RestController
 */
package com.bancoldex.cobrojuridico.infrastructure.controllers;

import com.bancoldex.cobrojuridico.application.dtos.ApiResponseDTO;
import com.bancoldex.cobrojuridico.application.dtos.ParametroDTO;
import com.bancoldex.cobrojuridico.application.usecases.GetParametrosUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/parametros"})
@Tag(name="Par\u00e1metros", description="Gesti\u00f3n de par\u00e1metros para listas desplegables")
public class ParametroController {
    private final GetParametrosUseCase getParametrosUseCase;

    public ParametroController(GetParametrosUseCase getParametrosUseCase) {
        this.getParametrosUseCase = getParametrosUseCase;
    }

    @Operation(summary="Obtener par\u00e1metros por categor\u00eda", description="Obtiene la lista de par\u00e1metros para una categor\u00eda espec\u00edfica, ordenados para uso en listas desplegables")
    @Parameter(name="categoria", description="Categor\u00eda de par\u00e1metros", example="CASO_ESTADO", required=true)
    @GetMapping(value={"/{categoria}"})
    public ResponseEntity<ApiResponseDTO> getParametrosByCategoria(@PathVariable String categoria) {
        try {
            List<ParametroDTO> parametros = this.getParametrosUseCase.execute(categoria);
            return ResponseEntity.ok(new ApiResponseDTO<List<ParametroDTO>>(true, "Par\u00e1metros obtenidos exitosamente", parametros));
        }
        catch (Exception e) {
            return ResponseEntity.badRequest().body(new ApiResponseDTO(false, "Error al obtener par\u00e1metros: " + e.getMessage()));
        }
    }

    @Operation(summary="Listar categor\u00edas disponibles", description="Obtiene la lista de categor\u00edas de par\u00e1metros disponibles")
    @GetMapping(value={"/categorias"})
    public ResponseEntity<ApiResponseDTO> getCategorias() {
        List<String> categorias = List.of("CASO_ESTADO", "CASO_GRUPO", "CASO_JURISDICCION", "CASO_RIESGO", "TIPO_IDENTIFICACION", "CONTRATO_CLASE");
        return ResponseEntity.ok(new ApiResponseDTO<List<String>>(true, "Categor\u00edas obtenidas exitosamente", categorias));
    }
}


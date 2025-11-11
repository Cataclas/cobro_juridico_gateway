/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  io.swagger.v3.oas.annotations.Operation
 *  io.swagger.v3.oas.annotations.tags.Tag
 *  org.springframework.http.HttpStatus
 *  org.springframework.http.HttpStatusCode
 *  org.springframework.http.ResponseEntity
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RequestParam
 *  org.springframework.web.bind.annotation.RestController
 */
package com.bancoldex.cobrojuridico.infrastructure.controllers;

import com.bancoldex.cobrojuridico.application.dtos.ApiResponseDTO;
import com.bancoldex.cobrojuridico.application.dtos.HistoricoValoresCamposDTO;
import com.bancoldex.cobrojuridico.application.dtos.ResumenActualizacionesDTO;
import com.bancoldex.cobrojuridico.application.usecases.GetHistoricoValoresCamposUseCase;
import com.bancoldex.cobrojuridico.application.usecases.GetResumenActualizacionesUseCase;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import java.util.HashMap;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/historico"})
@Tag(name="Hist\u00f3rico", description="Consultas de hist\u00f3rico de modificaciones")
public class HistoricoController {
    private final GetHistoricoValoresCamposUseCase getHistoricoValoresCamposUseCase;
    private final GetResumenActualizacionesUseCase getResumenActualizacionesUseCase;

    public HistoricoController(GetHistoricoValoresCamposUseCase getHistoricoValoresCamposUseCase, GetResumenActualizacionesUseCase getResumenActualizacionesUseCase) {
        this.getHistoricoValoresCamposUseCase = getHistoricoValoresCamposUseCase;
        this.getResumenActualizacionesUseCase = getResumenActualizacionesUseCase;
    }

    @Operation(summary="Obtener hist\u00f3rico de valores de campos por caso", description="Obtiene el hist\u00f3rico de modificaciones de campos agrupado por etapa para un caso espec\u00edfico")
    @GetMapping(value={"/valores-campos/{casoId}"})
    public ResponseEntity<ApiResponseDTO> getHistoricoValoresCampos(@PathVariable String casoId) {
        try {
            HistoricoValoresCamposDTO historico = this.getHistoricoValoresCamposUseCase.execute(casoId);
            return ResponseEntity.ok(new ApiResponseDTO<HistoricoValoresCamposDTO>(true, "Hist\u00f3rico obtenido exitosamente", historico));
        }
        catch (Exception e) {
            return ResponseEntity.status((HttpStatusCode)HttpStatus.BAD_REQUEST).body(new ApiResponseDTO(false, e.getMessage()));
        }
    }

    @Operation(summary="Generar notificaci\u00f3n de modificaciones", description="Genera un mensaje de notificaci\u00f3n gen\u00e9rica basado en las modificaciones de un caso")
    @GetMapping(value={"/notificacion/{casoId}"})
    public ResponseEntity<ApiResponseDTO> generarNotificacion(@PathVariable String casoId) {
        try {
            HistoricoValoresCamposDTO historico = this.getHistoricoValoresCamposUseCase.execute(casoId);
            String mensaje = this.getHistoricoValoresCamposUseCase.generarMensajeNotificacion(historico);
            HashMap<String, Object> response = new HashMap<String, Object>();
            response.put("casoId", casoId);
            response.put("mensaje", mensaje);
            response.put("tieneModificaciones", mensaje != null);
            return ResponseEntity.ok(new ApiResponseDTO(true, "Notificaci\u00f3n generada exitosamente", response));
        }
        catch (Exception e) {
            return ResponseEntity.status((HttpStatusCode)HttpStatus.BAD_REQUEST).body(new ApiResponseDTO(false, e.getMessage()));
        }
    }

    @Operation(summary="Obtener resumen de actualizaciones de todos los casos", description="Obtiene un resumen de las actualizaciones de todos los casos con filtros opcionales de fecha")
    @GetMapping(value={"/resumen-actualizaciones"})
    public ResponseEntity<ApiResponseDTO> getResumenActualizaciones(@RequestParam(required=false) String fechaDesde, @RequestParam(required=false) String fechaHasta) {
        try {
            ResumenActualizacionesDTO resumen = this.getResumenActualizacionesUseCase.execute(fechaDesde, fechaHasta);
            return ResponseEntity.ok(new ApiResponseDTO<ResumenActualizacionesDTO>(true, "Resumen obtenido exitosamente", resumen));
        }
        catch (Exception e) {
            return ResponseEntity.status((HttpStatusCode)HttpStatus.BAD_REQUEST).body(new ApiResponseDTO(false, e.getMessage()));
        }
    }
}


/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.http.ResponseEntity
 *  org.springframework.web.bind.annotation.CrossOrigin
 *  org.springframework.web.bind.annotation.GetMapping
 *  org.springframework.web.bind.annotation.PathVariable
 *  org.springframework.web.bind.annotation.RequestMapping
 *  org.springframework.web.bind.annotation.RestController
 */
package com.bancoldex.cobrojuridico.infrastructure.controllers;

import com.bancoldex.cobrojuridico.application.dtos.ApiResponseDTO;
import com.bancoldex.cobrojuridico.application.dtos.CiudadDTO;
import com.bancoldex.cobrojuridico.application.dtos.DepartamentoDTO;
import com.bancoldex.cobrojuridico.application.dtos.LocationInfoDto;
import com.bancoldex.cobrojuridico.application.dtos.PaisDto;
import com.bancoldex.cobrojuridico.application.usecases.LocationUseCase;
import java.util.List;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping(value={"/locations"})
@CrossOrigin(origins={"*"})
public class LocationController {
    private final LocationUseCase locationUseCase;

    public LocationController(LocationUseCase locationUseCase) {
        this.locationUseCase = locationUseCase;
    }

    @GetMapping(value={"/paises"})
    public ResponseEntity<ApiResponseDTO<List<PaisDto>>> getPaises() {
        List<PaisDto> paises = this.locationUseCase.getPaises();
        return ResponseEntity.ok(ApiResponseDTO.success(paises, "Pa\u00edses obtenidos exitosamente"));
    }

    @GetMapping(value={"/departamentos/{idPais}"})
    public ResponseEntity<ApiResponseDTO<List<DepartamentoDTO>>> getDepartamentos(@PathVariable Long idPais) {
        List<DepartamentoDTO> departamentos = this.locationUseCase.getDepartamentos(idPais);
        return ResponseEntity.ok(ApiResponseDTO.success(departamentos, "Departamentos obtenidos exitosamente"));
    }

    @GetMapping(value={"/ciudades/{idDepartamento}"})
    public ResponseEntity<ApiResponseDTO<List<CiudadDTO>>> getCiudades(@PathVariable Long idDepartamento) {
        List<CiudadDTO> ciudades = this.locationUseCase.getCiudades(idDepartamento);
        return ResponseEntity.ok(ApiResponseDTO.success(ciudades, "Ciudades obtenidas exitosamente"));
    }

    @GetMapping(value={"/info/{idCiudad}"})
    public ResponseEntity<ApiResponseDTO<LocationInfoDto>> getLocationInfo(@PathVariable Long idCiudad) {
        LocationInfoDto info = this.locationUseCase.getLocationInfo(idCiudad);
        return ResponseEntity.ok(ApiResponseDTO.success(info, "Informaci\u00f3n de ubicaci\u00f3n obtenida exitosamente"));
    }
}


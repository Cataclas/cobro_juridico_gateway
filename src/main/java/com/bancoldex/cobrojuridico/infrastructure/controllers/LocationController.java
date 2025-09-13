package com.bancoldex.cobrojuridico.infrastructure.controllers;

import com.bancoldex.cobrojuridico.application.dtos.LocationDto;
import com.bancoldex.cobrojuridico.application.dtos.LocationInfoDto;
import com.bancoldex.cobrojuridico.application.usecases.LocationUseCase;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/locations")
@CrossOrigin(origins = "*")
public class LocationController {

    private final LocationUseCase locationUseCase;

    public LocationController(LocationUseCase locationUseCase) {
        this.locationUseCase = locationUseCase;
    }

    @GetMapping("/paises")
    public ResponseEntity<List<LocationDto>> getPaises() {
        return ResponseEntity.ok(locationUseCase.getPaises());
    }

    @GetMapping("/departamentos/{idPais}")
    public ResponseEntity<List<LocationDto>> getDepartamentos(@PathVariable Long idPais) {
        return ResponseEntity.ok(locationUseCase.getDepartamentos(idPais));
    }

    @GetMapping("/ciudades/{idDepartamento}")
    public ResponseEntity<List<LocationDto>> getCiudades(@PathVariable Long idDepartamento) {
        return ResponseEntity.ok(locationUseCase.getCiudades(idDepartamento));
    }

    @GetMapping("/info/{idCiudad}")
    public ResponseEntity<LocationInfoDto> getLocationInfo(@PathVariable Long idCiudad) {
        return ResponseEntity.ok(locationUseCase.getLocationInfo(idCiudad));
    }
}
package com.bancoldex.cobrojuridico.application.mappers;

import com.bancoldex.cobrojuridico.application.dtos.CasoEnriquecidoDTO;
import com.bancoldex.cobrojuridico.application.dtos.LocationInfoDto;
import com.bancoldex.cobrojuridico.application.usecases.LocationUseCase;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class LocationEnrichmentMapper {

    private final LocationUseCase locationUseCase;

    public LocationEnrichmentMapper(LocationUseCase locationUseCase) {
        this.locationUseCase = locationUseCase;
    }

    public void enrichCasoWithLocation(CasoEnriquecidoDTO caso) {
        if (caso.getIdCiudad() != null && !caso.getIdCiudad().isEmpty()) {
            try {
                Long idCiudad = Long.parseLong(caso.getIdCiudad());
                LocationInfoDto locationInfo = locationUseCase.getLocationInfo(idCiudad);
                caso.setUbicacion(locationInfo);
            } catch (NumberFormatException e) {
                caso.setUbicacion(new LocationInfoDto("", "", ""));
            }
        }
    }

    public void enrichCasosWithLocation(List<CasoEnriquecidoDTO> casos) {
        casos.forEach(this::enrichCasoWithLocation);
    }
}
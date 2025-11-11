/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Component
 */
package com.bancoldex.cobrojuridico.application.mappers;

import com.bancoldex.cobrojuridico.application.dtos.CasoEnriquecidoDTO;
import com.bancoldex.cobrojuridico.application.dtos.LocationInfoDto;
import com.bancoldex.cobrojuridico.application.usecases.LocationUseCase;
import java.util.List;
import org.springframework.stereotype.Component;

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
                LocationInfoDto locationInfo = this.locationUseCase.getLocationInfo(idCiudad);
                caso.setUbicacion(locationInfo);
            }
            catch (NumberFormatException e) {
                caso.setUbicacion(new LocationInfoDto("", "", ""));
            }
        }
    }

    public void enrichCasosWithLocation(List<CasoEnriquecidoDTO> casos) {
        casos.forEach(this::enrichCasoWithLocation);
    }
}


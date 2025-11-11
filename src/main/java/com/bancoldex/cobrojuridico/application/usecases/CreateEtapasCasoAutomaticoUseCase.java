/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 */
package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class CreateEtapasCasoAutomaticoUseCase {
    private final BackendServicePort backendServicePort;

    public CreateEtapasCasoAutomaticoUseCase(BackendServicePort backendServicePort) {
        this.backendServicePort = backendServicePort;
    }

    public void execute(String casoId, String tipoProcesoId, String token) {
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/etapas-tipo-proceso/tipo-proceso/" + tipoProcesoId, "GET", null, token);
            if (((Boolean)response.get("success")).booleanValue() && response.get("data") != null) {
                List<Map<String, Object>> etapasTipoProceso = (List<Map<String, Object>>)response.get("data");
                for (Map<String, Object> etapaTipoProceso : etapasTipoProceso) {
                    this.createEtapaCaso(casoId, etapaTipoProceso, token);
                }
            }
        }
        catch (Exception e) {
            throw new RuntimeException("Error al crear etapas del caso: " + e.getMessage(), e);
        }
    }

    private void createEtapaCaso(String casoId, Map<String, Object> etapaTipoProceso, String token) {
        String etapasTipoProcesoId = (String)etapaTipoProceso.get("idEtapasTipoProceso");
        Integer diasDuracion = (Integer)etapaTipoProceso.get("diasDuracion");
        Integer orden = (Integer)etapaTipoProceso.get("orden");
        LocalDate fechaInicio = LocalDate.now().plusDays(orden != null ? (long)orden.intValue() * 7L : 0L);
        LocalDate fechaFin = diasDuracion != null ? fechaInicio.plusDays(diasDuracion.intValue()) : null;
        Map<String, String> etapaCasoData = Map.of("idCaso", casoId, "idEtapasTipoProceso", etapasTipoProcesoId, "fechaInicio", fechaInicio.toString(), "fechaFin", fechaFin != null ? fechaFin.toString() : "", "estado", orden != null && orden == 1 ? "EN_PROCESO" : "PENDIENTE", "observaciones", "Etapa creada autom\u00e1ticamente");
        this.backendServicePort.forwardRequest("/etapas-casos", "POST", etapaCasoData, token);
    }
}


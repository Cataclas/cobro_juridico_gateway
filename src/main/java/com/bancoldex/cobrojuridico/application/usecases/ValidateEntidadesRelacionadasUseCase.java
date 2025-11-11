/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 */
package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.dtos.CreateCasoUnificadoDTO;
import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class ValidateEntidadesRelacionadasUseCase {
    private final BackendServicePort backendServicePort;

    public ValidateEntidadesRelacionadasUseCase(BackendServicePort backendServicePort) {
        this.backendServicePort = backendServicePort;
    }

    public List<String> execute(CreateCasoUnificadoDTO dto, String token) {
        ArrayList<String> errores = new ArrayList<String>();
        if (!this.existeTipoProceso(dto.getIdTipoProceso(), token)) {
            errores.add("Tipo de proceso no encontrado: " + dto.getIdTipoProceso());
        }
        if (!this.existeAccion(dto.getIdAccion(), token)) {
            errores.add("Acci\u00f3n legal no encontrada: " + dto.getIdAccion());
        }
        if (dto.getIdAbogadoExterno() != null && !dto.getIdAbogadoExterno().isEmpty() && !this.existeAbogadoExterno(dto.getIdAbogadoExterno(), token)) {
            errores.add("Abogado externo no encontrado: " + dto.getIdAbogadoExterno());
        }
        if (dto.getContrapartes() != null) {
            for (CreateCasoUnificadoDTO.ContraparteDTO contraparte : dto.getContrapartes()) {
                if (contraparte.getIdContraparte() == null || contraparte.getIdContraparte().isEmpty() || this.existeContraparte(contraparte.getIdContraparte(), token)) continue;
                errores.add("Contraparte no encontrada: " + contraparte.getIdContraparte());
            }
        }
        if (dto.getAvalistas() != null) {
            for (CreateCasoUnificadoDTO.AvalistaDTO avalista : dto.getAvalistas()) {
                if (avalista.getIdAvalista() == null || avalista.getIdAvalista().isEmpty() || this.existeAvalista(avalista.getIdAvalista(), token)) continue;
                errores.add("Avalista no encontrado: " + avalista.getIdAvalista());
            }
        }
        if (dto.getContratos() != null) {
            for (CreateCasoUnificadoDTO.ContratoDTO contrato : dto.getContratos()) {
                if (contrato.getIdContrato() == null || contrato.getIdContrato().isEmpty() || this.existeContrato(contrato.getIdContrato(), token)) continue;
                errores.add("Contrato no encontrado: " + contrato.getIdContrato());
            }
        }
        return errores;
    }

    private boolean existeAbogadoExterno(String id, String token) {
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/abogados-externos/" + id, "GET", null, token);
            return response != null && Boolean.TRUE.equals(response.get("success")) && response.get("data") != null;
        }
        catch (Exception e) {
            return false;
        }
    }

    private boolean existeTipoProceso(String id, String token) {
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/tipos-proceso/" + id, "GET", null, token);
            return response != null && Boolean.TRUE.equals(response.get("success")) && response.get("data") != null;
        }
        catch (Exception e) {
            return false;
        }
    }

    private boolean existeAccion(String id, String token) {
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/acciones/" + id, "GET", null, token);
            return response != null && Boolean.TRUE.equals(response.get("success")) && response.get("data") != null;
        }
        catch (Exception e) {
            return false;
        }
    }

    private boolean existeContraparte(String id, String token) {
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/contrapartes/" + id, "GET", null, token);
            return (Boolean)response.get("success");
        }
        catch (Exception e) {
            return false;
        }
    }

    private boolean existeAvalista(String id, String token) {
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/avalistas/" + id, "GET", null, token);
            return (Boolean)response.get("success");
        }
        catch (Exception e) {
            return false;
        }
    }

    private boolean existeContrato(String id, String token) {
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/contratos/" + id, "GET", null, token);
            return (Boolean)response.get("success");
        }
        catch (Exception e) {
            return false;
        }
    }
}


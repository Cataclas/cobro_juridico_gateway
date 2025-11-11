/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 */
package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;

@Service
public class CreateValoresCamposEtapaAutomaticoUseCase {
    private final BackendServicePort backendServicePort;

    public CreateValoresCamposEtapaAutomaticoUseCase(BackendServicePort backendServicePort) {
        this.backendServicePort = backendServicePort;
    }

    public void execute(String casoId, String token) {
        this.execute(casoId, token, null, null);
    }

    public void execute(String casoId, String token, LocalDate fngFecVencimiento, BigDecimal fngPorcentajeGarantia) {
        try {
            Map<String, Object> etapasCasoResponse = this.backendServicePort.forwardRequest("/etapas-casos/caso/" + casoId, "GET", null, token);
            if (((Boolean)etapasCasoResponse.get("success")).booleanValue() && etapasCasoResponse.get("data") != null) {
                List<Map<String, Object>> etapasCaso = (List<Map<String, Object>>)etapasCasoResponse.get("data");
                for (Map<String, Object> etapaCaso : etapasCaso) {
                    this.createValoresCamposForEtapa(casoId, etapaCaso, token, fngFecVencimiento, fngPorcentajeGarantia);
                }
            }
        }
        catch (Exception e) {
            throw new RuntimeException("Error al crear valores de campos: " + e.getMessage(), e);
        }
    }

    private void createValoresCamposForEtapa(String casoId, Map<String, Object> etapaCaso, String token, LocalDate fngFecVencimiento, BigDecimal fngPorcentajeGarantia) {
        String etapasTipoProcesoId = (String)etapaCaso.get("idEtapasTipoProceso");
        Map<String, Object> camposResponse = this.backendServicePort.forwardRequest("/campos-etapa/etapa-tipo-proceso/" + etapasTipoProcesoId, "GET", null, token);
        if (((Boolean)camposResponse.get("success")).booleanValue() && camposResponse.get("data") != null) {
            List<Map<String, Object>> campos = (List<Map<String, Object>>)camposResponse.get("data");
            for (Map<String, Object> campo : campos) {
                this.createValorCampoEtapa(casoId, campo, token, fngFecVencimiento, fngPorcentajeGarantia);
            }
        }
    }

    private void createValorCampoEtapa(String casoId, Map<String, Object> campo, String token, LocalDate fngFecVencimiento, BigDecimal fngPorcentajeGarantia) {
        String campoEtapaId = (String)campo.get("idCampoEtapa");
        String obligatorio = (String)campo.get("obligatorio");
        String campoId = (String)campo.get("idCampo");
        String valorFinal = this.getValorForCampo(campoId, token, fngFecVencimiento, fngPorcentajeGarantia);
        Map<String, String> valorCampoData = Map.of("idCaso", casoId, "idCamposEtapa", campoEtapaId, "valor", valorFinal != null ? valorFinal : "", "obligatorio", obligatorio != null ? obligatorio : "N");
        this.backendServicePort.forwardRequest("/valores-campos-etapa", "POST", valorCampoData, token);
    }

    private String getValorForCampo(String campoId, String token, LocalDate fngFecVencimiento, BigDecimal fngPorcentajeGarantia) {
        try {
            Map<String, Object> campoResponse = this.backendServicePort.forwardRequest("/campos/" + campoId, "GET", null, token);
            if (((Boolean)campoResponse.get("success")).booleanValue()) {
                Map<String, Object> campo = (Map<String, Object>)campoResponse.get("data");
                String nombreCampo = (String)campo.get("nombreCampo");
                String tipoCampo = (String)campo.get("tipoCampo");
                if ("FECHA VENCIMIENTO FNG".equals(nombreCampo) && fngFecVencimiento != null) {
                    return fngFecVencimiento.toString();
                }
                if ("PORCENTAJE DE LA GARANTIA - FNG".equals(nombreCampo) && fngPorcentajeGarantia != null) {
                    return fngPorcentajeGarantia.toString();
                }
                switch (tipoCampo != null ? tipoCampo.toUpperCase() : "") {
                    case "FECHA": {
                        return LocalDate.now().toString();
                    }
                    case "NUMERO": {
                        return "0";
                    }
                    case "BOOLEAN": {
                        return "false";
                    }
                }
                return "";
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return "";
    }
}


package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.dtos.CasoDetalleDTO;
import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

/**
 * Caso de uso para obtener detalle de caso.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@Service
@Transactional(readOnly = true)
public class GetCasoDetalleUseCase {

    private final BackendServicePort backendServicePort;
    private final SecurityApiClient securityApiClient;

    public GetCasoDetalleUseCase(BackendServicePort backendServicePort, 
                               SecurityApiClient securityApiClient) {
        this.backendServicePort = backendServicePort;
        this.securityApiClient = securityApiClient;
    }

    public CasoDetalleDTO execute(String casoId) {
        String applicationToken = securityApiClient.getApplicationToken();
        if (applicationToken == null) {
            throw new RuntimeException("Error al obtener token de aplicación");
        }

        // Obtener caso principal
        Map<String, Object> casoResponse = backendServicePort.forwardRequest("/casos/" + casoId, "GET", null, applicationToken);
        if (!(Boolean) casoResponse.get("success")) {
            throw new RuntimeException("Caso no encontrado");
        }

        Map<String, Object> casoData = (Map<String, Object>) casoResponse.get("data");
        CasoDetalleDTO detalle = mapCasoData(casoData);

        // Obtener abogado externo
        if (detalle.getIdAbogadoExterno() != null) {
            detalle.setNombreAbogado(getAbogadoNombre(detalle.getIdAbogadoExterno(), applicationToken));
        }

        // Obtener avalistas relacionados
        detalle.setAvalistas(getAvalistas(casoId, applicationToken));

        // Obtener contratos relacionados
        detalle.setContratos(getContratos(casoId, applicationToken));

        return detalle;
    }

    private CasoDetalleDTO mapCasoData(Map<String, Object> casoData) {
        CasoDetalleDTO detalle = new CasoDetalleDTO();
        detalle.setIdCaso((String) casoData.get("idCaso"));
        detalle.setNumCaso((String) casoData.get("numCaso"));
        detalle.setDescripcion((String) casoData.get("descripcion"));
        detalle.setFechaInicio(casoData.get("fechaInicio") != null ? LocalDate.parse((String) casoData.get("fechaInicio")) : null);
        detalle.setValorReclamado(casoData.get("valorReclamado") != null ? new BigDecimal(casoData.get("valorReclamado").toString()) : null);
        detalle.setEstado((String) casoData.get("estado"));
        detalle.setIdAbogadoExterno((String) casoData.get("idAbogadoExterno"));
        return detalle;
    }

    private String getAbogadoNombre(String abogadoId, String token) {
        try {
            Map<String, Object> response = backendServicePort.forwardRequest("/abogados-externos/" + abogadoId, "GET", null, token);
            if ((Boolean) response.get("success")) {
                Map<String, Object> abogado = (Map<String, Object>) response.get("data");
                return (String) abogado.get("nombre");
            }
        } catch (Exception e) {
            // Ignorar error
        }
        return null;
    }

    private List<CasoDetalleDTO.AvalistaInfo> getAvalistas(String casoId, String token) {
        List<CasoDetalleDTO.AvalistaInfo> avalistas = new ArrayList<>();
        try {
            Map<String, Object> response = backendServicePort.forwardRequest("/avalistas-caso/caso/" + casoId, "GET", null, token);
            if ((Boolean) response.get("success") && response.get("data") != null) {
                List<Map<String, Object>> avalistaCasos = (List<Map<String, Object>>) response.get("data");
                
                for (Map<String, Object> avalistaCaso : avalistaCasos) {
                    String avalistaId = (String) avalistaCaso.get("idAvalista");
                    BigDecimal porcentaje = avalistaCaso.get("porcentajeAval") != null ? 
                        new BigDecimal(avalistaCaso.get("porcentajeAval").toString()) : null;
                    
                    CasoDetalleDTO.AvalistaInfo info = getAvalistaInfo(avalistaId, porcentaje, token);
                    if (info != null) {
                        avalistas.add(info);
                    }
                }
            }
        } catch (Exception e) {
            // Ignorar error
        }
        return avalistas;
    }

    private CasoDetalleDTO.AvalistaInfo getAvalistaInfo(String avalistaId, BigDecimal porcentaje, String token) {
        try {
            Map<String, Object> response = backendServicePort.forwardRequest("/avalistas/" + avalistaId, "GET", null, token);
            if ((Boolean) response.get("success")) {
                Map<String, Object> avalista = (Map<String, Object>) response.get("data");
                
                CasoDetalleDTO.AvalistaInfo info = new CasoDetalleDTO.AvalistaInfo();
                info.setIdAvalista(avalistaId);
                info.setNombre((String) avalista.get("nombre"));
                info.setNumeroDocumento((String) avalista.get("numeroDocumento"));
                info.setPorcentajeAval(porcentaje);
                return info;
            }
        } catch (Exception e) {
            // Ignorar error
        }
        return null;
    }

    private List<CasoDetalleDTO.ContratoInfo> getContratos(String casoId, String token) {
        List<CasoDetalleDTO.ContratoInfo> contratos = new ArrayList<>();
        try {
            Map<String, Object> response = backendServicePort.forwardRequest("/contratos-caso/caso/" + casoId, "GET", null, token);
            if ((Boolean) response.get("success") && response.get("data") != null) {
                List<Map<String, Object>> contratoCasos = (List<Map<String, Object>>) response.get("data");
                
                for (Map<String, Object> contratoCaso : contratoCasos) {
                    String contratoId = (String) contratoCaso.get("idContrato");
                    CasoDetalleDTO.ContratoInfo info = getContratoInfo(contratoId, token);
                    if (info != null) {
                        contratos.add(info);
                    }
                }
            }
        } catch (Exception e) {
            // Ignorar error
        }
        return contratos;
    }

    private CasoDetalleDTO.ContratoInfo getContratoInfo(String contratoId, String token) {
        try {
            Map<String, Object> response = backendServicePort.forwardRequest("/contratos/" + contratoId, "GET", null, token);
            if ((Boolean) response.get("success")) {
                Map<String, Object> contrato = (Map<String, Object>) response.get("data");
                
                CasoDetalleDTO.ContratoInfo info = new CasoDetalleDTO.ContratoInfo();
                info.setIdContrato(contratoId);
                info.setNumContrato((String) contrato.get("numContrato"));
                info.setClaseContrato((String) contrato.get("claseContrato"));
                info.setDescripcion((String) contrato.get("descripcion"));
                return info;
            }
        } catch (Exception e) {
            // Ignorar error
        }
        return null;
    }
}
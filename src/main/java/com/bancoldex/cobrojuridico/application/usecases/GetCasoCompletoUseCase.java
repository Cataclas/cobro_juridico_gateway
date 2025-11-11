/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.springframework.stereotype.Service
 *  org.springframework.transaction.annotation.Transactional
 */
package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.dtos.AbogadoExternoDTO;
import com.bancoldex.cobrojuridico.application.dtos.AccionLegalDTO;
import com.bancoldex.cobrojuridico.application.dtos.AvalistaDTO;
import com.bancoldex.cobrojuridico.application.dtos.CampoConValorDTO;
import com.bancoldex.cobrojuridico.application.dtos.CasoCompletoDTO;
import com.bancoldex.cobrojuridico.application.dtos.ContraparteDTO;
import com.bancoldex.cobrojuridico.application.dtos.ContratoDTO;
import com.bancoldex.cobrojuridico.application.dtos.DocumentoEtapaDTO;
import com.bancoldex.cobrojuridico.application.dtos.EtapaConCamposDTO;
import com.bancoldex.cobrojuridico.application.dtos.TipoProcesoDTO;
import com.bancoldex.cobrojuridico.application.exceptions.CasoNotFoundException;
import com.bancoldex.cobrojuridico.application.ports.AuthServicePort;
import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import java.math.BigDecimal;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional(readOnly=true)
public class GetCasoCompletoUseCase {
    private final BackendServicePort backendServicePort;
    private final AuthServicePort authServicePort;
    private final SecurityApiClient securityApiClient;

    public GetCasoCompletoUseCase(BackendServicePort backendServicePort, AuthServicePort authServicePort, SecurityApiClient securityApiClient) {
        this.backendServicePort = backendServicePort;
        this.authServicePort = authServicePort;
        this.securityApiClient = securityApiClient;
    }

    public CasoCompletoDTO execute(String casoId, String userToken) {
        String appToken = this.securityApiClient.getApplicationToken();
        if (appToken == null) {
            throw new RuntimeException("Error al obtener token de aplicaci\u00f3n");
        }
        Map<String, Object> casoResponse = this.backendServicePort.forwardRequest("/casos/" + casoId, "GET", null, appToken);
        if (!((Boolean)casoResponse.get("success")).booleanValue()) {
            throw new CasoNotFoundException(casoId);
        }
        Map<String, Object> casoData = (Map<String, Object>)casoResponse.get("data");
        CasoCompletoDTO caso = this.mapCasoBasico(casoData);
        caso.setAbogadoExterno(this.getAbogadoExterno(caso.getIdCaso(), appToken, userToken));
        caso.setContraparte(this.getContrapartes(caso.getIdCaso(), appToken));
        caso.setAvalistas(this.getAvalistas(caso.getIdCaso(), appToken));
        caso.setContratos(this.getContratos(caso.getIdCaso(), appToken));
        caso.setAccionLegal(this.getAccionLegal(casoData, appToken));
        caso.setTipoProceso(this.getTipoProceso(casoData, appToken));
        caso.setEtapasConCampos(this.getEtapasConCampos(caso.getIdCaso(), appToken));
        return caso;
    }

    private CasoCompletoDTO mapCasoBasico(Map<String, Object> casoData) {
        CasoCompletoDTO caso = new CasoCompletoDTO();
        caso.setIdCaso((String)casoData.get("idCaso"));
        caso.setNumCaso(this.parseLong(casoData.get("numCaso")));
        caso.setGrupo((String)casoData.get("grupo"));
        caso.setJurisdiccion((String)casoData.get("jurisdiccion"));
        caso.setDescripcionActivo((String)casoData.get("descripcionActivo"));
        caso.setFecRadicacionInterna(this.parseDate(casoData.get("fecRadicacionInterna")));
        caso.setFecEnvioAbogadoExterno(this.parseDate(casoData.get("fecEnvioAbogadoExterno")));
        caso.setValPretensiones(this.parseBigDecimal(casoData.get("valPretensiones")));
        caso.setValProvision(this.parseBigDecimal(casoData.get("valProvision")));
        caso.setValContingencia(this.parseBigDecimal(casoData.get("valContingencia")));
        caso.setCastigado((String)casoData.get("castigado"));
        caso.setCalificacionRiesgo((String)casoData.get("calificacionRiesgo"));
        caso.setIndice(this.parseBigDecimal(casoData.get("indice")));
        caso.setObservaciones((String)casoData.get("observaciones"));
        return caso;
    }

    private AbogadoExternoDTO getAbogadoExterno(String casoId, String appToken, String userToken) {
        block11: {
            try {
                AbogadoExternoDTO info;
                Map<String, Object> abogado;
                block12: {
                    Map<String, Object> abogadoResponse;
                    Map<String, Object> caso;
                    String abogadoId;
                    Map<String, Object> response = this.backendServicePort.forwardRequest("/casos/" + casoId, "GET", null, appToken);
                    if (!((Boolean)response.get("success")).booleanValue() || (abogadoId = (String)(caso = (Map<String, Object>)response.get("data")).get("idAbogadoExterno")) == null || !((Boolean)(abogadoResponse = this.backendServicePort.forwardRequest("/abogados-externos/" + abogadoId, "GET", null, appToken)).get("success")).booleanValue()) break block11;
                    abogado = (Map<String, Object>)abogadoResponse.get("data");
                    String usuarioId = (String)abogado.get("idUsuario");
                    info = new AbogadoExternoDTO();
                    info.setIdAbogadoExterno(abogadoId);
                    info.setTipoIdentificacion((String)abogado.get("tipoIdentificacion"));
                    info.setNumIdentificacion((String)abogado.get("numIdentificacion"));
                    info.setNumTarjetaProfesional((String)abogado.get("numTarjetaProfesional"));
                    info.setTelefono((String)abogado.get("telefono"));
                    info.setDireccion((String)abogado.get("direccion"));
                    if (usuarioId != null) {
                        try {
                            Map<String, Object> usuarioResponse = this.authServicePort.forwardRequest("/users/" + usuarioId, "GET", null, userToken);
                            if (usuarioResponse != null && ((Boolean)usuarioResponse.get("success")).booleanValue()) {
                                Map<String, Object> usuarioData = (Map<String, Object>)usuarioResponse.get("data");
                                info.setNombres((String)usuarioData.get("nombres"));
                                info.setApellidos((String)usuarioData.get("apellidos"));
                                info.setEmail((String)usuarioData.get("correoElectronico"));
                                break block12;
                            }
                            info.setNombres(null);
                            info.setApellidos(null);
                            info.setEmail(null);
                        }
                        catch (Exception e) {
                            System.out.println("\u26a0\ufe0f Error obteniendo usuario del Auth Service: " + e.getMessage());
                            info.setNombres(null);
                            info.setApellidos(null);
                            info.setEmail(null);
                        }
                    } else {
                        info.setNombres(null);
                        info.setApellidos(null);
                        info.setEmail(null);
                    }
                }
                String ciudadId = (String)abogado.get("idCiudad");
                if (ciudadId != null) {
                    try {
                        Map<String, Object> ciudadResponse = this.backendServicePort.forwardRequest("/parametros/ciudad/" + ciudadId, "GET", null, appToken);
                        if (((Boolean)ciudadResponse.get("success")).booleanValue()) {
                            Map<String, Object> ciudad = (Map<String, Object>)ciudadResponse.get("data");
                            info.setCiudad((String)ciudad.get("nombre"));
                        }
                    }
                    catch (Exception exception) {
                        // empty catch block
                    }
                }
                return info;
            }
            catch (Exception exception) {
                // empty catch block
            }
        }
        return null;
    }

    private ContraparteDTO getContrapartes(String casoId, String token) {
        try {
            Map<String, Object> response;
            Map<String, Object> caso;
            String contraparteId;
            Map<String, Object> casoResponse = this.backendServicePort.forwardRequest("/casos/" + casoId, "GET", null, token);
            if (((Boolean)casoResponse.get("success")).booleanValue() && (contraparteId = (String)(caso = (Map<String, Object>)casoResponse.get("data")).get("idContraparte")) != null && ((Boolean)(response = this.backendServicePort.forwardRequest("/contrapartes/" + contraparteId, "GET", null, token)).get("success")).booleanValue() && response.get("data") != null) {
                Map<String, Object> contraparte = (Map<String, Object>)response.get("data");
                ContraparteDTO info = new ContraparteDTO();
                info.setIdContraparte(contraparteId);
                info.setTipoIdentificacion((String)contraparte.get("tipoIdentificacion"));
                info.setNumIdentificacion((String)contraparte.get("numIdentificacion"));
                info.setRazonSocial((String)contraparte.get("razonSocial"));
                info.setNombreCompleto((String)contraparte.get("nombreCompleto"));
                return info;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return null;
    }

    private List<AvalistaDTO> getAvalistas(String casoId, String token) {
        ArrayList<AvalistaDTO> avalistas = new ArrayList<AvalistaDTO>();
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/avalistas-caso/caso/" + casoId, "GET", null, token);
            if (((Boolean)response.get("success")).booleanValue() && response.get("data") != null) {
                List<Map<String, Object>> avalistaCasos = (List<Map<String, Object>>)response.get("data");
                for (Map<String, Object> avalistaCaso : avalistaCasos) {
                    String avalistaId = (String)avalistaCaso.get("idAvalista");
                    BigDecimal porcentaje = this.parseBigDecimal(avalistaCaso.get("porcentajeAval"));
                    Map<String, Object> avalistaResponse = this.backendServicePort.forwardRequest("/avalistas/" + avalistaId, "GET", null, token);
                    if (!((Boolean)avalistaResponse.get("success")).booleanValue()) continue;
                    Map<String, Object> avalista = (Map<String, Object>)avalistaResponse.get("data");
                    AvalistaDTO info = new AvalistaDTO();
                    info.setIdAvalista(avalistaId);
                    info.setTipoIdentificacion((String)avalista.get("tipoIdentificacion"));
                    info.setNumIdentificacion((String)avalista.get("numIdentificacion"));
                    info.setRazonSocial((String)avalista.get("razonSocial"));
                    info.setNombreCompleto((String)avalista.get("nombreCompleto"));
                    avalistas.add(info);
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return avalistas;
    }

    private List<ContratoDTO> getContratos(String casoId, String token) {
        ArrayList<ContratoDTO> contratos = new ArrayList<ContratoDTO>();
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/contratos-caso/caso/" + casoId, "GET", null, token);
            if (((Boolean)response.get("success")).booleanValue() && response.get("data") != null) {
                List<Map<String, Object>> contratoCasos = (List<Map<String, Object>>)response.get("data");
                for (Map<String, Object> contratoCaso : contratoCasos) {
                    String contratoId = (String)contratoCaso.get("idContrato");
                    Map<String, Object> contratoResponse = this.backendServicePort.forwardRequest("/contratos/" + contratoId, "GET", null, token);
                    if (!((Boolean)contratoResponse.get("success")).booleanValue()) continue;
                    Map<String, Object> contrato = (Map<String, Object>)contratoResponse.get("data");
                    ContratoDTO info = new ContratoDTO();
                    info.setIdContrato(contratoId);
                    info.setNumContrato((String)contrato.get("numContrato"));
                    info.setClaseContrato((String)contrato.get("claseContrato"));
                    contratos.add(info);
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return contratos;
    }

    private AccionLegalDTO getAccionLegal(Map<String, Object> casoData, String token) {
        try {
            Map<String, Object> response;
            String accionId = (String)casoData.get("idAccion");
            if (accionId != null && ((Boolean)(response = this.backendServicePort.forwardRequest("/acciones/" + accionId, "GET", null, token)).get("success")).booleanValue()) {
                Map<String, Object> accion = (Map<String, Object>)response.get("data");
                AccionLegalDTO info = new AccionLegalDTO();
                info.setIdAccion(accionId);
                info.setNombreAccion((String)accion.get("nombreAccion"));
                return info;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return null;
    }

    private TipoProcesoDTO getTipoProceso(Map<String, Object> casoData, String token) {
        try {
            Map<String, Object> response;
            String tipoProcesoId = (String)casoData.get("idTipoProceso");
            if (tipoProcesoId != null && ((Boolean)(response = this.backendServicePort.forwardRequest("/tipos-proceso/" + tipoProcesoId, "GET", null, token)).get("success")).booleanValue()) {
                Map<String, Object> tipoProceso = (Map<String, Object>)response.get("data");
                TipoProcesoDTO info = new TipoProcesoDTO();
                info.setIdTipoProceso(tipoProcesoId);
                info.setNombreTipoProceso((String)tipoProceso.get("nombreTipoProceso"));
                info.setDescripcion((String)tipoProceso.get("descripcion"));
                return info;
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return null;
    }

    private List<EtapaConCamposDTO> getEtapasConCampos(String casoId, String token) {
        ArrayList<EtapaConCamposDTO> etapasConCampos = new ArrayList<EtapaConCamposDTO>();
        try {
            Map<String, Object> etapasResponse = this.backendServicePort.forwardRequest("/etapas-casos/caso/" + casoId, "GET", null, token);
            if (((Boolean)etapasResponse.get("success")).booleanValue() && etapasResponse.get("data") != null) {
                List<Map<String, Object>> etapasList = (List<Map<String, Object>>)etapasResponse.get("data");
                for (Map<String, Object> etapa : etapasList) {
                    Map<String, Object> etapaTipoResponse;
                    EtapaConCamposDTO etapaDTO = new EtapaConCamposDTO();
                    etapaDTO.setIdEtapaCaso((String)etapa.get("idEtapaCaso"));
                    etapaDTO.setIdEtapasTipoProceso((String)etapa.get("idEtapasTipoProceso"));
                    etapaDTO.setFecInicio(this.parseDate(etapa.get("fecInicio")));
                    etapaDTO.setFecFin(this.parseDate(etapa.get("fecFin")));
                    etapaDTO.setFecVencimiento(this.parseDate(etapa.get("fecVencimiento")));
                    etapaDTO.setEstado((String)etapa.get("estado"));
                    etapaDTO.setObservacion((String)etapa.get("observacion"));
                    String etapasTipoProcesoId = (String)etapa.get("idEtapasTipoProceso");
                    if (etapasTipoProcesoId != null && ((Boolean)(etapaTipoResponse = this.backendServicePort.forwardRequest("/etapas-tipo-proceso/" + etapasTipoProcesoId, "GET", null, token)).get("success")).booleanValue()) {
                        Map<String, Object> etapaDetalleResponse;
                        Map<String, Object> etapaTipo = (Map<String, Object>)etapaTipoResponse.get("data");
                        String etapaId = (String)etapaTipo.get("idEtapa");
                        if (etapaId != null && ((Boolean)(etapaDetalleResponse = this.backendServicePort.forwardRequest("/etapas/" + etapaId, "GET", null, token)).get("success")).booleanValue()) {
                            Map<String, Object> etapaDetalle = (Map<String, Object>)etapaDetalleResponse.get("data");
                            etapaDTO.setNombreEtapa((String)etapaDetalle.get("nombreEtapa"));
                        }
                        etapaDTO.setOrden((Integer)etapaTipo.get("orden"));
                        etapaDTO.setDuracionDias((Integer)etapaTipo.get("duracionDias"));
                    }
                    etapaDTO.setCampos(this.getCamposDeEtapa(casoId, etapasTipoProcesoId, token));
                    etapaDTO.setDocumentos(this.getDocumentosDeEtapa((String)etapa.get("idEtapaCaso"), token));
                    etapasConCampos.add(etapaDTO);
                }
            }
            etapasConCampos.sort((e1, e2) -> {
                Integer orden1 = e1.getOrden();
                Integer orden2 = e2.getOrden();
                if (orden1 == null && orden2 == null) {
                    return 0;
                }
                if (orden1 == null) {
                    return 1;
                }
                if (orden2 == null) {
                    return -1;
                }
                return orden1.compareTo(orden2);
            });
        }
        catch (Exception exception) {
            // empty catch block
        }
        return etapasConCampos;
    }

    private List<CampoConValorDTO> getCamposDeEtapa(String casoId, String etapasTipoProcesoId, String token) {
        ArrayList<CampoConValorDTO> campos = new ArrayList<CampoConValorDTO>();
        try {
            Map<String, Object> camposResponse = this.backendServicePort.forwardRequest("/campos-etapa/etapa-tipo-proceso/" + etapasTipoProcesoId, "GET", null, token);
            if (((Boolean)camposResponse.get("success")).booleanValue() && camposResponse.get("data") != null) {
                List<Map<String, Object>> camposList = (List<Map<String, Object>>)camposResponse.get("data");
                for (Map<String, Object> campoEtapa : camposList) {
                    CampoConValorDTO campoDTO;
                    block9: {
                        Map<String, Object> campoResponse;
                        campoDTO = new CampoConValorDTO();
                        String campoEtapaId = (String)campoEtapa.get("idCampoEtapa");
                        String campoId = (String)campoEtapa.get("idCampo");
                        campoDTO.setIdCampoEtapa(campoEtapaId);
                        campoDTO.setObligatorio((String)campoEtapa.get("obligatorio"));
                        campoDTO.setOrden((Integer)campoEtapa.get("orden"));
                        campoDTO.setTamanioInput((String)campoEtapa.get("tamanioInput"));
                        String rolResponsableId = (String)campoEtapa.get("idRolResponsable");
                        if (rolResponsableId != null) {
                            campoDTO.setRolResponsable(this.getRolNombre(rolResponsableId, token));
                        }
                        if (campoId != null && ((Boolean)(campoResponse = this.backendServicePort.forwardRequest("/campos/" + campoId, "GET", null, token)).get("success")).booleanValue()) {
                            Map<String, Object> campo = (Map<String, Object>)campoResponse.get("data");
                            campoDTO.setNombreCampo((String)campo.get("nombreCampo"));
                            campoDTO.setTipoDato((String)campo.get("tipoDato"));
                            campoDTO.setLongitudMaxima((Integer)campo.get("longitudMaxima"));
                            campoDTO.setValoresPermitidos((String)campo.get("valoresPermitidos"));
                        }
                        try {
                            Map<String, Object> valoresResponse = this.backendServicePort.forwardRequest("/valores-campos-etapa/caso/" + casoId, "GET", null, token);
                            if (!((Boolean)valoresResponse.get("success")).booleanValue() || valoresResponse.get("data") == null) break block9;
                            List<Map<String, Object>> valores = (List<Map<String, Object>>)valoresResponse.get("data");
                            for (Map<String, Object> valor : valores) {
                                if (!campoEtapaId.equals(valor.get("idCamposEtapa"))) continue;
                                campoDTO.setIdValor((String)valor.get("idValor"));
                                campoDTO.setValor((String)valor.get("valor"));
                                break;
                            }
                        }
                        catch (Exception exception) {
                            // empty catch block
                        }
                    }
                    campos.add(campoDTO);
                }
            }
            campos.sort((c1, c2) -> {
                Integer orden1 = c1.getOrden();
                Integer orden2 = c2.getOrden();
                if (orden1 == null && orden2 == null) {
                    return 0;
                }
                if (orden1 == null) {
                    return 1;
                }
                if (orden2 == null) {
                    return -1;
                }
                return orden1.compareTo(orden2);
            });
        }
        catch (Exception exception) {
            // empty catch block
        }
        return campos;
    }

    private List<DocumentoEtapaDTO> getDocumentosDeEtapa(String etapaCasoId, String token) {
        ArrayList<DocumentoEtapaDTO> documentos = new ArrayList<DocumentoEtapaDTO>();
        try {
            Map<String, Object> response = this.backendServicePort.forwardRequest("/documentos-etapa/etapa-caso/" + etapaCasoId, "GET", null, token);
            if (((Boolean)response.get("success")).booleanValue() && response.get("data") != null) {
                List<Map<String, Object>> documentosList = (List<Map<String, Object>>)response.get("data");
                for (Map<String, Object> documento : documentosList) {
                    DocumentoEtapaDTO info = new DocumentoEtapaDTO();
                    info.setIdDocumentoEtapa((String)documento.get("idDocumentoEtapa"));
                    info.setNombreDocumento((String)documento.get("nombreDocumento"));
                    info.setTipoDocumento((String)documento.get("tipoDocumento"));
                    info.setUrlS3((String)documento.get("urlS3"));
                    info.setTamanioArchivo((Long)documento.get("tamanioArchivo"));
                    info.setVersion((Integer)documento.get("version"));
                    documentos.add(info);
                }
            }
        }
        catch (Exception exception) {
            // empty catch block
        }
        return documentos;
    }

    private LocalDate parseDate(Object dateObj) {
        if (dateObj == null) {
            return null;
        }
        try {
            return LocalDate.parse(dateObj.toString());
        }
        catch (Exception e) {
            return null;
        }
    }

    private BigDecimal parseBigDecimal(Object value) {
        if (value == null) {
            return null;
        }
        try {
            return new BigDecimal(value.toString());
        }
        catch (Exception e) {
            return null;
        }
    }

    private Long parseLong(Object value) {
        if (value == null) {
            return null;
        }
        try {
            if (value instanceof Number) {
                return ((Number) value).longValue();
            }
            return Long.valueOf(value.toString());
        }
        catch (Exception e) {
            return null;
        }
    }

    private String getRolNombre(String rolId, String token) {
        if (rolId != null) {
            switch (rolId) {
                case "1": {
                    return "ADMIN";
                }
                case "2": {
                    return "ABOGADO_INTERNO";
                }
                case "3": {
                    return "ABOGADO_EXTERNO";
                }
            }
            return "ABOGADO_EXTERNO";
        }
        return null;
    }
}


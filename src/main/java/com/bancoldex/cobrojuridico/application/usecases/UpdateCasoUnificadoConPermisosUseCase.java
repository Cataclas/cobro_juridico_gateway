/*
 * Decompiled with CFR 0.152.
 * 
 * Could not load the following classes:
 *  org.slf4j.Logger
 *  org.slf4j.LoggerFactory
 *  org.springframework.stereotype.Service
 *  org.springframework.web.multipart.MultipartFile
 */
package com.bancoldex.cobrojuridico.application.usecases;

import com.bancoldex.cobrojuridico.application.dtos.UpdateCasoUnificadoDTO;
import com.bancoldex.cobrojuridico.application.ports.BackendServicePort;
import com.bancoldex.cobrojuridico.infrastructure.clients.SecurityApiClient;
import com.bancoldex.cobrojuridico.infrastructure.services.S3Service;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

@Service
public class UpdateCasoUnificadoConPermisosUseCase {
    private static final Logger LOG = LoggerFactory.getLogger(UpdateCasoUnificadoConPermisosUseCase.class);
    private final BackendServicePort backendServicePort;
    private final S3Service s3Service;
    private final SecurityApiClient securityApiClient;

    public UpdateCasoUnificadoConPermisosUseCase(BackendServicePort backendServicePort, S3Service s3Service, SecurityApiClient securityApiClient) {
        this.backendServicePort = backendServicePort;
        this.s3Service = s3Service;
        this.securityApiClient = securityApiClient;
    }

    public Map<String, Object> execute(String idCaso, UpdateCasoUnificadoDTO updateDTO, List<String> userRoles, String userId, List<MultipartFile> archivos, String userToken) {
        HashMap<String, Object> result = new HashMap<String, Object>();
        try {
            LOG.info("Iniciando actualizaci\u00f3n unificada del caso: {} por usuario: {}", (Object)idCaso, (Object)userId);
            if (!this.hasPermissionToUpdate(userRoles)) {
                result.put("success", false);
                result.put("message", "No tiene permisos para actualizar casos");
                return result;
            }
            this.updateCasoPrincipal(idCaso, updateDTO);
            if (this.isAdminOrInternal(userRoles)) {
                this.updateEntidadesRelacionadas(idCaso, updateDTO);
            }
            this.updateEtapasConPermisos(updateDTO, userRoles, userId);
            this.processDocuments(updateDTO, archivos, userId);
            result.put("success", true);
            result.put("message", "Caso actualizado exitosamente");
            LOG.info("Caso {} actualizado exitosamente", (Object)idCaso);
        }
        catch (Exception e) {
            LOG.error("Error al actualizar caso {}: {}", new Object[]{idCaso, e.getMessage(), e});
            result.put("success", false);
            result.put("message", "Error al actualizar caso: " + e.getMessage());
        }
        return result;
    }

    private boolean hasPermissionToUpdate(List<String> userRoles) {
        return userRoles.contains("ROLE_ADMIN") || userRoles.contains("ROLE_ABOGADO_INTERNO") || userRoles.contains("ROLE_ABOGADO_EXTERNO") || userRoles.contains("ADMIN") || userRoles.contains("ABOGADO_INTERNO") || userRoles.contains("ABOGADO_EXTERNO");
    }

    private boolean isAdminOrInternal(List<String> userRoles) {
        return userRoles.contains("ROLE_ADMIN") || userRoles.contains("ROLE_ABOGADO_INTERNO") || userRoles.contains("ADMIN") || userRoles.contains("ABOGADO_INTERNO");
    }

    private boolean isAbogadoExterno(List<String> userRoles) {
        return userRoles.contains("ROLE_ABOGADO_EXTERNO") || userRoles.contains("ABOGADO_EXTERNO");
    }

    private void updateCasoPrincipal(String idCaso, UpdateCasoUnificadoDTO updateDTO) {
        try {
            HashMap<String, Object> casoData = new HashMap<String, Object>();
            if (updateDTO.getGrupo() != null) {
                casoData.put("grupo", updateDTO.getGrupo());
            }
            if (updateDTO.getJurisdiccion() != null) {
                casoData.put("jurisdiccion", updateDTO.getJurisdiccion());
            }
            if (updateDTO.getDescripcionActivo() != null) {
                casoData.put("descripcionActivo", updateDTO.getDescripcionActivo());
            }
            if (updateDTO.getValPretensiones() != null) {
                casoData.put("valPretensiones", updateDTO.getValPretensiones());
            }
            if (updateDTO.getValProvision() != null) {
                casoData.put("valProvision", updateDTO.getValProvision());
            }
            if (updateDTO.getValContingencia() != null) {
                casoData.put("valContingencia", updateDTO.getValContingencia());
            }
            if (updateDTO.getCastigado() != null) {
                casoData.put("castigado", updateDTO.getCastigado());
            }
            if (updateDTO.getCalificacionRiesgo() != null) {
                casoData.put("calificacionRiesgo", updateDTO.getCalificacionRiesgo());
            }
            if (updateDTO.getIndice() != null) {
                casoData.put("indice", updateDTO.getIndice());
            }
            if (updateDTO.getObservaciones() != null) {
                casoData.put("observaciones", updateDTO.getObservaciones());
            }
            if (updateDTO.getEstadoInventario() != null) {
                casoData.put("estadoInventario", updateDTO.getEstadoInventario());
            }
            if (updateDTO.getFechaEstadoProceso() != null) {
                casoData.put("fechaEstadoProceso", updateDTO.getFechaEstadoProceso());
            }
            if (updateDTO.getFechaAdmisionConcursal() != null) {
                casoData.put("fechaAdmisionConcursal", updateDTO.getFechaAdmisionConcursal());
            }
            if (updateDTO.getEntidadEncargada() != null) {
                casoData.put("entidadEncargada", updateDTO.getEntidadEncargada());
            }
            if (updateDTO.getNumeroExpediente() != null) {
                casoData.put("numeroExpediente", updateDTO.getNumeroExpediente());
            }
            if (updateDTO.getValorCertificacionCartera() != null) {
                casoData.put("valorCertificacionCartera", updateDTO.getValorCertificacionCartera());
            }
            if (updateDTO.getJuzgadoInicial() != null) {
                casoData.put("juzgadoInicial", updateDTO.getJuzgadoInicial());
            }
            if (updateDTO.getJuzgadoActual() != null) {
                casoData.put("juzgadoActual", updateDTO.getJuzgadoActual());
            }
            if (updateDTO.getNumeroProceso() != null) {
                casoData.put("numeroProceso", updateDTO.getNumeroProceso());
            }
            if (updateDTO.getEstadoRama() != null) {
                casoData.put("estadoRama", updateDTO.getEstadoRama());
            }
            if (updateDTO.getNumeroEkogui() != null) {
                casoData.put("numeroEkogui", updateDTO.getNumeroEkogui());
            }
            if (updateDTO.getFechaMandamientoAdmision() != null) {
                casoData.put("fechaMandamientoPago", updateDTO.getFechaMandamientoAdmision());
            }
            if (!casoData.isEmpty()) {
                this.backendServicePort.updateCaso(idCaso, casoData);
                LOG.info("Caso principal actualizado: {}", (Object)idCaso);
            }
        }
        catch (Exception e) {
            LOG.error("Error al actualizar caso principal: {}", (Object)e.getMessage());
            throw new RuntimeException("Error al actualizar caso principal: " + e.getMessage());
        }
    }

    private void updateEntidadesRelacionadas(String idCaso, UpdateCasoUnificadoDTO updateDTO) {
        try {
            if (updateDTO.getAvalistas() != null) {
                for (UpdateCasoUnificadoDTO.AvalistaDTO avalista : updateDTO.getAvalistas()) {
                    String newAvalistaId = this.backendServicePort.createAvalista(avalista);
                    this.backendServicePort.associateAvalistaToCaso(idCaso, newAvalistaId);
                }
            }
            if (updateDTO.getContratos() != null) {
                for (UpdateCasoUnificadoDTO.ContratoDTO contrato : updateDTO.getContratos()) {
                    String newContratoId = this.backendServicePort.createContrato(contrato);
                    this.backendServicePort.associateContratoToCaso(idCaso, newContratoId);
                }
            }
            LOG.info("Entidades relacionadas actualizadas para caso: {}", (Object)idCaso);
        }
        catch (Exception e) {
            LOG.error("Error al actualizar entidades relacionadas: {}", (Object)e.getMessage());
            throw new RuntimeException("Error al actualizar entidades relacionadas: " + e.getMessage());
        }
    }

    private void updateEtapasConPermisos(UpdateCasoUnificadoDTO updateDTO, List<String> userRoles, String userId) {
        if (updateDTO.getEtapasConCampos() == null) {
            return;
        }
        try {
            for (UpdateCasoUnificadoDTO.EtapaCasoDTO etapa : updateDTO.getEtapasConCampos()) {
                this.updateEtapaCaso(etapa);
                if (etapa.getCampos() == null) continue;
                this.updateCamposConPermisos(etapa.getCampos(), userRoles, userId);
            }
            LOG.info("Etapas actualizadas con validaci\u00f3n de permisos");
        }
        catch (Exception e) {
            LOG.error("Error al actualizar etapas: {}", (Object)e.getMessage());
            throw new RuntimeException("Error al actualizar etapas: " + e.getMessage());
        }
    }

    private void updateEtapaCaso(UpdateCasoUnificadoDTO.EtapaCasoDTO etapa) {
        HashMap<String, Object> etapaData = new HashMap<String, Object>();
        if (etapa.getObservacion() != null) {
            etapaData.put("observacion", etapa.getObservacion());
        }
        if (!etapaData.isEmpty()) {
            this.backendServicePort.updateEtapaCaso(etapa.getIdEtapaCaso(), etapaData);
        }
    }

    private void updateCamposConPermisos(List<UpdateCasoUnificadoDTO.CampoDTO> campos, List<String> userRoles, String userId) {
        for (UpdateCasoUnificadoDTO.CampoDTO campo : campos) {
            if (this.canUpdateField(campo, userRoles)) {
                HashMap<String, Object> campoData = new HashMap<String, Object>();
                campoData.put("valor", campo.getValor());
                this.backendServicePort.updateValorCampoEtapa(campo.getIdValor(), campoData);
                LOG.debug("Campo actualizado: {} por usuario con roles: {}", (Object)campo.getIdValor(), userRoles);
                continue;
            }
            LOG.warn("Usuario sin permisos para actualizar campo: {} con rolResponsable: {}", (Object)campo.getIdValor(), (Object)campo.getRolResponsable());
        }
    }

    private boolean canUpdateField(UpdateCasoUnificadoDTO.CampoDTO campo, List<String> userRoles) {
        if (this.isAdminOrInternal(userRoles)) {
            return true;
        }
        if (this.isAbogadoExterno(userRoles)) {
            return "ABOGADO_EXTERNO".equals(campo.getRolResponsable());
        }
        return false;
    }

    private void processDocuments(UpdateCasoUnificadoDTO updateDTO, List<MultipartFile> archivos, String userToken) {
        if (updateDTO.getEtapasConCampos() == null) {
            return;
        }
        try {
            for (UpdateCasoUnificadoDTO.EtapaCasoDTO etapa : updateDTO.getEtapasConCampos()) {
                if (etapa.getDocumentos() == null) continue;
                this.processDocumentsForEtapa(etapa, archivos, userToken);
            }
            LOG.info("Documentos procesados exitosamente");
        }
        catch (Exception e) {
            LOG.error("Error al procesar documentos: {}", (Object)e.getMessage());
            throw new RuntimeException("Error al procesar documentos: " + e.getMessage());
        }
    }

    private void processDocumentsForEtapa(UpdateCasoUnificadoDTO.EtapaCasoDTO etapa, List<MultipartFile> archivos, String userToken) {
        System.out.println("\ud83d\udcc4 === PROCESANDO DOCUMENTOS PARA ETAPA: " + etapa.getIdEtapaCaso() + " ===");
        System.out.println("\ud83d\udcc4 N\u00famero de documentos DTO: " + etapa.getDocumentos().size());
        System.out.println("\ud83d\udcc4 N\u00famero de archivos multipart: " + (archivos != null ? archivos.size() : 0));
        for (int i = 0; i < etapa.getDocumentos().size(); ++i) {
            UpdateCasoUnificadoDTO.DocumentoDTO documento = etapa.getDocumentos().get(i);
            System.out.println("\ud83d\udcc4 Procesando documento " + i + ":");
            System.out.println("\ud83d\udcc4   - archivoKey: " + documento.getArchivoKey());
            System.out.println("\ud83d\udcc4   - operacion: " + documento.getOperacion());
            System.out.println("\ud83d\udcc4   - isNuevoDocumento: " + documento.isNuevoDocumento());
            System.out.println("\ud83d\udcc4   - tieneArchivoKey: " + documento.tieneArchivoKey());
            try {
                if ("DELETE".equals(documento.getOperacion()) && documento.getIdDocumento() != null) {
                    System.out.println("\ud83d\udcc4 Eliminando documento: " + documento.getIdDocumento());
                    LOG.info("Documento eliminado: {} de etapa: {}", (Object)documento.getIdDocumento(), (Object)etapa.getIdEtapaCaso());
                    continue;
                }
                if (documento.isNuevoDocumento() && documento.tieneArchivoKey() && archivos != null) {
                    System.out.println("\ud83d\udcc4 Buscando archivo para archivoKey: " + documento.getArchivoKey());
                    MultipartFile archivo = archivos.get(i < archivos.size() ? i : 0);
                    System.out.println("\ud83d\udcc4 Archivo encontrado: " + archivo.getOriginalFilename() + " (" + archivo.getSize() + " bytes)");
                    if (archivo != null && !archivo.isEmpty()) {
                        String timestamp = String.valueOf(System.currentTimeMillis());
                        String nombreUnico = etapa.getIdEtapaCaso() + "_" + timestamp + "_" + archivo.getOriginalFilename();
                        System.out.println("\ud83d\udcc4 Subiendo archivo a S3...");
                        String folder = "casos/" + etapa.getIdEtapaCaso();
                        String s3Url = this.s3Service.uploadFile(archivo, folder);
                        System.out.println("\ud83d\udcc4 Archivo subido a S3: " + s3Url);
                        System.out.println("\ud83d\udcc4 Creando registro en BD...");
                        HashMap<String, Object> documentoData = new HashMap<String, Object>();
                        documentoData.put("idEtapaCaso", etapa.getIdEtapaCaso());
                        documentoData.put("nombreDocumento", nombreUnico);
                        documentoData.put("tipoDocumento", documento.getTipoArchivo());
                        documentoData.put("urlS3", s3Url);
                        documentoData.put("tamanioArchivo", archivo.getSize());
                        documentoData.put("hashArchivo", "generated_hash");
                        documentoData.put("version", 1);
                        System.out.println("\ud83d\udcc4 Datos enviados al backend: " + String.valueOf(documentoData));
                        String appToken = this.securityApiClient.getApplicationToken();
                        if (appToken == null) {
                            throw new RuntimeException("Error al obtener token de aplicaci\u00f3n");
                        }
                        this.backendServicePort.forwardRequest("/documentos/etapa/" + etapa.getIdEtapaCaso(), "POST", documentoData, appToken);
                        System.out.println("\ud83d\udcc4 Documento creado en BD exitosamente");
                        LOG.info("Documento creado: {} para etapa: {}", (Object)nombreUnico, (Object)etapa.getIdEtapaCaso());
                        continue;
                    }
                    System.out.println("\ud83d\udeab Archivo vac\u00edo o nulo");
                    continue;
                }
                System.out.println("\ud83d\udeab Documento no cumple condiciones para procesamiento");
                continue;
            }
            catch (Exception e) {
                System.err.println("\ud83d\udeab ERROR procesando documento: " + e.getMessage());
                e.printStackTrace();
                LOG.error("Error al procesar documento: {}", (Object)e.getMessage());
            }
        }
        System.out.println("\ud83d\udcc4 === FIN PROCESAMIENTO DOCUMENTOS ===");
    }

    private MultipartFile findArchivoByKey(List<MultipartFile> archivos, String archivoKey) {
        if (archivos == null || archivoKey == null) {
            return null;
        }
        for (MultipartFile archivo : archivos) {
            if (archivo.getOriginalFilename() == null || !archivo.getOriginalFilename().contains(archivoKey)) continue;
            return archivo;
        }
        return null;
    }
}


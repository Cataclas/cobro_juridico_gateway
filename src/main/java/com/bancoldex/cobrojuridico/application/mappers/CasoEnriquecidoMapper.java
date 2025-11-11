package com.bancoldex.cobrojuridico.application.mappers;

import com.bancoldex.cobrojuridico.application.dtos.AbogadoExternoDTO;
import com.bancoldex.cobrojuridico.application.dtos.AvalistaDTO;
import com.bancoldex.cobrojuridico.application.dtos.CasoEnriquecidoDTO;
import com.bancoldex.cobrojuridico.application.dtos.ContraparteDTO;
import com.bancoldex.cobrojuridico.application.dtos.ContratoDTO;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;
import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Component
public class CasoEnriquecidoMapper {
    private static final DateTimeFormatter DATE_FORMATTER = DateTimeFormatter.ofPattern("yyyy-MM-dd");
    private final LocationEnrichmentMapper locationMapper;

    public CasoEnriquecidoMapper(LocationEnrichmentMapper locationMapper) {
        this.locationMapper = locationMapper;
    }

    public CasoEnriquecidoDTO mapToCasoEnriquecido(Map<String, Object> caso) {
        if (caso == null) {
            return null;
        }
        CasoEnriquecidoDTO dto = new CasoEnriquecidoDTO();
        dto.setIdCaso(getString(caso, "idCaso"));
        dto.setNumCaso(getLong(caso, "numCaso"));
        dto.setIdTipoProceso(getString(caso, "idTipoProceso"));
        dto.setGrupo(getString(caso, "grupo"));
        dto.setJurisdiccion(getString(caso, "jurisdiccion"));
        dto.setAccion(getString(caso, "accion"));
        dto.setDescripcionActivo(getString(caso, "descripcionActivo"));
        dto.setFechaRadicacionInterna(parseDate(getString(caso, "fechaRadicacionInterna")));
        dto.setFechaEnvioAbogadoExterno(parseDate(getString(caso, "fechaEnvioAbogadoExterno")));
        dto.setEstado(getString(caso, "estado"));
        dto.setValorPretensiones(getBigDecimal(caso, "valorPretensiones"));
        dto.setValorProvision(getBigDecimal(caso, "valorProvision"));
        dto.setValorContingencia(getBigDecimal(caso, "valorContingencia"));
        dto.setCastigado(getString(caso, "castigado"));
        dto.setCalificacionRiesgo(getString(caso, "calificacionRiesgo"));
        dto.setIndice(getInteger(caso, "indice"));
        dto.setIdCiudad(getString(caso, "idCiudad"));
        dto.setObservaciones(getString(caso, "observaciones"));
        dto.setContraparte(mapContraparte(caso.get("contraparte")));
        dto.setAbogadoExterno(mapAbogadoExterno(caso.get("abogadoExterno")));
        dto.setAvalistas(mapAvalistas(caso.get("avalistas")));
        dto.setContratos(mapContratos(caso.get("contratos")));
        locationMapper.enrichCasoWithLocation(dto);
        return dto;
    }

    public List<CasoEnriquecidoDTO> mapToCasosEnriquecidos(List<Map<String, Object>> casos) {
        if (casos == null) {
            return new ArrayList<>();
        }
        List<CasoEnriquecidoDTO> dtos = new ArrayList<>();
        for (Map<String, Object> caso : casos) {
            CasoEnriquecidoDTO dto = mapToCasoEnriquecido(caso);
            if (dto != null) {
                dtos.add(dto);
            }
        }
        return dtos;
    }

    private ContraparteDTO mapContraparte(Object contraparteObj) {
        if (!(contraparteObj instanceof Map)) {
            return null;
        }
        @SuppressWarnings("unchecked")
        Map<String, Object> contraparte = (Map<String, Object>) contraparteObj;
        ContraparteDTO dto = new ContraparteDTO();
        dto.setIdContraparte(getString(contraparte, "idContraparte"));
        dto.setTipoIdentificacion(getString(contraparte, "tipoIdentificacion"));
        dto.setNumIdentificacion(getString(contraparte, "numIdentificacion"));
        dto.setRazonSocial(getString(contraparte, "razonSocial"));
        dto.setNombreCompleto(getString(contraparte, "nombreCompleto"));
        return dto;
    }

    private AbogadoExternoDTO mapAbogadoExterno(Object abogadoObj) {
        if (!(abogadoObj instanceof Map)) {
            return null;
        }
        @SuppressWarnings("unchecked")
        Map<String, Object> abogado = (Map<String, Object>) abogadoObj;
        AbogadoExternoDTO dto = new AbogadoExternoDTO();
        dto.setIdAbogadoExterno(getString(abogado, "idAbogadoExterno"));
        dto.setTipoIdentificacion(getString(abogado, "tipoIdentificacion"));
        dto.setNumIdentificacion(getString(abogado, "numIdentificacion"));
        dto.setNumTarjetaProfesional(getString(abogado, "numTarjetaProfesional"));
        dto.setGenero(getString(abogado, "genero"));
        dto.setTelefono(getString(abogado, "telefono"));
        dto.setDireccion(getString(abogado, "direccion"));
        return dto;
    }

    @SuppressWarnings("unchecked")
    private List<AvalistaDTO> mapAvalistas(Object avalistasObj) {
        if (!(avalistasObj instanceof List)) {
            return new ArrayList<>();
        }
        List<Map<String, Object>> avalistas = (List<Map<String, Object>>) avalistasObj;
        List<AvalistaDTO> dtos = new ArrayList<>();
        for (Map<String, Object> avalista : avalistas) {
            AvalistaDTO dto = new AvalistaDTO();
            dto.setIdAvalista(getString(avalista, "idAvalista"));
            dto.setTipoIdentificacion(getString(avalista, "tipoIdentificacion"));
            dto.setNumIdentificacion(getString(avalista, "numIdentificacion"));
            dto.setRazonSocial(getString(avalista, "razonSocial"));
            dto.setNombreCompleto(getString(avalista, "nombreCompleto"));
            dtos.add(dto);
        }
        return dtos;
    }

    @SuppressWarnings("unchecked")
    private List<ContratoDTO> mapContratos(Object contratosObj) {
        if (!(contratosObj instanceof List)) {
            return new ArrayList<>();
        }
        List<Map<String, Object>> contratos = (List<Map<String, Object>>) contratosObj;
        List<ContratoDTO> dtos = new ArrayList<>();
        for (Map<String, Object> contrato : contratos) {
            ContratoDTO dto = new ContratoDTO();
            dto.setIdContrato(getString(contrato, "idContrato"));
            dto.setNumContrato(getString(contrato, "numContrato"));
            dto.setClaseContrato(getString(contrato, "claseContrato"));
            dtos.add(dto);
        }
        return dtos;
    }

    private String getString(Map<String, Object> map, String key) {
        Object value = map.get(key);
        return value != null ? value.toString() : null;
    }

    private Integer getInteger(Map<String, Object> map, String key) {
        Object value = map.get(key);
        if (value == null) {
            return null;
        }
        if (value instanceof Integer) {
            return (Integer) value;
        }
        try {
            return Integer.valueOf(value.toString());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private Long getLong(Map<String, Object> map, String key) {
        Object value = map.get(key);
        if (value == null) {
            return null;
        }
        if (value instanceof Long) {
            return (Long) value;
        }
        if (value instanceof Number) {
            return ((Number) value).longValue();
        }
        try {
            return Long.valueOf(value.toString());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private BigDecimal getBigDecimal(Map<String, Object> map, String key) {
        Object value = map.get(key);
        if (value == null) {
            return null;
        }
        if (value instanceof BigDecimal) {
            return (BigDecimal) value;
        }
        if (value instanceof Number) {
            return BigDecimal.valueOf(((Number) value).doubleValue());
        }
        try {
            return new BigDecimal(value.toString());
        } catch (NumberFormatException e) {
            return null;
        }
    }

    private LocalDate parseDate(String dateStr) {
        if (dateStr == null || dateStr.trim().isEmpty()) {
            return null;
        }
        try {
            return LocalDate.parse(dateStr, DATE_FORMATTER);
        } catch (Exception e) {
            return null;
        }
    }
}
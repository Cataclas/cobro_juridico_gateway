package com.bancoldex.cobrojuridico.application.dtos;

import com.fasterxml.jackson.annotation.JsonInclude;
import io.swagger.v3.oas.annotations.media.Schema;
import java.math.BigDecimal;
import java.time.LocalDate;

/**
 * DTO para FNG en respuesta enriquecida.
 * 
 * @author Equipo de Desarrollo
 * @version 1.0.0
 */
@JsonInclude(JsonInclude.Include.NON_NULL)
@Schema(description = "Datos de FNG")
public class FNGEnriquecidoDTO {

    @Schema(description = "ID del FNG")
    private String idFNG;

    @Schema(description = "Porcentaje de garantía")
    private BigDecimal porcentajeGarantia;

    @Schema(description = "Valor de garantía")
    private BigDecimal valorGarantia;

    @Schema(description = "Estado del FNG")
    private String estadoFNG;

    @Schema(description = "Fecha de vencimiento")
    private LocalDate fechaVencimiento;

    @Schema(description = "Fecha de cobro")
    private LocalDate fechaCobro;

    @Schema(description = "Fecha de pago")
    private LocalDate fechaPago;

    // Constructores
    public FNGEnriquecidoDTO() {}

    // Getters y Setters
    public String getIdFNG() { return idFNG; }
    public void setIdFNG(String idFNG) { this.idFNG = idFNG; }

    public BigDecimal getPorcentajeGarantia() { return porcentajeGarantia; }
    public void setPorcentajeGarantia(BigDecimal porcentajeGarantia) { this.porcentajeGarantia = porcentajeGarantia; }

    public BigDecimal getValorGarantia() { return valorGarantia; }
    public void setValorGarantia(BigDecimal valorGarantia) { this.valorGarantia = valorGarantia; }

    public String getEstadoFNG() { return estadoFNG; }
    public void setEstadoFNG(String estadoFNG) { this.estadoFNG = estadoFNG; }

    public LocalDate getFechaVencimiento() { return fechaVencimiento; }
    public void setFechaVencimiento(LocalDate fechaVencimiento) { this.fechaVencimiento = fechaVencimiento; }

    public LocalDate getFechaCobro() { return fechaCobro; }
    public void setFechaCobro(LocalDate fechaCobro) { this.fechaCobro = fechaCobro; }

    public LocalDate getFechaPago() { return fechaPago; }
    public void setFechaPago(LocalDate fechaPago) { this.fechaPago = fechaPago; }
}
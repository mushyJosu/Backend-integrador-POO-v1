/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.critlight.critlight.model;

import com.critlight.critlight.enums.EstadoReporte;
import com.critlight.critlight.enums.TipoReferencia;
import java.time.LocalDateTime;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

/**
 *
 * @author josue-mushy
 */
@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class Reporte {
    private Integer idReporte;
    private Integer idReportero;      // null si el usuario fue eliminado
    private Integer idReportado;      // null si el usuario fue eliminado
    private Integer idCategoriaReporte;
    private String detalles;
    private LocalDateTime fecha;
    private TipoReferencia tipoReferencia;
    private Integer idReferencia;
    private EstadoReporte estado;
    private Boolean alertado;
}

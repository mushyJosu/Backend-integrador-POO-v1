/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.critlight.critlight.model;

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

public class Sancion {
    private Integer idSancion;
    private Integer idSancionado;        // null si el usuario fue eliminado
    private Integer idAdmin;             // null si el admin fue eliminado
    private Integer nivelAviso;
    private LocalDateTime fechaFinVeto;  // null = ban permanente
    private Boolean baneado;
    private Integer idCategoriaReporte;
    private TipoReferencia tipoReferencia;
    private Integer idReferencia;
    private Boolean eliminarPublicacion;
    private LocalDateTime fecha;
}

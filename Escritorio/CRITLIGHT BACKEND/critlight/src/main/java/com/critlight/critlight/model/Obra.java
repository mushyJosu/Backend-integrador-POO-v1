/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.critlight.critlight.model;

import com.critlight.critlight.enums.TipoObra;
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

public class Obra {
    private Integer idObra;
    private TipoObra tipo;
    private String titulo;
    private String descripcion;
    private String imagenUrl;
    private LocalDateTime fechaSubida;
    private Integer vistas;
    private Boolean solicitudActiva;      // null si tipo=ordinaria
    private LocalDateTime fechaExpiracion; // null si tipo=ordinaria
    private Integer idTecnica;
    private Integer idCategoria;
    private Integer idUsuario;            // quien publicó la obra
}
    

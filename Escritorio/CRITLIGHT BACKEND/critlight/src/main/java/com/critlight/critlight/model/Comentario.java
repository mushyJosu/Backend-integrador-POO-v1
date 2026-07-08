/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.critlight.critlight.model;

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

public class Comentario {
    private Integer idComentario;
    private String comentario;
    private LocalDateTime fecha;
    private Integer idUsuario;   // null si el usuario fue eliminado
    private Integer idObra;      // null si el comentario es de una revisión
    private Integer idRevision;  // null si el comentario es de una obra
}

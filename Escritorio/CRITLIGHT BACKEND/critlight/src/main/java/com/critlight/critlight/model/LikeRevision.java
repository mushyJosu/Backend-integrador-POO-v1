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

public class LikeRevision {
    private Integer idUsuario;
    private Integer idRevision;
    private LocalDateTime fecha;
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.critlight.critlight.model;

import com.critlight.critlight.enums.Rol;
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

public class Usuario {
    private Integer id;
    private String nombre;
    private String email;
    private String passwordHash;  // nunca expongas esto en respuestas JSON
    private String fotoPerfil;
    private LocalDateTime fechaRegistro;
    private Rol rol;  
}

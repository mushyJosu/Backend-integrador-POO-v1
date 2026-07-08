/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.critlight.critlight.model;

/**
 *
 * @author josue-mushy
 */

public class CategoriaError{
    private Integer idCategoriaError;
    private String nombre;

public CategoriaError(){
    
}

public CategoriaError(Integer idCategoriaError, String nombre){
    this.idCategoriaError = idCategoriaError;
    this.nombre = nombre;
  }

public Integer getidCategoriaError(){

    return idCategoriaError;
}

public String getnombre(){
    return nombre;
}

public void setidCategoriaError(Integer idCategoriaError){ //no es valor 1 es el valor del parametro
    this.idCategoriaError = idCategoriaError;
}

public void setnombre (String nombre){ //no es josue es nombre del parametro
    this.nombre = nombre;
}

 // toString: representación legible del objeto
    @Override
    public String toString() {
        return "CategoriaError{" +
                "idCategoriaError=" + idCategoriaError +
                ", nombre='" + nombre + '\'' +
                '}';
    }

    // equals: compara solo por ID (consideramos que el ID es único)
    @Override
    public boolean equals(Object obj) {
        // Si es la misma instancia, son iguales
        if (this == obj) return true;

        // Si el otro objeto es null o de diferente clase, no son iguales
        if (obj == null || getClass() != obj.getClass()) return false;

        // Convertimos a CategoriaError
        CategoriaError that = (CategoriaError) obj;

        // Comparamos los IDs (si ambos son null, son iguales; si uno es null y otro no, no)
        if (idCategoriaError == null) {
            return that.idCategoriaError == null;
        }
        return idCategoriaError.equals(that.idCategoriaError);
    }

    // hashCode: consistente con equals (usa el mismo campo que equals)
    @Override
    public int hashCode() {
        return idCategoriaError != null ? idCategoriaError.hashCode() : 0;
    }
}


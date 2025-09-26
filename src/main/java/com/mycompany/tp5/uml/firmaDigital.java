/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5.uml;

/**
 *
 * @author Martin
 */
public class firmaDigital {
    
    private int codigoHash;
    private String fecha;
    private usuario1 usuario1; // agregacion 

    public firmaDigital(int codigoHash, String fecha, usuario1 usuario1) {
        this.codigoHash = codigoHash;
        this.fecha = fecha;
        this.usuario1= usuario1;
    }

    public int getCodigoHash() {
        return codigoHash;
    }

    public String getFecha() {
        return fecha;
    }

    public usuario1 getUsuario1() {
        return usuario1;
    }
    
    

}

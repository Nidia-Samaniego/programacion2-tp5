/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5.uml;

/**
 *
 * @author Martin
 */
public class pasaporte {
    
    private int numero;
    private String fechaEmision;
    private foto foto; // composicion
    private titular titular;  // asociacion

    public pasaporte(int numero, String fechaEmision , String imagen, String formato) {
        this.numero = numero;
        this.fechaEmision = fechaEmision;
        this.foto = new foto (imagen, formato);
    }

    public int getNumero() {
        return numero;
    }

    public String getFechaEmision() {
        return fechaEmision;
    }

    public foto getFoto() {
        return foto;
    }
    
    
    public titular getTitular() {
        return titular;
    }

    public void setTitular(titular titular) {
        this.titular = titular;
        
        if (titular.getPasaporte() != this) {
            titular.setPasaporte(this);
        }
    }
    
}

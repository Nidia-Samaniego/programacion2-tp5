/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5.uml;

/**
 *
 * @author Martin
 */
class computadora {
     private String marca;
     private int numeroSerie;
     private PlacaMadre PlacaMadre; // composicion
     private propietario propietario; // asociacion bidireccional

    public computadora(String marca, int numeroSerie, String modelo, int chipset ) {
        this.marca = marca;
        this.numeroSerie = numeroSerie;
        this.PlacaMadre = new PlacaMadre (modelo, chipset);
    }

    public String getMarca() {
        return marca;
    }

    public int getNumeroSerie() {
        return numeroSerie;
    }

    public PlacaMadre getPlacaMadre() {
        return PlacaMadre;
    }

    public propietario getPropietario() {
        return propietario;
    }

    public void setPropietario(propietario propietario) {
        this.propietario = propietario;
        
        if (propietario.getComputadora() != this) {
            propietario.setComputadora(this);
        }
    }
    
    
     
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5.uml;

/**
 *
 * @author Martin
 */
class propietario {
    
    private String nombre;
    private int dni;
    private computadora computadora; // asociacion con propietario - compu

    public propietario(String nombre, int dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDni() {
        return dni;
    }

    public computadora getComputadora() {
        return computadora;
    }

    public void setComputadora(computadora computadora) {
        this.computadora = computadora;
        
        if (computadora.getPropietario() != this) {
            computadora.setPropietario(this);
        }
    }
    
    
    
    
}

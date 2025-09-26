/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5.uml;

/**
 *
 * @author Martin
 */
class titular {
    
    private String nombre;
    private int dni;
    private pasaporte pasaporte; // referencia al pasaporte asociado
    //

    public titular(String nombre, int dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDni() {
        return dni;
    }

    public pasaporte getPasaporte() {
        return pasaporte;
    }
    
    
    public void setPasaporte(pasaporte pasaporte) {
        this.pasaporte = pasaporte;
        if (pasaporte.getTitular() != this) {
            pasaporte.setTitular(this);
        }
    }
    
    
}

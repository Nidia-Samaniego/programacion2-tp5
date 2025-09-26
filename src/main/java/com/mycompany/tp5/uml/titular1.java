/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5.uml;

/**
 *
 * @author Martin
 */
class titular1 {
    private String nombre;
    private int dni;
    private cuentaBanco cuentaBanco; // asociacion titular- banco

    public titular1(String nombre, int dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDni() {
        return dni;
    }

    public cuentaBanco getCuentaBanco() {
        return cuentaBanco;
    }

    public void setCuentaBanco(cuentaBanco cuentaBanco) {
        this.cuentaBanco = cuentaBanco;
    }
    
    
    
}

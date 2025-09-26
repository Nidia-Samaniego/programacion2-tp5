/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5.uml;

/**
 *
 * @author Martin
 */
class usuario {
    
    private String nombre;
    private int dni; 
    private celular celular; // referencia al celular-equipo

    public usuario(String nombre, int dni) {
        this.nombre = nombre;
        this.dni = dni;
    }

    public String getNombre() {
        return nombre;
    }

    public int getDni() {
        return dni;
    }

    public usuario(celular celular) {
        this.celular = celular;
    }
    
    public celular getCeluar() {
        return celular;
    }
    
    public void setCelular (celular celular) {
        this.celular= celular;
    }
   }


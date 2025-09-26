/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5.uml;

/**
 *
 * @author Martin
 */
class vehiculo {
    
    private String patente;
    private String modelo;
    private motor motor; // agregacion
    private conductor conductor; // asociacion bidireccional

    public vehiculo(String patente, String modelo, motor motor) {
        this.patente = patente;
        this.modelo = modelo;
        this.motor = motor;
    }

    public String getPatente() {
        return patente;
    }

    public String getModelo() {
        return modelo;
    }

    public conductor getConductor() {
        return conductor;
    }

    public void setConductor(conductor conductor) {
        this.conductor = conductor;
    }
    
    public void datosVehiculo(){
        if (conductor != null) {
            System.out.println("Patente: " + patente);
            System.out.println("Modelo: " + modelo);
            System.out.println("Motor: " + motor.getTipo() + " Nro.Serie: " + motor.getNumeroSerie());
        } else {
            System.out.println(" No se encontraron datos");
        }
    }
}

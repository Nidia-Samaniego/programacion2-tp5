/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5.uml;

/**
 *
 * @author Martin
 */
class celular {
 
    int imei;
    private String marca;
    private String modelo;
    private Bateria bateria; // agregacion 
    private usuario usuario; // asociacion

    public celular(int imei, String marca, String modelo, Bateria bateria) {
        this.imei = imei;
        this.marca = marca;
        this.modelo = modelo;
        this.bateria = bateria;
    }

    public int getImei() {
        return imei;
    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public Bateria getBateria() {
        return bateria;
    }

    public celular(usuario usuario) {
        this.usuario = usuario;
    }
    
    public usuario getUsuario() {
        return usuario;
    }
    
    public void setUsuario(usuario usuario) {
        this.usuario = usuario;
        }
    
    public void mostrarCelular() {
        
    System.out.println("Datos del equipo : ");
    System.out.println("Imei: " + imei );
    System.out.println("Marca : " + marca);
    System.out.println("Bateria : " + "modelo " + bateria.getModelo() + ", capacidad " + bateria.getCapacidad());
    if (usuario != null) {
            System.out.println("Usuario: " + usuario.getNombre() + ", DNI: " + usuario.getDni());
        } else {
            System.out.println("No tiene usuario asignado.");
        }
}
    
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5.uml;

/**
 *
 * @author Martin
 */
class reserva {
    private String fecha;
    private String hora;
    private mesa mesa; // agregacion
    private cliente1 cliente1; //asociacion 1 1 

    public reserva(String fecha, String hora, mesa mesa) {
        this.fecha = fecha;
        this.hora = hora;
        this.mesa = mesa;
    }

    public String getFecha() {
        return fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setCliente1(cliente1 cliente1) {
        this.cliente1 = cliente1;
    }
    
    public void mostrarReserva () {
        if (cliente1 != null) {
            System.out.println("Fecha: " + fecha);
            System.out.println("Hora: " + hora);
            System.out.println("Mesa: " + mesa.getNumero() + " Capacidad " + mesa.getCapacidad());
            System.out.println("Cliente: " + cliente1.getNombre() + " Telefono: " + cliente1.getTelefono());
        } else {
            System.out.println( fecha + " Disponible" + " Mesa: " + mesa.getNumero() + " Disponible");
        }
    }
    
}


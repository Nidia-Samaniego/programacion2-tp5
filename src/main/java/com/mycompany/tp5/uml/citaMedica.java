/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5.uml;

/**
 *
 * @author Martin
 */
class citaMedica {
    
    private String fecha;
    private String hora;
    private paciente paciente; // asociacion 1 1 
    private profecional profecional; // asociacion 1 1

    public citaMedica(String fecha, String hora) {
        this.fecha = fecha;
        this.hora = hora;
    }

    public String getFecha() {
        return fecha;
    }

    public String getHora() {
        return hora;
    }

    public void setPaciente(paciente paciente) {
        this.paciente = paciente;
    }

    public void setProfecional(profecional profecional) {
        this.profecional = profecional;
    }
    
    public void mostrarCita() {
        if (paciente != null){
            System.out.println("Fecha del turno: " + fecha);
            System.out.println("Hora del turno: " + hora);
            System.out.println("Paciente: " + paciente.getNombre() + " Obra social: " + paciente.getObraSocial());
            System.out.println("Profecional: " + profecional.getNombre() + " Especialidad: " + profecional.getEspecialidad());
        } else {
            System.out.println("No tiene turno");
        }
    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5.uml;

/**
 *
 * @author Martin
 */
class cuentaBanco {
     private int cbu;
     private double saldo;
     private claveSeguridad claveSeguridad; // composicion
     private titular1 titular1; // asociacion bidireccional

    public cuentaBanco(int cbu, double saldo, int codigo, String ultimaModificacion) {
        this.cbu = cbu;
        this.saldo = saldo;
        this.claveSeguridad = new claveSeguridad(codigo, ultimaModificacion);
    }

    public int getCbu() {
        return cbu;
    }

    public double getSaldo() {
        return saldo;
    }

    public claveSeguridad getClaveSeguridad() {
        return claveSeguridad;
    }

    public titular1 getTitular1() {
        return titular1;
    }

    public void setTitular1(titular1 titular1) {
        this.titular1 = titular1;
    }
     
     public void datoBanco () {
         if (titular1 != null) {
            System.out.println("CBU: " + cbu); 
            System.out.println("Saldo: " + saldo); 
            System.out.println("Clave Seguridad: " + claveSeguridad.getCodigo() + " Ultima Modificacion: " + claveSeguridad.getUltimaModificacion()); 
      
         } else {
             System.out.println("Sin datos");
         }
     }
     
    
}

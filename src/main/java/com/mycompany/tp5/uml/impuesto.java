/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5.uml;

/**
 *
 * @author Martin
 */
class impuesto {
    
    private int monto;
    private contribuyente contribuyente; // asociacion 1 1 

    public impuesto(int monto) {
        this.monto = monto;
    }

    public int getMonto() {
        return monto;
    }

    public void setContribuyente(contribuyente contribuyente) {
        this.contribuyente = contribuyente;
    }
    
    

}

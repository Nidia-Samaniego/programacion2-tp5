/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5.uml;

/**
 *
 * @author Martin
 */
class documento {
    
        private String titulo;
        private String contenido;
        private firmaDigital firmaDigital; // composicion 
     
    public documento(String titulo, String contenido, int codigoHash, String fecha, usuario1 usuario1 ) {
        this.titulo = titulo;
        this.contenido = contenido;
        this.firmaDigital = new firmaDigital(codigoHash, fecha, usuario1);
    }

    public String getTitulo() {
        return titulo;
    }

    public String getContenido() {
        return contenido;
    }

    public firmaDigital getFirmaDigital() {
        return firmaDigital;
    }
    
    public void datosDocumento(){
        if (firmaDigital != null ){
            System.out.println("Titulo Documento: " + titulo);
            System.out.println("Contenido Documento: " + contenido);
            System.out.println("Datos de Firma: " + firmaDigital.getCodigoHash() + " Fecha de Firma: " + firmaDigital.getFecha());
            System.out.println("Firmante: " + firmaDigital.getUsuario1().getNombre() + " Email: " + firmaDigital.getUsuario1().getEmail());
        } else {
            System.out.println("Documento NO firmado");
        }
    }

}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5.uml;

/**
 *
 * @author Martin
 */
class generadorQr {
    
   public usuario2 generador (String nombre, String email){
       usuario2 usuario = new usuario2 (nombre, email);
       System.out.println("usuario : " + usuario.getNombre() + " Email: " + usuario.getEmail()); 
       return usuario;
       
   }
        
    }
    


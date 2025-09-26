/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.tp5.uml;

/**
 *
 * @author Martin
 */
public class libro {
    
    private  String titulo;
    private int isbn;
    private autor autor; // asociacion 1 1
    private editorial editorial; // agregacion 1 1 

    public libro(String titulo, int isbn, editorial editorial) {
        this.titulo = titulo;
        this.isbn = isbn;
        this.editorial = editorial;
    }

    public String getTitulo() {
        return titulo;
    }

    public int getIsbn() {
        return isbn;
    }
    
    
    public void setAutor(autor autor) {
        this.autor = autor;
    }
    
    public void mostrarAutor () {
        if (autor != null) {
            System.out.println("Titulo: " + titulo);
            System.out.println("Isbn: " + isbn);
            System.out.println("Autor: " + autor.getNombre() + "," + autor.getNacionalidad());
            System.out.println("Editorial: " + editorial.getNombre() + "," + editorial.getDireccion());
        } else {
            System.out.println( titulo + "No tiene autor" );
        }
    }
    
    

    
    
}

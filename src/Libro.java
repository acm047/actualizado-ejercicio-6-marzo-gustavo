/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class Libro extends Publicacion {
    String autor;
    public Libro(String nombre, String autor, int año, String editorial) {
        super(nombre, año, editorial);
        this.autor = autor;
    }
    void imprimir() {
        super.imprimir();
        System.out.println("Autor: " + autor);
    }
}
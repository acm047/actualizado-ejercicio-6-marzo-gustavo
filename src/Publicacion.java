/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

/**
 *
 * @author APRENDIZ SENA
 */
public class Publicacion {
    String nombre;
    int año;
    String editorial;

    public Publicacion(String nombre, int año, String editorial) {
        this.nombre = nombre;
        this.año = año;
        this.editorial = editorial;
    }
    void imprimir() {
        System.out.println("Nombre: " + nombre);
        System.out.println("Año: " + año);
        System.out.println("Editorial: " + editorial);
    }
}

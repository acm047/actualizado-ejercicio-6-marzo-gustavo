/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class Principal {
    public static void main(String[] args) {
        Biblioteca b = new Biblioteca("Biblioteca Nacional");
        Libro l1 = new Libro("Cien años de soledad", "Gabriel Garcia Marquez", 1967, "Sudamericana");
        b.añadirLibro(l1);
        Revista r1 = new Revista("Semana", 2022, "Mensual", "Editorial Semana", "Colombia");
        b.añadirRevista(r1);
        System.out.println("LIBROS:");
        b.listarLibros();
        System.out.println("REVISTAS:");
        b.listarRevistas();
    }
}
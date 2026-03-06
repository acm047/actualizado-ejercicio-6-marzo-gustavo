/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
import java.util.ArrayList;

public class Biblioteca {
    String nombre;
    ArrayList<Libro> libros;
    ArrayList<Revista> revistas;
    public Biblioteca(String nombre) {
        this.nombre = nombre;
        libros = new ArrayList<>();
        revistas = new ArrayList<>();
    }
    void añadirLibro(Libro libro) {
        libros.add(libro);
    }
    void añadirRevista(Revista revista) {
        revistas.add(revista);
    }
    void listarLibros() {
        for (Libro l : libros) {
            l.imprimir();
        }
    }
    void listarRevistas() {
        for (Revista r : revistas) {
            r.imprimir();
        }
    }
}
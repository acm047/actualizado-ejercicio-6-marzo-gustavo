/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */

public class Revista extends Publicacion {
    String periodico;
    String pais;
    public Revista(String nombre, int año, String periodico, String editorial, String pais) {
        super(nombre, año, editorial);
        this.periodico = periodico;
        this.pais = pais;
    }
    void imprimir() {
        super.imprimir();
        System.out.println("Periodico: " + periodico);
        System.out.println("Pais: " + pais);
    }
}
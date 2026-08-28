/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.constructores;

/**
 *
 * @author User
 */
public class juego {
    String titulo;
    String plataforma;
    double precio;
    public juego () {
    this.titulo = "GTA VI";
    this.plataforma = "PC";
    this.precio = 99.99;    }
    public juego(String titulo, String plataforma, double precio) {
        this.titulo = titulo;
        this.plataforma = plataforma;
        this.precio = precio;
    }
    public void mostrarInfo() {
        System.out.println(" Juego: " + titulo + "  Plataforma: " + plataforma + "Precio: " + precio);
    }
}

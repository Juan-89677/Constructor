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
    public juego () {
    this.titulo = "GTA VI";
    this.plataforma = "PC";
    }
    public juego(String titulo, String plataforma) {
        this.titulo = titulo;
        this.plataforma = plataforma;
    }
    public void mostrarInfo() {
        System.out.println("-> Juego: " + titulo + " | Plataforma: " + plataforma);
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 */

package com.mycompany.constructores;

/**
 *
 * @author User
 */
public class Constructores {

    public static void main(String[] args) {
        juego juego1 = new juego();
        juego1.mostrarInfo();
        juego juego2 = new juego("Minecraft", "PC");
        juego2.mostrarInfo();
        juego juego3 = new juego("Halo Infinite", "Xbox");
        juego3.mostrarInfo();
    }
}

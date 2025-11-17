/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciopluss;

/**
 *
 * @author USUARIO
 */
public class parteNuevesegundo {
    
}
class Personaje {
    private String nombre;
    private int vida;
    private int poder;

    public Personaje(String nombre, int vida, int poder) {
        this.nombre = nombre;
        this.vida = vida;
        this.poder = poder;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }

    public void atacar(Personaje enemigo) {
        System.out.println(nombre + " ataca a " + enemigo.nombre + " causando " + poder + " de daño");

        enemigo.vida -= poder;

        if (enemigo.vida < 0) {
            enemigo.vida = 0;
        }

        System.out.println("La vida de " + enemigo.nombre + " ahora es: " + enemigo.vida);
    }

    public boolean estaVivo() {
        return vida > 0;
    }
}
public class Main {
    public static void main(String[] args) {

        Personaje p1 = new Personaje("Guerrero", 100, 15);
        Personaje p2 = new Personaje("Mago", 80, 20);

        System.out.println("Comienza la batalla!");

        while (p1.estaVivo() && p2.estaVivo()) {
            p1.atacar(p2);

            if (!p2.estaVivo()) break;

            p2.atacar(p1);
        }

        if (p1.estaVivo()) {
            System.out.println("\nEl ganador es: " + p1.getNombre());
        } else {
            System.out.println("\nEl ganador es: " + p2.getNombre());
        }
    }
}

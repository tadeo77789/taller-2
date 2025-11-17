/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciopluss;

/**
 *
 * @author USUARIO
 */
public class parteCincosegundo {
class Animal {
    public void hacerSonido() {
        System.out.println("el animal hace un sonido");
    }
}

class Perro extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("el perro dice: Guau");
    }
}

class Gato extends Animal {
    @Override
    public void hacerSonido() {
        System.out.println("el gato dice: Miau");
    }
}

public class Main {
    public static void main(String[] args) {

        Animal a1 = new Perro();
        Animal a2 = new Gato(); 

        a1.hacerSonido(); 
        a2.hacerSonido();
    }
}


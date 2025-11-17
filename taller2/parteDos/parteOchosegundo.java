/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciopluss;

/**
 *
 * @author USUARIO
 */
public class parteOchosegundo {
    
}
class Figura {
    public double calcularArea() {
        return 0;
    }
}
class Cuadrado extends Figura {
    private double lado;

    public Cuadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }
}
class Circulo extends Figura {
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
}
class Triangulo extends Figura {
    private double base;
    private double altura;

    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }
}
public class Main {
    public static void main(String[] args) {

        Figura f1 = new Cuadrado(4);
        Figura f2 = new Circulo(3);
        Figura f3 = new Triangulo(5, 2);

        System.out.println("area del cuadrado: " + f1.calcularArea());
        System.out.println("area del círculo: " + f2.calcularArea());
        System.out.println("area del triángulo: " + f3.calcularArea());
    }
}

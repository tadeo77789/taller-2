/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciopluss;

/**
 *
 * @author USUARIO
 */
import java.util.Scanner;

public class parteNueveprimero {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa una oracion: ");
        String oracion = sc.nextLine();

        oracion = oracion.trim();
        if (oracion.isEmpty()) {
            System.out.println("No ingresaste ninguna palabra");
            return;
        }

        String[] palabras = oracion.split("\\s+");

        int cantidadPalabras = palabras.length;
        int sumaLongitudes = 0;

        for (String palabra : palabras) {
            sumaLongitudes += palabra.length();
        }

        double promedio = (double) sumaLongitudes / cantidadPalabras;

        System.out.println("\nLa oracion contiene " + cantidadPalabras + " palabras");
        System.out.println("La longitud promedio de las palabras es: " + promedio);
    }
}

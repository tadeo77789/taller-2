/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciopluss;

/**
 *
 * @author USUARIO
 */
public class parteCuatrotres {
import java.util.Random;
import java.util.Scanner;

public class AdivinarPalabra {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        // Lista de palabras posibles
        String[] palabras = {"java", "computador", "teclado", "programa", "clase", "variable"};

        // Selección aleatoria
        String secreta = palabras[random.nextInt(palabras.length)];

        char[] progreso = new char[secreta.length()];
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }

        int intentos = 6;
        boolean ganaste = false;

        System.out.println("Adivina la palabra secreta!");
        System.out.println("Tienes " + intentos + " intentos\n");

        while (intentos > 0 && !ganaste) {

            System.out.print("Palabra: ");
            for (char c : progreso) {
                System.out.print(c + " ");
            }
            System.out.println("\nIntentos restantes: " + intentos);

            System.out.print("Ingresa una letra: ");
            char letra = sc.next().toLowerCase().charAt(0);

            boolean acierto = false;

            for (int i = 0; i < secreta.length(); i++) {
                if (secreta.charAt(i) == letra && progreso[i] == '_') {
                    progreso[i] = letra;
                    acierto = true;
                }
            }

            if (!acierto) {
                intentos--;
                System.out.println("Letra incorrecta!\n");
            } else {
                System.out.println("Bien! letra correcta\n");
            }

            ganaste = true;
            for (char c : progreso) {
                if (c == '_') {
                    ganaste = false;
                    break;
                }
            }
        }

        if (ganaste) {
            System.out.println("Felicidades! adivinaste la palabra: " + secreta);
        } else {
            System.out.println("Has perdido la palabra era: " + secreta);
        }
    }
}

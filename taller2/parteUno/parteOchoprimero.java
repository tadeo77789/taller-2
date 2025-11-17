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

public class parteOchoprimero {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Cuantos numeros vas a ingresar? ");
        int n = sc.nextInt();

        int num;
        int mayor = Integer.MIN_VALUE; 
        int menor = Integer.MAX_VALUE;  

        for (int i = 1; i <= n; i++) {

            System.out.print("Numero " + i + ": ");
            num = sc.nextInt();

            if (num > mayor) {
                mayor = num;
            }

            if (num < menor) {
                menor = num;
            }
        }

        System.out.println("\nEl numero mayor es: " + mayor);
        System.out.println("El numero menor es: " + menor);
    }
}


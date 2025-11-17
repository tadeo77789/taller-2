/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciopluss;
import java.util.Scanner;


import java.util.Scanner;

public class parteUnoprimero {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Agrega el valor inicio: ");
        int a = sc.nextInt();

        System.out.print("Agrega el valor fin: ");
        int b = sc.nextInt();

        if (a < b) {
            boolean hayPrimos = false;

            for (int i = a; i <= b; i++) {
                if (esPrimo(i)) {
                    System.out.println(i + " es primo");
                    hayPrimos = true;
                }
            }

            if (!hayPrimos) {
                System.out.println("No hay números primos en este rango");
            }

        } else {
            System.out.println("Los valores no son válidos ");
        }

        sc.close();
    }

    public static boolean esPrimo(int num) {
        if (num <= 1) return false;
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}

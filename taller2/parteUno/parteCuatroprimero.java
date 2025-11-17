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

public class parteCuatroprimero  {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa un número: ");
        int n = sc.nextInt();

        System.out.println("\nTabla de multiplicar del " + n + ":\n");
        System.out.println("Número | Resultado");

        for (int i = 1; i <= 10; i++) {
            System.out.printf("%6d | %9d%n", i, n * i);
        }
    }
}


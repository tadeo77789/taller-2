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
import java.util.Random;

public class parteCincoprimero {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random rand = new Random();

        int secreto = rand.nextInt(50) + 1; 
        int intento = 0;

        System.out.println("Adivina el numero entre 1 y 50:");

        while (intento != secreto) {
            System.out.print("Ingresa tu numero: ");
            intento = sc.nextInt();

            if (intento < secreto) {
                System.out.println("mas alto");
            } else if (intento > secreto) {
                System.out.println("mas bajo");
            } else {
                System.out.println("Correcto!" + secreto);
            }
        }
    }
}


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

public class parteSieteprimero {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double saldo = 0;
        int opcion;

        do {
            System.out.println("\ncajero ");
            System.out.println("1 Consultar saldo");
            System.out.println("2 Depositar dinero");
            System.out.println("3 Retirar dinero");
            System.out.println("4 Salir");
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {

                case 1:
                    System.out.println("Saldo actual: $" + saldo);
                    break;

                case 2:
                    System.out.print("Cantidad a depositar: ");
                    double deposito = sc.nextDouble();
                    if (deposito > 0) {
                        saldo += deposito;
                        System.out.println("Deposito exitoso");
                    } else {
                        System.out.println("Cantidad no válida");
                    }
                    break;

                case 3:
                    System.out.print("Cantidad a retirar: ");
                    double retiro = sc.nextDouble();
                    if (retiro <= saldo && retiro > 0) {
                        saldo -= retiro;
                        System.out.println("Retiro exitoso");
                    } else {
                        System.out.println("Fondos insuficientes o valor inválido");
                    }
                    break;

                case 4:
                    System.out.println("Gracias por usar el cajero");
                    break;

                default:
                    System.out.println("Opción no válida");
            }

        } while (opcion != 4);
    }
}


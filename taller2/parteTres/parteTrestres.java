/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciopluss;

/**
 *
 * @author USUARIO
 */

import java.util.LinkedList;
import java.util.Queue;
import java.util.Random;
import java.util.Scanner;

public class parteTrestres {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        System.out.print("Ingrese la cantidad de clientes en la fila: ");
        int n = sc.nextInt();

        Queue<Integer> fila = new LinkedList<>();
        for (int i = 0; i < n; i++) {
            int tiempoAtencion = random.nextInt(10) + 1;  
            fila.add(tiempoAtencion);
        }

        int tiempoTotal = 0;
        int contadorClientes = 0;

        while (!fila.isEmpty()) {
            int tiempo = fila.poll();
            tiempoTotal += tiempo;
            contadorClientes++;

            System.out.println("Cliente atendido en " + tiempo + " minutos");
        }

        double promedio = (double) tiempoTotal / contadorClientes;
        System.out.println("Tiempo total de atencion: " + tiempoTotal + " minutos");
        System.out.println("Tiempo promedio por cliente: " + promedio + " minutos");
    }
}

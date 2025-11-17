/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciopluss;

/**
 *
 * @author USUARIO
 */
import java.util.ArrayList;
import java.util.Scanner;

public class parteTresprimero {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        ArrayList<Double> calificaciones = new ArrayList<>();

        System.out.print("inserta la cantidad de estudiantes ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            System.out.print("Calificación del estudiante " + (i + 1) + ": ");
            double nota = sc.nextDouble();
            calificaciones.add(nota);
        }


        double suma = 0;
        for (double nota : calificaciones) {
            suma += nota;
        }

        double promedio = suma / n;


        int encimaPromedio = 0;
        for (double nota : calificaciones) {
            if (nota > promedio) {
                encimaPromedio++;
            }
        }

        System.out.println("\nPromedio general: " + promedio);
        System.out.println("Estudiantes por encima del promedio: " + encimaPromedio);
    }
}

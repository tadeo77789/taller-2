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

public class parteCuatrosegundo {

    private String nombre;
    private String programa;
    private ArrayList<Double> calificaciones;

    public Estudiante(String nombre, String programa) {
        this.nombre = nombre;
        this.programa = programa;
        this.calificaciones = new ArrayList<>();
    }

    public void agregarCalificacion(double nota) {
        if (nota >= 0 && nota <= 5) {
            calificaciones.add(nota);
        } else {
            System.out.println("Calificacion invalida");
        }
    }

    public double calcularPromedio() {
        if (calificaciones.isEmpty()) {
            return 0;
        }

        double suma = 0;
        for (double nota : calificaciones) {
            suma += nota;
        }

        return suma / calificaciones.size();
    }

    public boolean aprobo() {
        return calcularPromedio() >= 3.0;
    }

    public String getNombre() {
        return nombre;
    }

    public String getPrograma() {
        return programa;
    }
}


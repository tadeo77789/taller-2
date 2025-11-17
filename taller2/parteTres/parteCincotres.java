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
public class parteCincotres {
    
}
class Tarea {
    private String nombre;
    private int prioridad;  
    private boolean completada;

    public Tarea(String nombre, int prioridad) {
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.completada = false;
    }   

    public String getNombre() {
        return nombre;
    }

    public int getPrioridad() {
        return prioridad;
    }

    public boolean estaCompletada() {
        return completada;
    }

    public void completar() {
        this.completada = true;
    }

    @Override
    public String toString() {
        return nombre + " | Prioridad: " + prioridad + " | Estado: " + (completada ? "Completada" : "Pendiente");
    }
}


class Planificador {
    private ArrayList<Tarea> tareas;

    public Planificador() {
        tareas = new ArrayList<>();
    }

    public void agregarTarea(Tarea t) {
        tareas.add(t);
    }

    public void completarTarea(String nombre) {
        for (Tarea t : tareas) {
            if (t.getNombre().equalsIgnoreCase(nombre)) {
                t.completar();
                System.out.println("Tarea " + nombre + " marcada como completada");
                return;
            }
        }
        System.out.println("La tarea '" + nombre + "' no existe");
    }

    public void listarPendientes() {
        System.out.println("si tiene tareas pendientes");
        for (Tarea t : tareas) {
            if (!t.estaCompletada()) {
                System.out.println(t);
            }
        }
    }

    public void listarCompletadas() {
        System.out.println("no tiene tareas pendientes);
        for (Tarea t : tareas) {
            if (t.estaCompletada()) {
                System.out.println(t);
            }
        }
    }
}
public class Main {
    public static void main(String[] args) {

        Planificador plan = new Planificador();

        plan.agregarTarea(new Tarea("Estudiar Java", 1));
        plan.agregarTarea(new Tarea("Hacer ejercicio", 2));
        plan.agregarTarea(new Tarea("Comprar comida", 3));

        System.out.println("\nAl inicio");
        plan.listarPendientes();

        plan.completarTarea("Hacer ejercicio");

        System.out.println("\nPendientes");
        plan.listarPendientes();

        System.out.println("\nCompletadas");
        plan.listarCompletadas();
    }
}


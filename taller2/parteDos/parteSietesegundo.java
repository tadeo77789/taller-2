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
public class parteSietesegundo {
    
}
class Docente {
    private String nombre;

    public Docente(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}
class Estudiante {
    private String nombre;

    public Estudiante(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}

class Curso {
    private String nombreCurso;
    private Docente docente;
    private ArrayList<Estudiante> estudiantes;

    public Curso(String nombreCurso, Docente docente) {
        this.nombreCurso = nombreCurso;
        this.docente = docente;
        this.estudiantes = new ArrayList<>();
    }

    public void agregarEstudiante(Estudiante est) {
        estudiantes.add(est);
    }

    public void mostrarEstudiantes() {
        System.out.println("Curso: " + nombreCurso);
        System.out.println("Docente: " + docente.getNombre());
        System.out.println("Listado de estudiantes:");
        for (Estudiante e : estudiantes) {
            System.out.println(" - " + e.getNombre());
        }
    }
}
public class Main {
    public static void main(String[] args) {

        Docente d1 = new Docente("Profesora carla");

        Curso curso1 = new Curso("Programación I", d1);

        curso1.agregarEstudiante(new Estudiante("Juan Perez"));
        curso1.agregarEstudiante(new Estudiante("Mara Gomez"));
        curso1.agregarEstudiante(new Estudiante("Luis Duarte"));

        curso1.mostrarEstudiantes();
    }
}

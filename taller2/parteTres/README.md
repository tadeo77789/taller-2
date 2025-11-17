## Parte 1
Este código Java verifica si dos números enteros ingresados por el usuario son Números Amigos. El programa se basa en una función auxiliar, sumaDivisores(int n), que encapsula la lógica para calcular la suma de los divisores propios de un número. El método principal luego utiliza esta función para comprobar la condición fundamental: que la suma de los divisores propios del primer número sea igual al segundo, y viceversa. Esto ilustra el uso de funciones y la lógica condicional para resolver problemas matemáticos.
```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

import java.util.Scanner;

public class parteUnotres {
    
    // Función para calcular la suma de los divisores propios de 'n'
    public static int sumaDivisores(int n) {
        int suma = 0;
        // Solo necesitamos iterar hasta la mitad del número
        for (int i = 1; i <= n / 2; i++) { 
            if (n % i == 0) {
                // Si 'i' es un divisor propio, se añade a la suma
                suma += i;
            }
        }
        return suma;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingrese el primer numero: ");
        int num1 = sc.nextInt();

        System.out.print("Ingrese el segundo numero: ");
        int num2 = sc.nextInt();

        // 1. Obtener la suma de los divisores de cada número
        int suma1 = sumaDivisores(num1);
        int suma2 = sumaDivisores(num2);

        // 2. Aplicar la condición para ser Números Amigos
        if (suma1 == num2 && suma2 == num1) {
            System.out.println(num1 + " y " + num2 + " son numeros amigos");
        } else {
            System.out.println(num1 + " y " + num2 + " NO son numeros amigos");
        }
        
        sc.close();
    }
}
```
## Parte 2
Este código Java resuelve el problema de contar el número de caminos únicos en una cuadrícula de tamaño 5x4 (solo permitiendo movimientos hacia abajo o hacia la derecha). Utiliza una función recursiva clave, caminos(n, m), que aplica la técnica de Programación Dinámica conocida como Memoización. La matriz memo almacena los resultados de los subproblemas ya resueltos, evitando recálculos repetitivos y optimizando significativamente el rendimiento del algoritmo.
```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

/**
 * @author USUARIO
 */

public class parteDostres {
    
    // Función recursiva con Memoización
    public static long caminos(int n, int m, long[][] memo) {
        // Caso Base: Borde de la cuadrícula (solo un camino posible)
        if (n == 1 || m == 1) return 1;  
        
        // Memoización: Si ya se calculó, devuelve el valor almacenado
        if (memo[n][m] != 0) return memo[n][m];

        // Paso Recursivo: La suma de caminos desde la celda superior y la izquierda
        memo[n][m] = caminos(n - 1, m, memo) + caminos(n, m - 1, memo);
        
        // Retorna el valor calculado y almacenado
        return memo[n][m];
    }

    public static void main(String[] args) {
        // Definición de las dimensiones de la cuadrícula (5 filas x 4 columnas)
        int N = 5; 
        int M = 4;

        // Inicialización de la matriz de memoización (N+1 x M+1 para usar índices 1-based)
        long[][] memo = new long[N + 1][M + 1];

        System.out.println("Numero de caminos: " + caminos(N, M, memo));
    }
}
```
---
## Parte 3
Este código Java simula un sistema de atención al cliente utilizando la estructura de datos Queue (Cola), implementada con LinkedList. El programa acepta un número de clientes, genera aleatoriamente su tiempo de servicio (1-10 minutos) y los coloca en la cola con el método add(). Luego, utiliza un bucle while para procesar y remover a los clientes en estricto orden FIFO (el primero en entrar es el primero en ser atendido) con el método poll(). Finalmente, calcula y reporta el tiempo total y el promedio de atención para toda la simulación.
```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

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

        // Inicialización de la cola (Queue) con LinkedList
        Queue<Integer> fila = new LinkedList<>(); 
        
        // Carga de la fila con tiempos de atención aleatorios (1 a 10 minutos)
        for (int i = 0; i < n; i++) {
            int tiempoAtencion = random.nextInt(10) + 1;  
            fila.add(tiempoAtencion); // Agrega al final de la cola
        }

        int tiempoTotal = 0;
        int contadorClientes = 0;

        // Bucle de simulación: procesa la cola usando FIFO
        while (!fila.isEmpty()) {
            int tiempo = fila.poll(); // Extrae y retorna el elemento del frente de la cola
            tiempoTotal += tiempo;
            contadorClientes++;

            System.out.println("Cliente atendido en " + tiempo + " minutos");
        }

        // Cálculo y muestra de resultados
        double promedio = (double) tiempoTotal / contadorClientes;
        System.out.println("Tiempo total de atencion: " + tiempoTotal + " minutos");
        System.out.printf("Tiempo promedio de atencion: %.2f minutos\n", promedio); 
    }
}
```
---
## Parte 4
ste código Java implementa un juego de Adivinar la Palabra de consola. El programa selecciona una palabra aleatoria de un arreglo y la oculta con guiones bajos (_). El usuario tiene 6 intentos para adivinar las letras. La lógica central utiliza un bucle while que rastrea el estado del juego con un arreglo de caracteres (char[] progreso). Por cada letra correcta, el progreso se actualiza. Por cada letra incorrecta, se decrementa el contador de intentos, simulando un desafío basado en la lógica condicional y la manipulación de Strings y Arrays.
```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

/**
 * @author USUARIO
 */

import java.util.Random;
import java.util.Scanner;

public class parteCuatrotres {
// La clase principal se llama AdivinarPalabra, aunque el archivo es parteCuatrotres.java
class AdivinarPalabra { 

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Random random = new Random();

        // Lista de palabras posibles
        String[] palabras = {"java", "computador", "teclado", "programa", "clase", "variable"};

        // Selección aleatoria
        String secreta = palabras[random.nextInt(palabras.length)];

        // Inicialización del progreso (todo con guiones bajos)
        char[] progreso = new char[secreta.length()];
        for (int i = 0; i < progreso.length; i++) {
            progreso[i] = '_';
        }

        int intentos = 6;
        boolean ganaste = false;

        System.out.println("Adivina la palabra secreta!");
        System.out.println("Tienes " + intentos + " intentos\n");

        // Bucle principal del juego
        while (intentos > 0 && !ganaste) {

            // Mostrar palabra actual
            System.out.print("Palabra: ");
            for (char c : progreso) {
                System.out.print(c + " ");
            }
            System.out.println("\nIntentos restantes: " + intentos);

            // Leer entrada del usuario
            System.out.print("Ingresa una letra: ");
            // Toma el primer caracter, lo convierte a minúscula
            char letra = sc.next().toLowerCase().charAt(0); 

            boolean acierto = false;

            // Revisar si la letra está en la palabra secreta
            for (int i = 0; i < secreta.length(); i++) {
                // Se asegura que la posición no haya sido adivinada ya (progreso[i] == '_')
                if (secreta.charAt(i) == letra && progreso[i] == '_') {
                    progreso[i] = letra;
                    acierto = true;
                }
            }

            if (!acierto) {
                intentos--; // Penalización
                System.out.println("Letra incorrecta!\n");
            } else {
                System.out.println("Bien! letra correcta\n");
            }

            // Verificar condición de victoria
            ganaste = true;
            for (char c : progreso) {
                if (c == '_') {
                    ganaste = false; // Aún quedan letras por adivinar
                    break;
                }
            }
        }

        // Mostrar resultado final
        if (ganaste) {
            System.out.println("Felicidades, ganaste! La palabra es: " + secreta);
        } else {
            System.out.println("Perdiste! Se acabaron los intentos. La palabra era: " + secreta);
        }
    }
}
```
---
## Parte 5
Este código Java es un Planificador de Tareas que utiliza la Programación Orientada a Objetos (POO). Define una clase Tarea para modelar atributos (nombre, prioridad, estado de completado) y una clase Planificador que actúa como un gestor de colecciones, utilizando un ArrayList para almacenar múltiples objetos Tarea. El programa demuestra la funcionalidad básica de añadir, marcar como completada y listar tareas por estado (pendientes o completadas), sirviendo como un claro ejemplo de diseño de software basado en la gestión de objetos y colecciones.
```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

/**
 * @author USUARIO
 */
import java.util.ArrayList;

// Definición de la clase Tarea
class Tarea {
    private String nombre;
    private int prioridad;  
    private boolean completada;

    public Tarea(String nombre, int prioridad) {
        this.nombre = nombre;
        this.prioridad = prioridad;
        this.completada = false; // Estado inicial es Pendiente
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
        this.completada = true; // Marcar como completada
    }

    @Override
    public String toString() {
        String estado = completada ? "Completada" : "Pendiente";
        return nombre + " | Prioridad: " + prioridad + " | Estado: " + estado;
    }
}


// Definición de la clase Planificador que gestiona las tareas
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
        System.out.println("Tareas pendientes:");
        for (Tarea t : tareas) {
            if (!t.estaCompletada()) {
                System.out.println(t);
            }
        }
    }

    public void listarCompletadas() {
        System.out.println("Tareas completadas:");
        for (Tarea t : tareas) {
            if (t.estaCompletada()) {
                System.out.println(t);
            }
        }
    }
}
public class parteCincotres {
    public static void main(String[] args) {

        Planificador plan = new Planificador();

        // Agregar tareas
        plan.agregarTarea(new Tarea("Estudiar Java", 1));
        plan.agregarTarea(new Tarea("Hacer ejercicio", 2));
        plan.agregarTarea(new Tarea("Comprar comida", 3));

        System.out.println("\nAl inicio");
        plan.listarPendientes();

        // Completar una tarea
        System.out.println("\n--- Completando tarea ---");
        plan.completarTarea("Hacer ejercicio");

        // Mostrar estado después de completar
        System.out.println("\n--- Tareas Pendientes Actualizadas ---");
        plan.listarPendientes();
        
        System.out.println("\n--- Tareas Completadas ---");
        plan.listarCompletadas();
    }
}
```
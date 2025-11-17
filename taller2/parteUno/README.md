#  Punto 1

Este programa en Java solicita un rango de números (`a` como inicio y `b` como fin) e identifica y lista todos los números primos dentro de ese intervalo.

---

##  Código : `parteUnoprimero.java`

```java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciopluss;
import java.util.Scanner;

public class parteUnoprimero {
    
    // Método principal que ejecuta la lógica del rango y la búsqueda de primos.
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Agrega el valor inicio: ");
        int a = sc.nextInt();

        System.out.print("Agrega el valor fin: ");
        int b = sc.nextInt();

        if (a < b) {
            boolean hayPrimos = false;

            // Itera sobre el rango [a, b]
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
            // Manejo de error si el rango es inválido (inicio >= fin)
            System.out.println("Los valores no son válidos ");
        }

        sc.close();
    }

    /**
     * Verifica si un número dado es primo.
     * @param num El número a verificar.
     * @return true si es primo, false en caso contrario.
     */
    public static boolean esPrimo(int num) {
        if (num <= 1) return false;
        
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false; // Encontró un divisor, no es primo.
            }
        }
        return true; // Es primo.
    }
}

```
---

## Pater 2

arteDosprimero.java (Generador de Fibonacci)Este programa está diseñado para generar los primeros $n$ términos de la secuencia de Fibonacci. Pide al usuario el valor de $n$ (la cantidad de términos) y luego inicializa los dos primeros términos (0 y 1). Utiliza un bucle que calcula cada término subsecuente sumando los dos anteriores, implementando una técnica de "ventana deslizante" para actualizar las variables que almacenan los dos últimos valores. El resultado es la impresión de la secuencia completa en una sola línea.

```java
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciopluss;
// Define el paquete al que pertenece la clase.

import java.util.Scanner;
// Importa la clase Scanner necesaria para leer la entrada del usuario.

/**
 *
 * @author USUARIO
 */
// Comentario de documentación (Javadoc) indicando el autor.

public class parteDosprimero {
    // Definición de la clase principal.

    public static void main(String[] args) {
        // Método principal, punto de entrada de la ejecución del programa.

        Scanner sc = new Scanner(System.in);
        // Crea un objeto Scanner para capturar datos de la consola (System.in).

        System.out.print("Ingresa el valor de n: ");
        // Solicita al usuario que ingrese la cantidad de términos (n).

        int n = sc.nextInt();
        // Lee el entero ingresado por el usuario y lo asigna a la variable 'n'.

        int a = 0;   
        // Inicializa 'a' con el primer término de Fibonacci (F0 = 0).

        int b = 1;   
        // Inicializa 'b' con el segundo término de Fibonacci (F1 = 1).

        if (n >= 1) {
            // Condicional para manejar el caso si se pide al menos un término.
            System.out.print(a + " ");
            // Imprime el primer término (0).
        }
        if (n >= 2) {
            // Condicional para manejar el caso si se piden al menos dos términos.
            System.out.print(b + " ");
            // Imprime el segundo término (1).
        }
        // Nota: el objeto Scanner 'sc' no se cierra en este código.

        for (int i = 3; i <= n; i++) {
            // Bucle que calcula e imprime los términos restantes, comenzando por el tercero (i=3).

            int c = a + b;  
            // Calcula el siguiente término 'c' sumando los dos términos anteriores ('a' y 'b').
            
            System.out.print(c + " ");
            // Imprime el término recién calculado 'c', seguido de un espacio.
            
            a = b;  
            // Actualiza 'a': el valor anterior de 'b' se convierte en el nuevo 'a'.
            
            b = c;
            // Actualiza 'b': el nuevo término 'c' se convierte en el nuevo 'b'.
            // Estas dos líneas mueven la "ventana" de cálculo un paso adelante.
        }
    }
}
```
## Parte 3
Este programa Java se utiliza para realizar un análisis estadístico simple de calificaciones de estudiantes. Primero, solicita al usuario la cantidad total de estudiantes ($n$) y luego recopila sus calificaciones individuales (como números decimales, double), almacenándolas en un 

```ArrayList```

Una vez recolectadas todas las notas, el programa realiza dos cálculos principales:

1. Calcula el promedio general de todas las calificaciones.

2. Cuenta cuántos estudiantes obtuvieron una calificación estrictamente mayor que ese promedio.

Finalmente, el programa imprime ambos resultados: el valor del promedio y el conteo de estudiantes que superaron dicha marca.

```java
package com.mycompany.ejerciciopluss;

/**
 * @author USUARIO
 */
import java.util.ArrayList; // Necesario para usar la estructura de lista dinámica.
import java.util.Scanner;   // Necesario para leer la entrada del usuario.

public class parteTresprimero {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        // Inicializa el objeto Scanner para leer la entrada.
        
        ArrayList<Double> calificaciones = new ArrayList<>();
        // Inicializa un ArrayList que almacenará las calificaciones (tipo double).

        System.out.print("inserta la cantidad de estudiantes ");
        // Pide al usuario el número de estudiantes (N).
        
        int n = sc.nextInt();
        // Lee el entero y lo guarda en 'n'.

        // --- Bucle para Recolectar Calificaciones ---
        for (int i = 0; i < n; i++) {
            System.out.print("Calificación del estudiante " + (i + 1) + ": ");
            // Solicita la nota, indicando el número de estudiante.
            
            double nota = sc.nextDouble();
            // Lee la calificación (double).
            
            calificaciones.add(nota);
            // Agrega la calificación a la lista.
        }

        // --- Cálculo del Promedio ---
        double suma = 0;
        // Inicializa la variable para acumular la suma de las notas.
        
        for (double nota : calificaciones) {
            // Bucle for-each para iterar sobre la lista de calificaciones.
            suma += nota;
            // Acumula la nota actual a la suma total.
        }

        double promedio = suma / n;
        // Calcula el promedio dividiendo la suma total por la cantidad de estudiantes.

        // --- Conteo de Estudiantes por encima del Promedio ---
        int encimaPromedio = 0;
        // Inicializa el contador de estudiantes con nota superior al promedio.
        
        for (double nota : calificaciones) {
            // Vuelve a iterar sobre la lista de calificaciones.
            if (nota > promedio) {
                // Comprueba si la nota actual es estrictamente mayor que el promedio.
                encimaPromedio++;
                // Incrementa el contador si la condición es verdadera.
            }
        }

        // --- Resultados ---
        System.out.println("\nPromedio general: " + promedio);
        // Imprime el promedio general calculado.
        
        System.out.println("Estudiantes por encima del promedio: " + encimaPromedio);
        // Imprime el conteo final.
        
        // sc.close();  // Aunque no está en el código original, se recomienda cerrar el Scanner.
    }
}
```
---
## Parte 4

Este programa Java solicita al usuario un número entero ($N$) y luego genera e imprime su tabla de multiplicar completa (factores del 1 al 10). Utiliza la función System.out.printf dentro de un bucle for para mostrar los factores y los resultados de forma clara y alineada en columnas, mejorando la presentación de la tabla en la consola.

```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

/**
 * @author USUARIO
 */

import java.util.Scanner;
// Importa la clase Scanner para permitir la entrada del usuario.

public class parteCuatroprimero  {
    public static void main(String[] args) {
        // Método principal.

        Scanner sc = new Scanner(System.in);
        // Crea un objeto Scanner.

        System.out.print("Ingresa un número: ");
        // Solicita al usuario que ingrese el número (N) para la tabla.
        
        int n = sc.nextInt();
        // Lee el entero y lo almacena en 'n'.

        System.out.println("\nTabla de multiplicar del " + n + ":\n");
        // Imprime un título para la tabla.
        
        System.out.println("Número | Resultado");
        // Imprime el encabezado de las columnas.

        for (int i = 1; i <= 10; i++) {
            // Inicia el bucle: 'i' es el factor, desde 1 hasta 10.
            
            // System.out.printf permite la impresión formateada.
            // %6d: Imprime 'i' alineado a la derecha en un ancho de 6.
            // %9d: Imprime el resultado (n * i) alineado a la derecha en un ancho de 9.
            System.out.printf("%6d | %9d%n", i, n * i);
        }
        
         sc.close();
    }
}
```
---
## Parte 5

Este programa Java implementa un sencillo juego de Adivinar el Número. Inicializa un número secreto aleatorio dentro del rango [1, 50] utilizando la clase Random. El programa entra en un bucle while que pide repetidamente la adivinanza del usuario. Después de cada intento, el programa proporciona pistas indicando si el número a adivinar es "más alto" o "más bajo" que la suposición del usuario. El juego termina y notifica el éxito cuando la suposición del usuario coincide con el número secreto.

```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

/**
 * @author USUARIO
 */
import java.util.Scanner; // Importa la clase para entrada de usuario.
import java.util.Random;  // Importa la clase para generar números aleatorios.

public class parteCincoprimero {
    public static void main(String[] args) {
        // Método principal.

        Scanner sc = new Scanner(System.in);
        // Inicializa el objeto Scanner.
        
        Random rand = new Random();
        // Inicializa el objeto Random.

        int secreto = rand.nextInt(50) + 1; 
        // Genera un entero aleatorio entre 1 y 50 (ambos inclusive) y lo almacena como el número secreto.
        
        int intento = 0;
        // Inicializa la variable que almacenará el intento del usuario. Se inicia en 0 para entrar al bucle.

        System.out.println("Adivina el numero entre 1 y 50:");
        // Imprime la instrucción del juego.

        while (intento != secreto) {
            // El bucle se repite mientras el intento del usuario no sea igual al número secreto.
            
            System.out.print("Ingresa tu numero: ");
            // Solicita al usuario su adivinanza.
            
            intento = sc.nextInt();
            // Lee el número ingresado por el usuario.

            if (intento < secreto) {
                // Si el intento es menor que el secreto.
                System.out.println("mas alto");
                // Da una pista para subir el valor.
                
            } else if (intento > secreto) {
                // Si el intento es mayor que el secreto.
                System.out.println("mas bajo");
                // Da una pista para bajar el valor.
                
            } else {
                // Si el intento es igual al secreto.
                System.out.println("Correcto!" + secreto);
                // Notifica el éxito y el bucle termina.
            }
        }
        // sc.close(); // El código original no cierra el Scanner.
    }
}
```
---
## Parte 6
Este programa Java solicita al usuario su fecha de nacimiento (día, mes y año) y utiliza las clases LocalDate y Period de Java para calcular su edad exacta. El cálculo de la edad se realiza encontrando la diferencia (Period.between) entre la fecha de nacimiento y la fecha actual del sistema, e imprime el resultado detallado en años, meses y días.
```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

/**
 * @author USUARIO
 */
import java.time.LocalDate; // Importa la clase para manipular fechas.
import java.time.Period;    // Importa la clase para calcular la diferencia entre fechas.
import java.util.Scanner;   // Importa la clase para la entrada de datos.

public class parteSeisprimero {
    public static void main(String[] args) {
        // Método principal.

        Scanner sc = new Scanner(System.in);
        // Inicializa el objeto Scanner.

        System.out.print("Ingresa tu día de nacimiento: ");
        int dia = sc.nextInt();
        // Solicita y lee el día de nacimiento.

        System.out.print("Ingresa tu mes de nacimiento: ");
        int mes = sc.nextInt();
        // Solicita y lee el mes de nacimiento.

        System.out.print("Ingresa tu año de nacimiento: ");
        int anio = sc.nextInt();
        // Solicita y lee el año de nacimiento.

        LocalDate nacimiento = LocalDate.of(anio, mes, dia);
        // Crea un objeto LocalDate con la fecha de nacimiento ingresada.

        LocalDate hoy = LocalDate.now();
        // Obtiene la fecha actual del sistema.

        Period edad = Period.between(nacimiento, hoy);
        // Calcula la diferencia de tiempo exacta (Period) entre la fecha de nacimiento y hoy.

        System.out.println("\nTu edad exacta es:");
        // Imprime un encabezado.
        
        System.out.println(edad.getYears() + " años, " + edad.getMonths() + " meses y " +edad.getDays() + " días");
        // Imprime la edad exacta en años, meses y días usando los métodos del objeto Period.
        
        // sc.close(); // El código original no incluye el cierre del Scanner.
    }
}
```
---
## Parte 7

Este programa Java simula un cajero automático interactivo mediante un bucle do-while que presenta un menú de cuatro opciones: Consultar Saldo, Depositar Dinero, Retirar Dinero y Salir. El estado de la cuenta se mantiene en la variable saldo, inicialmente en cero. Las operaciones de depósito y retiro incluyen validaciones para asegurar que solo se procesen cantidades positivas y que los retiros no excedan el saldo disponible. La simulación continúa hasta que el usuario elige la opción 4

```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

/**
 * @author USUARIO
 */
import java.util.Scanner;
// Importa la clase Scanner.

public class parteSieteprimero {
    public static void main(String[] args) {
        // Método principal.

        Scanner sc = new Scanner(System.in);
        // Inicializa el objeto Scanner.
        
        double saldo = 0;
        // Inicializa el saldo de la cuenta en 0.0.
        
        int opcion;
        // Variable para almacenar la opción del menú elegida por el usuario.

        do {
            // Inicia el bucle do-while que controla el menú. Se ejecuta hasta que opcion sea 4.
            
            System.out.println("\ncajero ");
            // Imprime el encabezado del cajero.
            
            System.out.println("1 Consultar saldo");
            System.out.println("2 Depositar dinero");
            System.out.println("3 Retirar dinero");
            System.out.println("4 Salir");
            // Imprime las opciones del menú.
            
            System.out.print("Elige una opción: ");
            opcion = sc.nextInt();
            // Lee la opción elegida por el usuario.

            switch (opcion) {
                // Inicia el bloque switch para manejar las opciones.

                case 1:
                    System.out.println("Saldo actual: $" + saldo);
                    break;
                    // Muestra el saldo actual y sale del switch.

                case 2:
                    System.out.print("Cantidad a depositar: ");
                    double deposito = sc.nextDouble();
                    // Lee la cantidad a depositar.
                    
                    if (deposito > 0) {
                        // Valida que la cantidad sea positiva.
                        saldo += deposito;
                        // Realiza el depósito.
                        System.out.println("Deposito exitoso");
                    } else {
                        System.out.println("Cantidad no válida");
                    }
                    break;

                case 3:
                    System.out.print("Cantidad a retirar: ");
                    double retiro = sc.nextDouble();
                    // Lee la cantidad a retirar.
                    
                    if (retiro <= saldo && retiro > 0) {
                        // Valida que el retiro no exceda el saldo y que sea positivo.
                        saldo -= retiro;
                        // Realiza el retiro.
                        System.out.println("Retiro exitoso");
                    } else {
                        System.out.println("Fondos insuficientes o valor inválido");
                    }
                    break;

                case 4:
                    System.out.println("Gracias por usar el cajero");
                    break;
                    // Mensaje de salida. El bucle do-while lo detectará.

                default:
                    System.out.println("Opción no válida");
                    // Maneja cualquier opción fuera del menú.
            }

        } while (opcion != 4);
        // sc.close(); // El código original no incluye el cierre del Scanner.
    }
}
```
---
## Parte 8

Este programa Java solicita primero la cantidad de números que se van a ingresar. Luego, utiliza un bucle for para leer esa cantidad de números enteros, uno por uno. El programa inicializa las variables mayor y menor a los extremos de los posibles valores enteros para garantizar que el primer número ingresado establezca correctamente el máximo y el mínimo. Dentro del bucle, compara cada número ingresado con los valores actuales de mayor y menor para actualizarlos si es necesario. Al finalizar, imprime el número más grande y el más pequeño de toda la secuencia.
```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

/**
 * @author USUARIO
 */
import java.util.Scanner;
// Importa la clase Scanner para la entrada de datos.

public class parteOchoprimero {
    public static void main(String[] args) {
        // Método principal.

        Scanner sc = new Scanner(System.in);
        // Inicializa el objeto Scanner.

        System.out.print("Cuantos numeros vas a ingresar? ");
        // Pregunta al usuario la cantidad de números a procesar.
        
        int n = sc.nextInt();
        // Lee y guarda la cantidad de números en 'n'.

        int num;
        // Variable para almacenar el número ingresado en cada iteración.
        
        int mayor = Integer.MIN_VALUE; 
        // Inicializa 'mayor' con el valor entero más bajo posible para asegurar que el primer número sea mayor que él.
        
        int menor = Integer.MAX_VALUE;  
        // Inicializa 'menor' con el valor entero más alto posible para asegurar que el primer número sea menor que él.

        for (int i = 1; i <= n; i++) {
            // Inicia el bucle que se repetirá 'n' veces.

            System.out.print("Numero " + i + ": ");
            // Solicita el número actual.
            
            num = sc.nextInt();
            // Lee el número.

            if (num > mayor) {
                // Compara si el número actual es mayor que el máximo registrado.
                mayor = num;
                // Si es así, actualiza 'mayor'.
            }

            if (num < menor) {
                // Compara si el número actual es menor que el mínimo registrado.
                menor = num;
                // Si es así, actualiza 'menor'.
            }
        }

        System.out.println("\nEl numero mayor es: " + mayor);
        // Imprime el valor final del número mayor.
        
        System.out.println("El numero menor es: " + menor);
        // Imprime el valor final del número menor.
    }
}
```
---
## Parte 9
Este programa Java solicita una oración de texto al usuario. Primero, limpia los espacios extra en los bordes y valida que se haya ingresado texto. Luego, divide la oración en un arreglo de palabras utilizando los espacios como separadores. Finalmente, calcula la cantidad total de palabras y la longitud promedio de las mismas, sumando la longitud de cada palabra y dividiéndola por el conteo total. Los dos resultados son impresos en la consola.
```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

/**
 * @author USUARIO
 */
import java.util.Scanner;
// Importa la clase Scanner para la entrada de datos.

public class parteNueveprimero {
    public static void main(String[] args) {
        // Método principal.

        Scanner sc = new Scanner(System.in);
        // Inicializa el objeto Scanner.

        System.out.print("Ingresa una oracion: ");
        // Solicita la oración al usuario.
        
        String oracion = sc.nextLine();
        // Lee la línea completa ingresada por el usuario.

        oracion = oracion.trim();
        // Elimina los espacios en blanco al inicio y al final de la oración.
        
        if (oracion.isEmpty()) {
            // Verifica si la oración está vacía después de trim.
            System.out.println("No ingresaste ninguna palabra");
            // Imprime un mensaje de error.
            return;
            // Termina la ejecución del programa.
        }

        String[] palabras = oracion.split("\\s+");
        // Divide la oración en un arreglo de palabras usando cualquier secuencia de espacios como delimitador.

        int cantidadPalabras = palabras.length;
        // Obtiene la cantidad total de palabras del arreglo.
        
        int sumaLongitudes = 0;
        // Inicializa un acumulador para la suma de las longitudes de las palabras.

        for (String palabra : palabras) {
            // Bucle for-each que itera sobre cada palabra.
            sumaLongitudes += palabra.length();
            // Acumula la longitud de la palabra actual.
        }

        double promedio = (double) sumaLongitudes / cantidadPalabras;
        // Calcula el promedio. (double) asegura que la división sea decimal.

        System.out.println("\nLa oracion contiene " + cantidadPalabras + " palabras");
        // Imprime el conteo total de palabras.
        
        System.out.println("La longitud promedio de las palabras es: " + promedio);
        // Imprime el promedio de la longitud de las palabras.
        
        // sc.close(); // El código original no incluye el cierre del Scanner.
    }
}
```
---
## Parte 10
Este programa Java verifica si una contraseña ingresada por el usuario cumple con los requisitos mínimos de seguridad. La verificación se realiza en un método auxiliar (validarContrasena) que requiere que la cadena tenga una longitud de al menos 8 caracteres y que contenga obligatoriamente al menos una letra mayúscula, una letra minúscula y un dígito (número). El método principal lee la contraseña, llama a la función de validación e imprime si la contraseña es "válida" o "NO válida", detallando los requisitos faltantes.

```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

/**
 * @author USUARIO
 */
import java.util.Scanner;
// Importa la clase Scanner para la entrada de datos.

public class parteDiezprimero {

    // --- Método Auxiliar de Validación ---
    public static boolean validarContrasena(String pass) {

        if (pass.length() < 8) {
            // Regla 1: Verifica si la longitud es menor a 8 caracteres.
            return false; 
            // Si es menor, retorna false inmediatamente.
        }

        boolean tieneMayus = false;
        boolean tieneMinus = false;
        boolean tieneNumero = false;
        // Inicializa las banderas de verificación en false.


        for (int i = 0; i < pass.length(); i++) {
            // Bucle que recorre cada carácter de la cadena.
            
            char c = pass.charAt(i);
            // Obtiene el carácter actual.

            if (Character.isUpperCase(c)) {
                // Comprueba si el carácter es una letra mayúscula.
                tieneMayus = true;
            }
            if (Character.isLowerCase(c)) {
                // Comprueba si el carácter es una letra minúscula.
                tieneMinus = true;
            }
            if (Character.isDigit(c)) {
                // Comprueba si el carácter es un dígito (número).
                tieneNumero = true;
            }
        }

        // Retorna verdadero solo si TODAS las banderas son verdaderas.
        return tieneMayus && tieneMinus && tieneNumero;
    }

    // --- Método Principal ---
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        // Inicializa el objeto Scanner.

        System.out.print("Ingresa una contraseña: ");
        // Solicita la contraseña.
        
        String contrasena = sc.nextLine();
        // Lee la línea completa (la contraseña).

        if (validarContrasena(contrasena)) {
            // Llama a la función de validación.
            System.out.println("Contraseña valida");
            // Imprime éxito si es válida.
        } else {
            System.out.println("Contraseña NOOOOO valida Debe tener:");
            System.out.println(" Al menos 8 caracteres");
            System.out.println("Mayúscula, minúscula y numero");
            // Imprime error y los requisitos si no es válida.
        }
    }
}
```
## Parte 1
Este código Java define una clase orientada a objetos (parteUnosegundo) diseñada para modelar una Persona. La clase utiliza el principio de encapsulación al declarar sus atributos (nombre, edad, documento) como privados. Proporciona un constructor para crear y inicializar objetos, métodos accesores (Getters y Setters) para leer y modificar los datos, y un método de utilidad (esMayorDeEdad) que devuelve un booleano para verificar si la persona tiene 18 años o más. Este es un ejemplo fundamental de modelado de datos en POO.
```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

/**
 * @author USUARIO
 */

public class parteUnosegundo {
    // La clase define la plantilla para los objetos Persona.

    private String nombre;
    private int edad;
    private String documento;
    // Atributos de instancia, declarados como privados para la encapsulación.

    // --- Constructor (Aunque se llama Persona, debería coincidir con el nombre de la clase) ---
    public Persona(String nombre, int edad, String documento) {
        this.nombre = nombre;
        this.edad = edad;
        this.documento = documento;
        // Inicializa los atributos del objeto con los valores pasados como parámetros.
    }

    // --- Getters y Setters ---
    public String getNombre() {
        return nombre;
    }
    // Getter para 'nombre'.

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }
    // Setter para 'nombre'.

    public int getEdad() {
        return edad;
    }
    // Getter para 'edad'.

    public void setEdad(int edad) {
        this.edad = edad;
    }
    // Setter para 'edad'.

    public String getDocumento() {
        return documento;
    }
    // Getter para 'documento'.

    public void setDocumento(String documento) {
        this.documento = documento;
    }
    // Setter para 'documento'.

    // --- Método de Comportamiento ---
    public boolean esMayorDeEdad() {
        return edad >= 18;
        // Devuelve verdadero si la edad es 18 o más, falso en caso contrario.
    }
}
```
## Parte 2
Este código Java define una clase orientada a objetos (parteDossegundo) que representa un Vehículo con atributos privados (marca, modelo, velocidad) para encapsular su estado. La velocidad se inicializa en 0 y solo puede ser modificada a través de dos métodos de comportamiento: acelerar(int incremento) y frenar(int decremento). Estos métodos controlan la lógica de negocio, asegurando que la aceleración sea positiva y que la velocidad nunca descienda por debajo de cero al frenar. Este es un ejemplo de cómo se modelan objetos con estado y acciones en POO.
```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

/**
 * @author USUARIO
 */
public class parteDossegundo {
    // La clase modela un vehículo.

    private String marca;
    private String modelo;
    private int velocidad;
    // Atributos privados para la marca, modelo y velocidad.

    // --- Constructor ---
    public Vehiculo(String marca, String modelo) {
        this.marca = marca;
        this.modelo = modelo;
        this.velocidad = 0; 
        // Inicializa la marca, el modelo y establece la velocidad inicial en 0.
    }

    // --- Getters y Setters ---
    public String getMarca() {
        return marca;
    }

    public void setMarca(String marca) {
        this.marca = marca;
    }

    public String getModelo() {
        return modelo;
    }

    public void setModelo(String modelo) {
        this.modelo = modelo;
    }

    public int getVelocidad() {
        return velocidad;
    }
    // No hay setter para velocidad, ya que se modifica con acelerar/frenar.

    // --- Métodos de Comportamiento ---
    public void acelerar(int incremento) {
        if (incremento > 0) {
            velocidad += incremento;
            // Aumenta la velocidad si el incremento es positivo.
        }
    }

    public void frenar(int decremento) {
        if (decremento > 0) {
            velocidad -= decremento;
            // Disminuye la velocidad.
            if (velocidad < 0) {
                // Validación para evitar que la velocidad sea negativa.
                velocidad = 0;
            }
        }
    }
}
```
---
## Parte 3
Este código Java define la clase CuentaBancaria utilizando la POO, la cual encapsula el estado de una cuenta (titular, número y saldo). El constructor asegura que el saldo inicial sea no negativo. La clase expone métodos clave de comportamiento: depositar y retirar. Ambos métodos incluyen validación de lógica de negocio: depositar solo acepta cantidades positivas, y retirar verifica tanto una cantidad positiva como la suficiencia de fondos antes de modificar el saldo. El método mostrarSaldo proporciona una forma de consultar el estado de la cuenta.
```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

/**
 * @author USUARIO
 */
public class parteTressegundo {
    // La clase modela una cuenta bancaria.

    private String titular;
    private String numeroCuenta;
    private double saldo;
    // Atributos privados para la encapsulación.

    // --- Constructor ---
    public CuentaBancaria(String titular, String numeroCuenta, double saldoInicial) {
        this.titular = titular;
        this.numeroCuenta = numeroCuenta;
        this.saldo = Math.max(saldoInicial, 0); 
        // Inicializa el saldo asegurando que no sea negativo (mínimo 0).
    }

    // --- Getters ---
    public String getTitular() {
        return titular;
    }

    public String getNumeroCuenta() {
        return numeroCuenta;
    }

    public double getSaldo() {
        return saldo;
    }

    // --- Métodos de Comportamiento ---
    public void depositar(double cantidad) {
        if (cantidad > 0) {
            saldo += cantidad;
            // Realiza el depósito si la cantidad es positiva.
        } else {
            System.out.println("No se puede depositar una cantidad negativa");
        }
    }

    public void retirar(double cantidad) {
        if (cantidad <= 0) {
            // Error: cantidad no válida.
            System.out.println("Cantidad invalida para retirar");
        } else if (cantidad > saldo) {
            // Error: fondos insuficientes.
            System.out.println("Fondos insuficientes no se puede retirar más del saldo");
        } else {
            saldo -= cantidad;
            // Realiza el retiro.
        }
    }

    public void mostrarSaldo() {
        System.out.println("Saldo actual: $" + saldo);
    }
}
```
## Parte 4

Este código Java define la clase Estudiante, la cual encapsula el estado de un estudiante (nombre, programa) y una colección de sus calificaciones (ArrayList). La clase proporciona el método agregarCalificacion, que valida que las notas estén entre 0 y 5. Incluye métodos para el cálculo de rendimiento, específicamente calcularPromedio (maneja la ausencia de notas) y aprobo (que determina si el promedio es 3.0 o superior). Este es un ejemplo de cómo se utiliza la POO para gestionar colecciones de datos y realizar cálculos de lógica de negocio.
```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

/**
 * @author USUARIO
 */

import java.util.ArrayList;
// Importa la clase ArrayList para gestionar la lista de notas.

public class parteCuatrosegundo {

    private String nombre;
    private String programa;
    private ArrayList<Double> calificaciones;
    // Atributos privados, incluyendo la lista de calificaciones.

    // --- Constructor ---
    public Estudiante(String nombre, String programa) {
        this.nombre = nombre;
        this.programa = programa;
        this.calificaciones = new ArrayList<>();
        // Inicializa los datos y crea una nueva lista vacía para las notas.
    }

    // --- Método para agregar notas ---
    public void agregarCalificacion(double nota) {
        if (nota >= 0 && nota <= 5) {
            // Verifica que la nota esté en el rango [0, 5].
            calificaciones.add(nota);
        } else {
            System.out.println("Calificacion invalida");
        }
    }

    // --- Método para calcular el promedio ---
    public double calcularPromedio() {
        if (calificaciones.isEmpty()) {
            // Devuelve 0 si no hay notas para evitar la división por cero.
            return 0;
        }

        double suma = 0;
        for (double nota : calificaciones) {
            // Itera y suma todas las calificaciones.
            suma += nota;
        }

        return suma / calificaciones.size();
        // Calcula y devuelve el promedio.
    }

    // --- Método para verificar si aprobó ---
    public boolean aprobo() {
        return calcularPromedio() >= 3.0;
        // El estudiante aprueba si el promedio es 3.0 o superior.
    }

    // --- Getters ---
    public String getNombre() {
        return nombre;
    }

    public String getPrograma() {
        return programa;
    }
}
```
---
## Parte 5
Este código define una jerarquía de clases: Animal como clase base, y Perro y Gato como subclases. El ejemplo ilustra la Herencia (las subclases obtienen el método base) y el Polimorfismo (las subclases sobrescriben el método hacerSonido() para un comportamiento específico). En el método main, se utilizan referencias de tipo Animal para apuntar a objetos Perro y Gato, demostrando que Java ejecuta la implementación correcta del método (Perro o Gato) en tiempo de ejecución, un pilar fundamental de la POO.
```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

// Esta clase contiene las otras clases (no es una práctica estándar, pero funciona)
public class parteCincosegundo {

    // --- Superclase ---
    class Animal {
        public void hacerSonido() {
            System.out.println("el animal hace un sonido");
        }
    }

    // --- Subclase con Herencia y Sobrescritura ---
    class Perro extends Animal {
        @Override
        public void hacerSonido() {
            // Sobrescribe el método de Animal
            System.out.println("el perro dice: Guau");
        }
    }

    // --- Subclase con Herencia y Sobrescritura ---
    class Gato extends Animal {
        @Override
        public void hacerSonido() {
            // Sobrescribe el método de Animal
            System.out.println("el gato dice: Miau");
        }
    }

    // --- Clase de Prueba (ejecución) ---
    public class Main {
        public static void main(String[] args) {

            // Polimorfismo: Una referencia de la superclase (Animal) 
            // apunta a objetos de las subclases (Perro/Gato).
            Animal a1 = new Perro();
            Animal a2 = new Gato(); 

            // Se llama al método, pero se ejecuta la versión de la subclase real.
            a1.hacerSonido(); // Resultado: "el perro dice: Guau"
            a2.hacerSonido(); // Resultado: "el gato dice: Miau"
        }
    }
}
```
---
## Parte 6
Este código Java establece un sistema de gestión de inventario utilizando dos clases orientadas a objetos: Producto (que encapsula el nombre, precio y cantidad, y calcula su valor individual) e Inventario (que gestiona una colección de objetos Producto mediante un ArrayList). La clase Inventario demuestra Composición y ofrece funcionalidades para agregar, buscar y calcular el valor total de todos los productos en stock, delegando el cálculo individual a cada objeto Producto.
```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

/**
 * @author USUARIO
 */

import java.util.ArrayList; 
// Necesario para usar la estructura dinámica ArrayList.

public class parteSeissegundo {
} 

// --- Clase Producto ---
class Producto {
    private String nombre;
    private double precio;
    private int cantidad;
    // Atributos encapsulados.

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
        // Constructor para inicializar el objeto.
    }

    // Getters para acceder a los valores.
    public String getNombre() {
        return nombre;
    }

    public double getPrecio() {
        return precio;
    }

    public int getCantidad() {
        return cantidad;
    }

    public double calcularValor() {
        return precio * cantidad;
        // Método que calcula el valor total de este producto.
    }
}

// --- Clase Inventario (Composición) ---
class Inventario {
    private ArrayList<Producto> productos = new ArrayList<>();
    // Composición: Inventario tiene una lista de Productos.

    public void agregarProducto(Producto producto) {
        productos.add(producto);
        // Agrega un producto a la lista.
    }

    public Producto buscarProducto(String nombre) {
        for (Producto p : productos) {
            // Itera sobre todos los productos.
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                // Compara el nombre sin distinguir mayúsculas/minúsculas.
                return p;
            }
        }
        return null; // Devuelve null si no lo encuentra.
    }

    public double calcularValorTotal() {
        double total = 0;
        for (Producto p : productos) {
            // Delega el cálculo del valor a cada objeto Producto.
            total += p.calcularValor();
        }
        return total;
    }
}

// --- Clase de Ejecución de Prueba ---
public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();

        // Agregando productos al inventario
        inventario.agregarProducto(new Producto("Laptop", 2500.0, 3));
        inventario.agregarProducto(new Producto("Mouse", 20.0, 10));
        inventario.agregarProducto(new Producto("Teclado", 45.0, 5));

        // Prueba de búsqueda
        Producto buscado = inventario.buscarProducto("mouse");
        if (buscado != null)
            System.out.println("Producto encontrado: " + buscado.getNombre() + 
                               ", Valor: $" + buscado.calcularValor());

        // Prueba de valor total
        System.out.println("Valor total del inventario: $" + inventario.calcularValorTotal());
    }
}
```
---
## Parte 7
Este código Java define tres clases (Docente, Estudiante y Curso) para modelar una estructura académica. El núcleo es la clase Curso, que demuestra el concepto de Composición: un curso contiene (tiene una referencia a) un objeto Docente y una colección de objetos Estudiante. La clase Curso maneja la adición de estudiantes y, a través del método mostrarEstudiantes(), accede y presenta los datos de los objetos Docente y Estudiante (Delegación), ilustrando cómo los objetos trabajan juntos para cumplir una función.
```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

/**
 * @author USUARIO
 */

import java.util.ArrayList;

public class parteSietesegundo {
}

// --- Clase Docente ---
class Docente {
    private String nombre;

    public Docente(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}

// --- Clase Estudiante ---
class Estudiante {
    private String nombre;

    public Estudiante(String nombre) {
        this.nombre = nombre;
    }

    public String getNombre() {
        return nombre;
    }
}

// --- Clase Curso (Composición) ---
class Curso {
    private String nombreCurso;
    private Docente docente; // Composicion: El Curso tiene un Docente.
    private ArrayList<Estudiante> estudiantes; // Composicion: El Curso tiene una lista de Estudiantes.

    public Curso(String nombreCurso, Docente docente) {
        this.nombreCurso = nombreCurso;
        this.docente = docente; // Asigna el objeto Docente.
        this.estudiantes = new ArrayList<>(); // Inicializa la lista de Estudiantes.
    }

    public void agregarEstudiante(Estudiante est) {
        estudiantes.add(est);
    }

    public void mostrarEstudiantes() {
        System.out.println("Curso: " + nombreCurso);
        // Delegación: accede al nombre del docente a través del objeto 'docente'.
        System.out.println("Docente: " + docente.getNombre());
        System.out.println("Listado de estudiantes:");
        for (Estudiante e : estudiantes) {
            // Delegación: accede al nombre de cada estudiante.
            System.out.println(" - " + e.getNombre());
        }
    }
}

// --- Clase de Ejecución de Prueba ---
public class Main {
    public static void main(String[] args) {

        // 1. Crear el objeto Docente
        Docente d1 = new Docente("Profesora carla");

        // 2. Crear el objeto Curso, pasándole el Docente (Composición)
        Curso curso1 = new Curso("Programación I", d1);

        // 3. Crear y agregar Estudiantes
        curso1.agregarEstudiante(new Estudiante("Ana"));
        curso1.agregarEstudiante(new Estudiante("Luis"));
        curso1.agregarEstudiante(new Estudiante("Maria"));

        // 4. Mostrar el listado completo (Delegación)
        curso1.mostrarEstudiantes();
    }
}
```
---
## Parte 8
Este código define la clase base Figura con el método genérico calcularArea(). Tres subclases (Cuadrado, Circulo y Triangulo) heredan de Figura y sobrescriben este método para implementar la fórmula de área correcta para cada figura. El programa principal demuestra el Polimorfismo al utilizar variables de tipo Figura para referenciar instancias de las subclases. Al llamar al método calcularArea(), Java ejecuta automáticamente la implementación específica de cada objeto real, lo que permite tratar diferentes tipos de figuras de manera uniforme.
```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

/**
 * @author USUARIO
 */

public class parteOchosegundo {
    // Clase principal, contiene las definiciones anidadas
}

// --- Superclase ---
class Figura {
    public double calcularArea() {
        return 0;
        // Método base que será sobrescrito.
    }
}

// --- Subclase Cuadrado ---
class Cuadrado extends Figura {
    private double lado;

    public Cuadrado(double lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        // Implementación específica: lado * lado
        return lado * lado;
    }
}

// --- Subclase Circulo ---
class Circulo extends Figura {
    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        // Implementación específica: PI * radio^2
        return Math.PI * radio * radio;
    }
}

// --- Subclase Triangulo ---
class Triangulo extends Figura {
    private double base;
    private double altura;

    public Triangulo(double base, double altura) {
        this.base = base;
        this.altura = altura;
    }

    @Override
    public double calcularArea() {
        // Implementación específica: (base * altura) / 2
        return (base * altura) / 2;
    }
}

// --- Clase de Ejecución de Prueba (Polimorfismo en acción) ---
public class Main {
    public static void main(String[] args) {

        // Polimorfismo: Referencias Figura apuntan a diferentes objetos
        Figura f1 = new Cuadrado(4.0); 
        Figura f2 = new Circulo(5.0);
        Figura f3 = new Triangulo(6.0, 8.0);

        // Se llama al mismo método en diferentes objetos
        System.out.println("Area del Cuadrado (lado 4): " + f1.calcularArea()); 
        System.out.println("Area del Círculo (radio 5): " + f2.calcularArea());
        System.out.println("Area del Triangulo (b=6, a=8): " + f3.calcularArea());
    }
}
```
---
## Parte 9
Este código Java define la clase Personaje para modelar entidades en una simulación de combate, encapsulando su estado (nombre, vida, poder). El método clave es atacar(Personaje enemigo), que ilustra la interacción entre objetos, ya que una instancia de Personaje es capaz de modificar el estado interno (la vida) de otra instancia. El método main utiliza un bucle while para simular un combate por turnos hasta que solo un personaje (estaVivo()) quede en pie, demostrando cómo la POO se utiliza para modelar procesos dinámicos y colaborativos.
```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

/**
 * @author USUARIO
 */

public class parteNuevesegundo {
    // Clase principal (contenedor)
}

// --- Clase Personaje ---
class Personaje {
    private String nombre;
    private int vida;
    private int poder;
    // Atributos privados (Estado).

    public Personaje(String nombre, int vida, int poder) {
        this.nombre = nombre;
        this.vida = vida;
        this.poder = poder;
    }

    public String getNombre() {
        return nombre;
    }

    public int getVida() {
        return vida;
    }
    // Getters

    // --- Método de Interacción ---
    public void atacar(Personaje enemigo) {
        System.out.println(nombre + " ataca a " + enemigo.nombre + " causando " + poder + " de daño");

        enemigo.vida -= poder; // Modifica el estado del objeto enemigo

        if (enemigo.vida < 0) {
            enemigo.vida = 0;
        }

        System.out.println("La vida de " + enemigo.nombre + " ahora es: " + enemigo.vida);
    }

    // --- Método de Consulta de Estado ---
    public boolean estaVivo() {
        return vida > 0;
    }
}

// --- Clase de Ejecución de Prueba (Simulación) ---
public class Main {
    public static void main(String[] args) {

        // 1. Creación de instancias (Objetos)
        Personaje p1 = new Personaje("Guerrero", 100, 15);
        Personaje p2 = new Personaje("Mago", 80, 20);

        System.out.println("Comienza el combate!");

        // 2. Simulación por turnos
        while (p1.estaVivo() && p2.estaVivo()) {
            
            // Turno del Guerrero
            p1.atacar(p2); 

            // Verificar si el Mago murió antes de que el Mago pueda atacar
            if (!p2.estaVivo()) break; 

            // Turno del Mago
            p2.atacar(p1);
        }

        // 3. Determinación del ganador
        if (p1.estaVivo()) {
            System.out.println("\nEl ganador es: " + p1.getNombre());
        } else if (p2.estaVivo()) {
            System.out.println("\nEl ganador es: " + p2.getNombre());
        } else {
            System.out.println("\nAmbos personajes han caído (Empate)");
        }
    }
}
```
---
## Parte 10
Este código Java define la clase Reloj, un ejemplo de Encapsulación donde los atributos del tiempo (hora, minuto, segundo) son privados. El comportamiento crucial está en el método incrementarSegundo(), que gestiona de manera interna la compleja lógica del tiempo (el rollover de 60 segundos a un minuto, 60 minutos a una hora, y 24 horas a 0). Este diseño permite que el estado del objeto sea modificado únicamente de forma controlada y consistente a través de sus propios métodos, un principio fundamental de la Programación Orientada a Objetos.
```java
/*
 * [Comentarios de plantilla]
 */
package com.mycompany.ejerciciopluss;

/**
 * @author USUARIO
 */
public class parteDiezsegundo {
    
}

// --- Clase Reloj (Simulación) ---
class Reloj {
    private int hora;
    private int minuto;
    private int segundo;
    // Atributos privados para la encapsulación del tiempo.

    public Reloj(int hora, int minuto, int segundo) {
        // Validación en el constructor para asegurar estado válido
        if (hora >= 0 && hora < 24) this.hora = hora;
        if (minuto >= 0 && minuto < 60) this.minuto = minuto;
        if (segundo >= 0 && segundo < 60) this.segundo = segundo;
    }

    // --- Lógica principal del comportamiento ---
    public void incrementarSegundo() {
        segundo++;

        if (segundo == 60) {
            segundo = 0;
            minuto++; // Rollover a minuto
        }

        if (minuto == 60) {
            minuto = 0;
            hora++; // Rollover a hora
        }

        if (hora == 24) {
            hora = 0; // Rollover a día (medianoche)
        }
    }

    // --- Método de acceso al estado (Formato de salida) ---
    public String mostrarHora() {
        return String.format("%02d:%02d:%02d", hora, minuto, segundo);
    }
}

// --- Clase de Ejecución de Prueba ---
public class Main {
    public static void main(String[] args) {

        // 1. Crear un objeto Reloj, inicializado a casi medianoche
        Reloj reloj = new Reloj(23, 59, 58);

        // 2. Simulación: Mostrar y luego avanzar el tiempo
        System.out.println("Hora inicial: " + reloj.mostrarHora()); // 23:59:58

        reloj.incrementarSegundo(); // Aumenta a 23:59:59
        System.out.println("Después de 1s: " + reloj.mostrarHora());

        reloj.incrementarSegundo(); 
        // Aumenta a 00:00:00 (doble rollover: segundo->minuto->hora->día)
        System.out.println("Después de 2s: " + reloj.mostrarHora()); 
    }
}
```
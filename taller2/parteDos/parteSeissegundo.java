/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciopluss;

/**
 *
 * @author USUARIO
 */
public class parteSeissegundo {
}
class Producto {
    private String nombre;
    private double precio;
    private int cantidad;

    public Producto(String nombre, double precio, int cantidad) {
        this.nombre = nombre;
        this.precio = precio;
        this.cantidad = cantidad;
    }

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
    }
}

class Inventario {
    private ArrayList<Producto> productos = new ArrayList<>();

    public void agregarProducto(Producto producto) {
        productos.add(producto);
    }

    public Producto buscarProducto(String nombre) {
        for (Producto p : productos) {
            if (p.getNombre().equalsIgnoreCase(nombre)) {
                return p;
            }
        }
        return null;
    }

    public double calcularValorTotal() {
        double total = 0;
        for (Producto p : productos) {
            total += p.calcularValor();
        }
        return total;
    }
}

public class Main {
    public static void main(String[] args) {
        Inventario inventario = new Inventario();

        inventario.agregarProducto(new Producto("Laptop", 2500.0, 3));
        inventario.agregarProducto(new Producto("Mouse", 20.0, 10));
        inventario.agregarProducto(new Producto("Teclado", 45.0, 5));

        Producto buscado = inventario.buscarProducto("mouse");
        if (buscado != null)
            System.out.println("Producto encontrado: " + buscado.getNombre());
        else
            System.out.println("Producto no encontrado");

        System.out.println("Valor total del inventario: $" + inventario.calcularValorTotal());
    }
}


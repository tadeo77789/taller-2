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

public class parteDiezprimero {

    public static boolean validarContrasena(String pass) {

        if (pass.length() < 8) {
            return false; 
        }

        boolean tieneMayus = false;
        boolean tieneMinus = false;
        boolean tieneNumero = false;


        for (int i = 0; i < pass.length(); i++) {
            char c = pass.charAt(i);

            if (Character.isUpperCase(c)) {
                tieneMayus = true;
            }
            if (Character.isLowerCase(c)) {
                tieneMinus = true;
            }
            if (Character.isDigit(c)) {
                tieneNumero = true;
            }
        }

        return tieneMayus && tieneMinus && tieneNumero;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa una contraseña: ");
        String contrasena = sc.nextLine();

        if (validarContrasena(contrasena)) {
            System.out.println("Contraseña valida");
        } else {
            System.out.println("Contraseña NOOOOO valida Debe tener:");
            System.out.println(" Al menos 8 caracteres");
            System.out.println("Mayúscula, minúscula y numero");
        }
    }
}

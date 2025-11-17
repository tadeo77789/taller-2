/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.mycompany.ejerciciopluss;

/**
 *
 * @author USUARIO
 */
import java.time.LocalDate;
import java.time.Period;
import java.util.Scanner;

public class parteSeisprimero {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        System.out.print("Ingresa tu día de nacimiento: ");
        int dia = sc.nextInt();

        System.out.print("Ingresa tu mes de nacimiento: ");
        int mes = sc.nextInt();

        System.out.print("Ingresa tu año de nacimiento: ");
        int anio = sc.nextInt();

        LocalDate nacimiento = LocalDate.of(anio, mes, dia);

        LocalDate hoy = LocalDate.now();

        Period edad = Period.between(nacimiento, hoy);

        System.out.println("\nTu edad exacta es:");
        System.out.println(edad.getYears() + " años, " + edad.getMonths() + " meses y " +edad.getDays() + " días");
    }
}

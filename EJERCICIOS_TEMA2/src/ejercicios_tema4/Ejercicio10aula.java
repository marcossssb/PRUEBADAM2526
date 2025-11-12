/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_tema4;

import java.util.Scanner;

/**
 *
 * @author Alumno
 */
public class Ejercicio10aula {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("\n==============================");
        System.out.println("\n--- FORMATO 24 HORAS  ---");
        System.out.println("\n==============================");
        System.out.print("Introduce la primera hora: ");
        int hora1 = sc.nextInt();
        System.out.print("Introduce los minutos: ");
        int min1 = sc.nextInt();
        System.out.print("Introduce la segunda hora: ");
        int hora2 = sc.nextInt();
        System.out.print("Introduce los minutos: ");
        int min2 = sc.nextInt();
        System.out.println("La diferencia en minutos es: " + horaMins(hora1, hora2, min1, min2));
    }

    public static int horaMins(int h1, int h2, int m1, int m2) {
        int resultado = ((h1 - h2) * 60) + (m1 - m2);
        if (resultado < 0) {
            resultado *= -1;
        }
        return resultado;

    }
}

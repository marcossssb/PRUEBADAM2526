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
public class Ejercicio15aula {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce una cantidad: ");
        int cant = sc.nextInt();
        System.out.print("Introduce un valor minimo: ");
        int min = sc.nextInt();
        System.out.print("Introduce un valor maximo: ");
        int max = sc.nextInt();
        nAleatorios(cant, max, min);
    }

    public static void nAleatorios(int cantidad, int vMax, int vMin) {
        int aleatorio = 0;
        for (int i = 0; i < cantidad; i++) {
            aleatorio = (int) (Math.random() * (vMax - vMin + 1)) + vMin;
            System.out.println(aleatorio);
        }
    }
}

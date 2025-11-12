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
public class Ejercicio9aula {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce la cantidad de numeros pares que quieres: ");
        int ncant = sc.nextInt();
        nPares(ncant);
    }

    public static void nPares(int n) {
        int npares = 0;
        for (int i = 0; i < n; i ++) {
            npares += 2;
            System.out.println(npares);
        }

    }
}

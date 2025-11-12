/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_tema3;

import java.util.Scanner;

/**
 *
 * @author Alumno
 */
public class Ejercicio8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nota = 0, suma = 0;
        for (int i = 0; i < 10; i++) {
            System.out.print("Introduce la nota: ");
            nota = sc.nextInt();
            suma += nota;
            if (nota < 0 || nota > 10) {
                i = 10;

            }
        }
        if (nota < 0 || nota > 10) {
            System.out.println("ERROR. Nota no valida");
        } else {
            System.out.println("La media es: " + (suma / 10));
        }
    }
}

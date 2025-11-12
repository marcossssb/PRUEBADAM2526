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
public class Ejercicio12 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int nota;
        boolean suspenso = false;
        for (int i = 1; i <= 5; i++) {
            System.out.print("Introduce la nota: ");
            nota = sc.nextInt();
            suspenso = (nota < 5) ? true : false;
        }
        if (suspenso) {
            System.out.println("Hay alumnos suspensos");
        } else {
            System.out.println("No hay alumnos suspensos");

        }

    }
}

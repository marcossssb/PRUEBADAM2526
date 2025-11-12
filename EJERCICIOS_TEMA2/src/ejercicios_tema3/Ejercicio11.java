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
public class Ejercicio11 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num;
        int factorial = 1;
        System.out.print("Introduce un numero: ");
        num = sc.nextInt();
        for (int i = num; i > 0; i--) {
            factorial *= i;
        }
        System.out.println(factorial);
    }
}

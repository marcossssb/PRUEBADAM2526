/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_tema4;

import static ejercicios_tema4.Ejercicio13aula.primo;
import java.util.Scanner;

/**
 *
 * @author Alumno
 */
public class Ejercicio14aula {

    public static void main(String[] args) {
        Scanner sc = new java.util.Scanner(System.in);
        System.out.println("Introduce el primer numero: ");
        int num1 = sc.nextInt();
        System.out.println("Introduce el segundo numero: ");
        int num2 = sc.nextInt();
        if (sumaDivisores(num1) == num2) {
            System.out.println("Son amgios");
        } else {
            System.out.println("No son amgios");

        }

    }

    public static int sumaDivisores(int n) {
        int divisores = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0 && i != n) {
                divisores += i;
            }
        }
        return divisores;
    }

}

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
public class TrianguloPascal {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("La formula es n!/(m!(n-m)!) ");
        System.out.print("Introduce n: ");
        int n = sc.nextInt();

        for (int i = 0; i < n; i++) {
            for (int s = 0; s < n - i - 1; s++) {
                System.out.print(" ");
            }
            for (int j = 0; j <= i; j++) {
                System.out.print(pascal(i, j) + " ");
            }
            System.out.println();
        }
    }

    static long pascal(long n, long m) {
        return factorizar(n) / (factorizar(m) * (factorizar(n - m)));
    }

    static long factorizar(long num) {
        long resultado = 1;

        for (int i = 1; i <= num; i++) {
            resultado *= i;
        }
        return  resultado;
    }
}

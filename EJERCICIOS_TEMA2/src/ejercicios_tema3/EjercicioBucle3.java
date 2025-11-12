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
public class EjercicioBucle3 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("1. Sumar.\n" + "2. Restar.\n" + "3. Multiplicar\n" + "4. Salir");
        int operador = sc.nextInt() - 1;
        switch (operador) {
            case 3:
                System.out.println("programa finalizado");
                break;
            case 0, 1, 2:
                System.out.print("Introduce el primer numero: ");
                double num1 = sc.nextDouble();
                System.out.print("Introduce el segundo numero: ");
                double num2 = sc.nextDouble();
                double[] operadores = {num1 + num2, num1 - num2, num1 * num2};
                System.out.println(operadores[operador]);
            default:
                throw new AssertionError();
        }

    }
}

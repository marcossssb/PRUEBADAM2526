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
public class Ejercicio15 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        
        System.out.print("Introduce un numero: ");
        int num = sc.nextInt();
        
        for (int j = 0; j < num; j++) {
            System.out.println("");
            for (int i = j; i < num; i++) {
                System.out.print("*");
            }
        }
    }
}

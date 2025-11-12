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
public class Ejercicio8aula {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el valor de x1: ");
        double x1 = sc.nextDouble();
        System.out.print("Introduce el valor de x2: ");
        double x2 = sc.nextDouble();
        System.out.print("Introduce el valor de y1: ");
        double y1 = sc.nextDouble();
        System.out.print("Introduce el valor de y2: ");
        double y2 = sc.nextDouble();
        
        System.out.print("La distancia es: "+ distancia(x1,x2,y1,y2));
    }

    public static double distancia (double x1, double x2, double y1, double y2) {
        return Math.sqrt((Math.pow((x1 - x2), 2)) + (Math.pow((y1 - y2), 2)));
    }
}

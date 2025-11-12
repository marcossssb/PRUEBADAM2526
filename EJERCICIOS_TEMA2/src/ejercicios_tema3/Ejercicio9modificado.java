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
public class Ejercicio9modificado {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int num = 0, multiplicador = 0, tabla = 0;
        for (int j = 0; j <= 4; j++) {
            System.out.println("tabla del: "+j);
            for (int i = 0; i < 10; i++) {
                multiplicador += 1;
                tabla = j * multiplicador;
                System.out.println(j + "*" + multiplicador + " = " + tabla);

            }
            multiplicador = 0;
        }
        
         for (int j = 6; j <= 10; j++) {
            System.out.println("tabla del: "+j);
            for (int i = 0; i < 10; i++) {
                multiplicador += 1;
                tabla = j * multiplicador;
                System.out.println(j + "*" + multiplicador + " = " + tabla);

            }
            multiplicador = 0;
        }
    }
}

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
public class EjercicioBucle5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String contraseña, adivinar = null; 
        System.out.println("Introduce la contraseña");
        contraseña = sc.nextLine();
        
        while(!contraseña.equals(adivinar)){
            System.out.println("Intenta adivinar la contraseña");
            adivinar = sc.nextLine();            adivinar = sc.nextLine();

        }
        System.out.println("LA HAS ACERTADO");
    }
}

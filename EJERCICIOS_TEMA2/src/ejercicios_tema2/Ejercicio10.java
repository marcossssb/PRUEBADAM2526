/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_tema2;

/**
 *
 * @author Alumno
 */
/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */


import ejercicios_tema2.*;
import java.util.Scanner;

/**
 *
 * @author Alumno
 */
public class Ejercicio10 {

    /**
     * @param args the command line arguments
     */
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.println("introduce tu nota entre 0 y 10");
        int nota = sc.nextInt();
        switch (nota) {
            case 0,1,2,3,4:
                System.out.println("has suspendido=(");
                break;
            case 5:
                System.out.println("suficiente");
                break;
            case 6:
                System.out.println("bien");
                break;
            case 7,8:
                System.out.println("notable");
                break;
            case 9,10:
                System.out.println("sobresaliente");
                break;
                
            default: System.out.println("ERROR valores no validos, debe estar entre 0 y 10");
                throw new AssertionError();
        }
        
    }
    
}


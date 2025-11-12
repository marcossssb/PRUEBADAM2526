/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_tema2;

import java.util.Scanner;

/**
 *
 * @author Alumno
 */
public class Salario {
     public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
         System.out.println("introduce tu salario: ");
         double salario = sc.nextDouble();
         
         if(salario >= 3500){
             System.out.println("MUY BUEN SALARIO");
         }else if(salario >= 1500){
             System.out.println("BUEN SALARIO");
            }else if(salario >= 1000){
                System.out.println("MAL SALARIO");
                } else if(salario < 1000){
                  System.out.println("MUY MAL SALARIO");
                 }
       }
}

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
public class EjercicioBucle1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
       int num = 0;
       int suma = 0;
       while(num>=0){
           System.out.print("escribe un numero positivo, cuando quieras terminar pon uno negativo: ");
           num = sc.nextInt();
           while (num%2 == 0){
            suma= suma +num;
           
           }
       }

        System.out.println("la suma de numeros pares da: "+suma );
    }
    
    
}

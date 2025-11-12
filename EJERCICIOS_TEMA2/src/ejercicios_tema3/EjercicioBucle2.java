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
public class EjercicioBucle2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("introduce un numero positivo para una cuenta atras: ");
        int num = sc.nextInt();
        do{
            num--;
            System.out.println(num);
        }while(num>0);

        System.out.println("Despegue!" );
    }
    
    
}

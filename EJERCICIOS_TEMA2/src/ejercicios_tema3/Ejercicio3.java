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
public class Ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numSecreto = (int) (Math.random() * 100 + 1);
        int num = 0;
        while(num != numSecreto && num!=-1){
            System.out.print("Intenta averiguar el numero secreto entre el 1 y el 100: ");
            num = sc.nextInt();
            String proximidad = (num>numSecreto)? "El numero secreto es menor": "El numero secreto es mayor";
            System.out.println(proximidad);
        }
        if (num == numSecreto){
            System.out.println("LO HAS ACERTADO!! ERA: "+numSecreto);
        }
        
        
    }
    
}

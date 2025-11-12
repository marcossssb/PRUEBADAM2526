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
public class Temperatura {
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.println("introduce la temperatura: ");
        double temp = sc.nextInt();
        
       if(temp < 12 ){
           System.out.println("MUCHO FRIO");
        } else if(temp < 22 ){
           System.out.println(" FRIO");
            } else if(temp < 32 ){
             System.out.println("CALOR");
                } else if(temp >=32 ){
                System.out.println("MUCHO CALOR");
            }
    }
}

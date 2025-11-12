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
public class Ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        double medidaArbol = 0;
        double masAlto = 0;
        while (medidaArbol>=0 && medidaArbol!=-1){
            System.out.print("introduce la medida del arbol en cm: "); 
            medidaArbol = sc.nextDouble();
            masAlto = (medidaArbol >= masAlto)?  medidaArbol: masAlto;
        }
        
        if( medidaArbol < 0 && medidaArbol != -1){
            System.out.println("ERROR: el numero introducido es menor de cero");
        }else{
            System.out.println("el arbol mas alto mide: "+masAlto);
        }
    }
    
}

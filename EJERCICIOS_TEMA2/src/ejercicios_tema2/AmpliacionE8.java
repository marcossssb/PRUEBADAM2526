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
public class AmpliacionE8 {
    
    public static void main(String[] args){
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el primer numero(a*X^2): ");
        double a = sc.nextDouble();
        System.out.print("Introduce el segundo numero(b*X): ");
        double b = sc.nextDouble();
        System.out.print("Introduce el tercer numero(c*X): ");
        double c = sc.nextDouble();
        double numerador1 = (-(b)+Math.sqrt(Math.pow(b,2)-4*a*c));
        double numerador2 =  (-(b)-(Math.sqrt(Math.pow(b,2)-4*a*c)));
        double denominador = (2*a);
        
        if(denominador == 0 && numerador1!=0){
            System.out.println("ERROR: denominador es 0");
        }
        
        if(denominador == 0 && numerador2!=0){
            System.out.println("ERROR: denominador es 0");
        }
        
        double valorX1 = numerador1/denominador;
        double valorX2 = numerador2/denominador;
		
		System.out.print("El primer valor de X es: " + valorX1+ ", el segundo valor de X es: " + valorX2);

    
    }
    
}

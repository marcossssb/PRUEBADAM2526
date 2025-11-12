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
public class Ejercicio2 {
    public static void main(String[] args) {
        
        Scanner sc = new Scanner(System.in);
        int edad = 0, nAlumnos=0, suma= 0, nMayoresEdad = 0;
        while(edad>= 0){
            System.out.print("Introduce tu edad: ");
            edad = sc.nextInt();
            if(edad>=0){
                nAlumnos++;
                suma= suma + edad;
                nMayoresEdad = (edad>=18)? nMayoresEdad=nMayoresEdad+1:nMayoresEdad;
            }
           
        }
        double media= ((suma)/(nAlumnos));           
        
        System.out.println("El total de todas las edades da: "+(suma)+" la media es: "+media+". Hay "+nAlumnos+" alumnos y mayores de edad: "+nMayoresEdad);
    }
    
}

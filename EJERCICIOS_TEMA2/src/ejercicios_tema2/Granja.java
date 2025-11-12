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
public class Granja {
    
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("¿Que cantidad de comida compras diariamente? ");
        double comidaDiaria = sc.nextDouble();
        System.out.print("¿Cuantos animales tienes? ");
        double numAnimles = sc.nextDouble();
        System.out.print("¿Cuantos kilos come cada animal? ");
        double kilosPorAnimal = sc.nextDouble();
        double totalNecesario = kilosPorAnimal*numAnimles;
        
        String disponemosAlimento = (comidaDiaria >= (totalNecesario)) ? "si" : "no" ;
        if(disponemosAlimento == "si"){
        System.out.println("disponemos de alimento suficiente? "+disponemosAlimento );
        }else{
            System.out.println("faltan: " +(totalNecesario-comidaDiaria));
        }
       
    }
    
}

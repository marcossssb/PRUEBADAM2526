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
public class Ejercicio14 {
       public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        int diasMes = 0;
        System.out.print("Introduce el dia: ");
        int dia = sc.nextInt();
        
        System.out.print("Introduce el mes: ");
        int mes = sc.nextInt();
        
        System.out.print("Introduce el year: ");
        int year = sc.nextInt();
        
        diasMes = switch(mes) {
            case 4,6,9,11-> 30;
            case 2-> 28;
            default->31;
           };
        dia++;
        if(dia>diasMes){
            dia= 1;
            mes++;
        }

        
        if(mes>12){
            mes =1;
            year++;
        }
        if(year ==-1){
            year = 1;
        }
        
           System.out.println(dia+"/"+mes+"/"+year);
       }
 
      
}


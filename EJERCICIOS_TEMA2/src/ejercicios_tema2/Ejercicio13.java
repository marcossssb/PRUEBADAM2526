/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_tema2;


import java.util.Scanner;
import javax.swing.SwingConstants;

/**
 *
 * @author Alumno
 */
public class Ejercicio13 {
       public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce la hora: ");
        int hora = sc.nextInt();
        
        System.out.print("Introduce los minutos: ");
        int mins = sc.nextInt();
        
        System.out.print("Introduce los segundos: ");
        int segs = sc.nextInt();
        
    
        if (segs>=60){
            segs=00;
            mins++;
        }
        if (mins>=60){
            mins= 00;
            hora++;
        }
        if(hora==23){
            hora=00;
        }
        if (hora>24){
            System.out.println("ERROR: no puede ser mayor de 24");
        }else{
            segs++;
            System.out.print("hora + 1 segundo: "+hora+" : "+mins+" : "+segs);
        }
       }
 
      
}


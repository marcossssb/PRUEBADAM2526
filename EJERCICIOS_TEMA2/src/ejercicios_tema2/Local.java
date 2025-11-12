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
public class Local {
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.print("introduce el aforo maximo del local: ");
        int aforoMax = sc.nextInt();
        
        System.out.print("introduce el precio de la entrdada: ");
        double pEntrada = sc.nextDouble();
        
        System.out.print("introduce el numero de entradas vendidas: ");
        int eVendidas = sc.nextInt();
        
        pEntrada = eVendidas<(aforoMax*20)/100 ? 0: eVendidas<(aforoMax*50)/100? pEntrada * 0.25 : pEntrada;
        if ( pEntrada == 0 ){
            System.out.println("se ha cancelado el concierto =(");
        }else{

            System.out.println("El precio de la entrada es: "+pEntrada+" euros");
        }
        
    }
}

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
public class DNI {
    
    public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        System.out.print("introduce el numero del DNI sin letra: ");
        int numero = sc.nextInt();
        int modulo = numero % 23;
        char[] letras =  {'T', 'R', 'W', 'A', 'G', 'M', 'Y', 'F', 'P', 'D', 'X', 'B',
                         'N', 'J', 'Z', 'S', 'Q', 'V', 'H', 'L', 'C', 'K', 'E'};
        char letra = letras[modulo];
        
        System.out.println("la letra de tu DNI: "+numero+" es: "+letra);
    }
}

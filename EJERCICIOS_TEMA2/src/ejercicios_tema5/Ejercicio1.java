/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_tema5;

/**
 *
 * @author Alumno
 */
public class Ejercicio1 {
    public static void main(String[] args) {
        int valores[];
        valores = new int [10];
        int suma = 0;
        
        for (int i = 0; i < valores.length; i++) {
            valores[i] = (int)(Math.random()*100 +1); 
            System.out.println(valores[i]);
        }
        
        for (int i = 0; i < valores.length; i++) {
            suma += valores[i];
        }
        
        System.out.println(suma);
    }
    
   
}

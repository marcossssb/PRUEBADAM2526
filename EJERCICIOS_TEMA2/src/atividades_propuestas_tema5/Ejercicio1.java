/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atividades_propuestas_tema5;

/**
 *
 * @author Alumno
 */
public class Ejercicio1 {

    public static void main(String[] args) {
        int enteros[] = {10, 20, 30, 40, 50};
        double decimales[] = {1.1, 2.2, 3.3, 4.4, 5.5};
        boolean boleanas[] = {true, false, true, false, true};

        for (int i = 0; i < enteros.length; i++) {
            System.out.println("\nREFERENCIA: "+i);
            System.out.println("Enteros: " + enteros[i]);
            System.out.println("Decimales: " + decimales[i]);
            System.out.println("Boleanas: " + boleanas[i]);
        }
    }

}

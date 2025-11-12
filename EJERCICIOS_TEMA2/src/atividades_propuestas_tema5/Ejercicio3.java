/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package atividades_propuestas_tema5;

import java.util.Scanner;

/**
 *
 * @author Alumno
 */
public class Ejercicio3 {

    static Scanner sc = new Scanner(System.in);
    static double positivos[];
    static double negativos[];

    public static void main(String[] args) {
        System.out.println("Introduce cuantos numeros deseas insertar: ");
        int n = sc.nextInt();

    }

    public static void leerNums(int n) {
        double num = 0;
        double media = 0;

        for (int i = 0; i < n; i++) {
            System.out.println("Introduce el numero " + n + " :");
            num = sc.nextDouble();

            if (num > 0) {
                positivos[i] = num;
            } else {
                negativos[i] = num;

            }
        }

 
            if (num>0){
                System.out.println("Media positivos: "+media(n,"positivos"));
            }else{
                System.out.println("Media negativos: "+media(n,"negativos"));
            }
    }

    public static double media(int n, String valor) {
        double media = 0;
        double sumTotal = 0;
        for (int j = 0; j < 10; j++) {
            if (valor == "positivos") {
                sumTotal += positivos[j];
            }else{
                sumTotal += negativos[j];              
            }
        }
        return sumTotal/n;
    }

}

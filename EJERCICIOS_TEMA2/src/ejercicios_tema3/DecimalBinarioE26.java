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
public class DecimalBinarioE26 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un número decimal: ");
        int decimal = sc.nextInt();

        String binario = Integer.toBinaryString(decimal);

        for (int i = 0; i < binario.length(); i++) {
            System.out.println(binario.charAt(i));
        }
    }
}

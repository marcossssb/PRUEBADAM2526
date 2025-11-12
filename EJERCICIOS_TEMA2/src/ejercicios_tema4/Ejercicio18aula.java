/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_tema4;

import java.util.Scanner;

/**
 *
 * @author Alumno
 */
public class Ejercicio18aula {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        try {
            double sinDescuento = calcularTotal();
            System.out.println("El total sin descuento es: " + sinDescuento + " euros");
            System.out.println("Se aplicó un descuento del 10%\n"
                    + "El total con descuento es: " + aplicarDescuento(sinDescuento) + " euros"
            );

        } catch (Exception e) {
            System.err.println("ERROR: " + e.getMessage());
            calcularTotal();
        }
    }

    public static double calcularTotal() {
        Scanner sc = new Scanner(System.in);
        double sumPrecios = 0;
        System.out.print("¿Cuántos precios quieres introducir?: ");
        int numPrecios = sc.nextInt();
        if (numPrecios <= 0) {
            throw new IllegalArgumentException("El número no puede ser negativo");
        }
        for (int i = 1; i <= numPrecios; i++) {
            System.out.print("Introduce el precio " + i + " :");
            double precio = sc.nextDouble();
            if (precio < 0) {
                i--;
                System.out.println("ERROR: el número no puede ser negativo");
            } else {
                sumPrecios += precio;
            }
        }

        return sumPrecios;
    }

    public static double aplicarDescuento(double totalPrecios) {
        if (totalPrecios > 100) {
            totalPrecios *= 0.9;
        }
        return totalPrecios;
    }
}

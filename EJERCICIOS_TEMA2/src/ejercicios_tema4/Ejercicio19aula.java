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
public class Ejercicio19aula {

    static double ventas; // la creo aqui para poder acceder desde cualquier funcion.
    static int numVentas; // la creo aqui para poder acceder desde cualquier funcion.

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion = 0;
        do {
            System.out.println("======================================");
            System.out.println("==== MENÚ DE REGISTRO DE VENTAS ====");
            System.out.println("======================================");
            System.out.print("1. Añadir nueva venta\n"
                    + "2. Ver total de ventas\n"
                    + "3. Ver número de ventas\n"
                    + "4. Salir\n"
                    + "Elige una opción:");
            opcion = sc.nextInt();
            switch (opcion) {
                case 1:
                    agregarVenta();
                    break;
                case 2:
                    mostrarTotalVentas();
                    break;
                case 3:
                    mostrarNumeroVentas();
                    break;
                case 4:
                    System.out.println("======SALIENDO DEL PROGRAMA======");
                    break;
               
            }
            if (opcion>4 || opcion<1){
                System.out.println("ERROR INTRODUCE UN NUMERO VALIDO.");
            }
        } while (opcion != 4); // do while para que se ejecute almenos una vez. Solo se para el bucle si el numero introducido es 4.

    }

    public static void agregarVenta() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el valor de la venta: ");
        double venta = sc.nextDouble(); // creo esta varible para comprobar si el valor introducido es positivo o no.
        if (venta < 0) {
            System.out.println("ERROR. Introduce un valor positivo"); // da error al ser menor de cero es decir es negativo.
            agregarVenta(); // vuelvo a llamar a la funcion y asi hasta que el numero introducido sea positivo.
        } else {
            // al entrar aqui significa que el numero es positivo.
            ventas += venta; // guardo en ventas el valor de venta.
            numVentas++; // sumo uno al numero de ventas.
            System.out.println("Venta registrada.");
        }
    }

    public static void mostrarTotalVentas() {
        System.out.println("El total acumulado de ventas es: " + ventas + " euros."); // llamo a ventas para imprimir el valor
    }

    public static void mostrarNumeroVentas() {
        System.out.println("Se han registrado " + numVentas + " ventas."); // llamo a numVentas para devolver el numero de ventas registradas
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_tema4;

import static ejercicios_tema4.Ejercicio7aula.areaCilindro;
import static ejercicios_tema4.Ejercicio7aula.areaCirculo;
import static ejercicios_tema4.Ejercicio7aula.areaEsfera;
import static ejercicios_tema4.Ejercicio7aula.pedirH;
import static ejercicios_tema4.Ejercicio7aula.volumenCilindro;
import static ejercicios_tema4.Ejercicio7aula.volumenEsfera;
import java.util.InputMismatchException;
import java.util.Scanner;

/**
 *
 * @author Alumno
 */
public class Ejercicio20aula {
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        int opcion = 0;
        double radio = leerDouble("Introduce el valor del radio: ");
        do {
            try {
                System.out.println("""
                                   1. Longitud de la circunferencia
                                   2. Área del círculo
                                   3. Área de la esfera
                                   4. Área del cilindro
                                   5. Volumen de la esfera
                                   6. Volumen del cilindro
                                   7. Nuevo radio
                                   8. Terminar
                                   """);
                opcion = sc.nextInt();

                switch (opcion) {
                    case 1 ->
                        System.out.println("Longitud de la circunferencia: " + longCircun(radio));

                    case 2 ->
                        System.out.println("Área del círculo: " + areaCirculo(radio));
                    case 3 ->
                        System.out.println("Área de la esfera: " + areaEsfera(radio));
                    case 4 ->
                        System.out.println("Área del cilindro: " + areaCilindro(radio));
                    case 5 ->
                        System.out.println("Volumen de la esfera: " + volumenEsfera(radio));
                    case 6 ->
                        System.out.println("Volumen del cilindro " + volumenCilindro(radio));
                    case 7 ->
                        leerDouble("Introduce el valor del radio: ");
                    case 8 ->
                        System.out.print("Programa terminado.==============================\n");

                }

                if (opcion > 8) {
                    throw new IllegalArgumentException("El numero introducido no es valido");
                }
            } catch (InputMismatchException e) {
                System.out.println("ERROR: debes introducir un numero");
            } catch (IllegalArgumentException e) {
                System.out.println("ERROR: " + e.getMessage());
            }
        } while (opcion != 8);
    }

    public static double leerDouble(String mensaje) {
        double num = 0;
        boolean valido = false;
        while (!valido) {
            System.out.print(mensaje);
            try {
                num = sc.nextDouble();
                if (num > 0) {
                    valido = true;
                } else {
                    throw new IllegalArgumentException("El numero no puede ser negativo");
                }
            } catch (Exception e) {
                System.out.println("ERROR: " + e.getMessage());
                sc.nextLine(); //limpiar buffer
            }
        }
        return num;
    }

    public static double longCircun(double r) {
        return 2 * Math.PI * r;
    }

    public static double areaCirculo(double r) {
        return Math.PI * r * r;
    }

    public static double areaEsfera(double r) {
        return 4 * Math.PI * r * r;
    }

    public static double areaCilindro(double r) {
        double h = leerDouble("Introduce el valor de la altura: ");
        return 2 * Math.PI * r * (r + h);
    }

    public static double volumenEsfera(double r) {
        return (4.0 / 3.0) * Math.PI * Math.pow(r, 3);
    }

    public static double volumenCilindro(double r) {
        double h = leerDouble("Introduce el valor de la altura: ");
        return Math.PI * r * r * h;
    }

}

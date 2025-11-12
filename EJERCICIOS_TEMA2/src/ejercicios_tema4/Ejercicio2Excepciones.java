package ejercicios_tema4;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio2Excepciones {
    public static void main(String[] args) {
        int num = leerNum("Introduce un numero: ");

    }

    public static int leerNum(String mensaje) {
        Scanner sc = new Scanner(System.in);
        int num = 0;
        boolean valido = false;
        while (!valido) {
            try {
                System.out.print(mensaje);
                num = sc.nextInt();
                if (num > 0) {
                    valido = true;

                } else {
                    throw new IllegalArgumentException("El número debe ser positivo");
                }
            } catch (InputMismatchException e) {
                System.out.print("ERROR: " + e.getMessage() + "\nIntroduce de nuevo el numero: ");
                sc.nextLine(); // limpiar consola
            }

        }
        return factorial(num);

    }

    public static int factorial(int n) {
        int resultado = 1;
        for (int i = 1; i <= n; i++) {
            resultado *= i;
        }
        System.out.println("El numero factorial de " + n + " es: " + resultado);
        return resultado;
    }
}

package ejercicios_tema4;

import java.util.Scanner;

public class ejercicio8 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int op;
        do {
            op = menu();

            if (op >= 1 && op <= 4) {
                System.out.print("Introduce el primer numero: ");
                int num1 = sc.nextInt();
                System.out.print("Introduce el segundo numero: ");
                int num2 = sc.nextInt();

                System.out.println("El resultado es igual a: " + calculadora(num1, num2, op));
            } else if (op == 5) {
                System.out.println("Saliendo del programa...");
            } else {
                System.out.println("Opción no válida. Intenta de nuevo.");
            }

        } while (op != 5);

    }

    public static double suma(double n1, double n2) {
        return n1 + n2;
    }

    public static double resta(double n1, double n2) {
        return n1 - n2;
    }

    public static double multiplicacion(double n1, double n2) {
        return n1 * n2;
    }

    public static double division(double n1, double n2) {
        return n1 / n2;
    }

    public static int menu() {
        Scanner sc = new Scanner(System.in);
        System.out.print("\n1. Sumar\n2. Restar\n3. Multiplicar \n4. Dividir:\n5. Salir del programa\n");
        int opcion = sc.nextInt();

        return opcion;
    }

    public static double calculadora(double n1, double n2, int op) {
        double resultado = 0;
        switch (op) {
            case 1:
                resultado = suma(n1, n2);
                break;
            case 2:
                resultado = resta(n1, n2);
                break;
            case 3:
                resultado = multiplicacion(n1, n2);
                break;
            case 4:
                resultado = division(n1, n2);
                break;
            default:
                throw new AssertionError();
        }
        return resultado;
    }

}

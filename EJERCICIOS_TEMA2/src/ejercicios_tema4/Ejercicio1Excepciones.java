package ejercicios_tema4;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio1Excepciones {

    public static void main(String[] args) {

        int num1 = leerNum("Introduce el primer numero: ");
        int num2 = leerNum("Introduce el segundo numero: ");
        System.out.println("La suma da: " + (num1 + num2));
    }

    public static int leerNum(String mensaje) {
        Scanner sc = new Scanner(System.in);
        boolean valido = false;
        int num = 0;

        while (!valido) {
            System.out.print(mensaje);
            try {
                num = sc.nextInt();
                valido = true;

            } catch (InputMismatchException e) {
                System.out.print("ERROR: numero no entero.\nIntroduce de nuevo el numero: ");
                sc.nextLine();// limpiar entrada
            }
        }
        return num;
    }

}

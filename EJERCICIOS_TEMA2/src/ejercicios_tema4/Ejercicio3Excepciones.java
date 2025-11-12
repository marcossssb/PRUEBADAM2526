package ejercicios_tema4;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio3Excepciones {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el dividendo: ");
        int dividendo = sc.nextInt();
        int divisor = leerDivisor("Introduce el divisor: ", dividendo);
    }

    public static int leerDivisor (String mensaje, int dividendo) {
        Scanner sc = new Scanner(System.in);
        boolean valido = false;
        int num = 0;
        int division = 0;
        while (!valido) {
            System.out.print(mensaje);
            try {
                num = sc.nextInt();
                valido = true;
                division = dividendo / num;
                System.out.println("La Division es: "+division);

            }catch (ArithmeticException e){
                System.out.println("No se puede dividir entre cero");
                sc.nextLine(); // limpiar linea
                valido = false;
            }
        }

        return num;
    }
}

package ejercicios_tema4;

import java.util.Scanner;

public class ejercicio7 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un numero: ");
        int num = sc.nextInt();
        System.out.println("numero de divisores primos: " + divisoresPrimos(num));
    }

    public static boolean primo(int n) {
        if (n < 2) {
            return false;
        }
        for (int i = 2; i < n; i++) {

            if (n % i == 0) {
                return false;
            }
        }
        return true;
    }

    public static int divisoresPrimos(int n) {
        int resultado = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0 && primo(i)) {
                resultado++;
            }
        }
        return resultado;
    }
}

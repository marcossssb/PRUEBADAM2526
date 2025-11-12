package ejercicios_tema4;

import java.util.Scanner;

public class Ejercicio13aula {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un numero: ");
        int num = sc.nextInt();
        divisoresPrimos(num);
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

    public static void divisoresPrimos(int n) {
        int resultado = 0;
        for (int i = 1; i <= n; i++) {
            if (n % i == 0 && primo(i)) {
                System.out.println(i);
            }
        }
    }
}

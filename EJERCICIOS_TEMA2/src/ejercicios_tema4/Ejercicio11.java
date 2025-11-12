package ejercicios_tema4;

import java.util.Scanner;

public class Ejercicio11 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el valor de a: ");
        int a = sc.nextInt();
        System.out.print("Ingrese el valor de b: ");
        int b = sc.nextInt();
        if (a == 0) {
            System.out.print(b);
        }
        if (b == 0) {
            System.out.print(a);
        }
        if (a != 0 || b != 0) {
            if (a >= b) {
                System.out.print(mcd(a - b, b));
                ;
            }
            if (b > a) {
                System.out.print(mcd(a, b - a));
            }
        }else  {
            System.out.print("ERROR. Numero no valido");
        }
    }

    public static int mcd(int a, int b) {
        int resto = a % b;
        if (resto == 0) {
            return b;
        }

        return mcd(b, resto);


    }
}

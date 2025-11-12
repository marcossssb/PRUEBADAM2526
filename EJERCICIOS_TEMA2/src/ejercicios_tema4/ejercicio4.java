package tema4;

import java.util.Scanner;

public class ejercicio4 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("Introduce el primer numero: ");
        int num1 = sc.nextInt();
        System.out.println("Introduce el segundo numero: ");
        int num2 = sc.nextInt();
        System.out.print("El numero mayor es: " + max(num1, num2));
    }

    public static int max(int n1, int n2) {
        int nMax = n1 >= n2 ? n1 : n2;
        if (n1 == n2) {
            System.out.print("Ambos son iguales. ");
        }
        return nMax;
    }
}

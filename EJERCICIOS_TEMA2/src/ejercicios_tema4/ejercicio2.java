package tema4;

import java.util.Scanner;

public class ejercicio2 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un primer numero: ");
        int num1 = sc.nextInt();
        System.out.print("Introduce un segundo numero: ");
        int num2 = sc.nextInt();
        rango(num1, num2);
    }

    public static void rango(int n1, int n2) {
        int mayor = n1 > n2 ? n1 : n2;
        int menor = n1 < n2 ? n1 : n2;
        System.out.println("en ese rango se encuntran los siguientes numeros: ");
        for (int i = menor; i <= mayor ; i++) {
            System.out.println(i);
        }
    }
}

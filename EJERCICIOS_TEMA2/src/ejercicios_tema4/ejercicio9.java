package ejercicios_tema4;

import java.util.Scanner;

public class ejercicio9 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce el primer numero: ");
        int num1 = sc.nextInt();
        System.out.print("Introduce el segundo numero: ");
        int num2 = sc.nextInt();
        System.out.print("Introduce el tercer numero: ");
        int num3 = sc.nextInt();
        
        System.out.println("El numero mayor es: " + max(num1, num2));
        System.out.println("El numero mayor es: " + max(num1, num2, num3));
    }
    public static int max(int n1, int n2, int n3) {
        int nMax1 = Math.max(n1,n2);
        int nMax2 = Math.max(nMax1, n3);
        int nMaxTotal = Math.max(nMax1, nMax2);
        
        return nMaxTotal;
    }
    public static int max(int n1, int n2) {
        int nMax = Math.max(n1,n2);
        
        return nMax;
    }

}

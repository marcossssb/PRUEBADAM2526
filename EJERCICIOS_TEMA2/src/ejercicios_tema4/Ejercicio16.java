package ejercicios_tema4;

import java.util.Scanner;

public class Ejercicio16 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el numero: ");
        int num = sc.nextInt();
        System.out.println(sumaDigitos(num));
    }

    public static int sumaDigitos(int n){
        if(n < 10){
            return n;
        }
        return (n%10) + sumaDigitos(n/10);
    }
}

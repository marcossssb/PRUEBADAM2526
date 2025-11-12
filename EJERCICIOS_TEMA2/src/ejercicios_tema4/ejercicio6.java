package ejercicios_tema4;

import java.util.Scanner;

public class ejercicio6 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce un numero: ");
        int num = sc.nextInt();
        System.out.println("El numero es primo: " + primo(num) );
    }

    public static boolean primo(int n){
      if (n%2!=0 && n>1 && n%2!=0) {
          return true;
      }else
          return false;
    }
}

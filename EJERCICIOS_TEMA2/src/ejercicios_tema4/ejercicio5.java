package tema4;

import java.util.Scanner;

public class ejercicio5 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Introduce una letra y te digo si es vocal o no: ");
        char letra = sc.nextLine().charAt(0);
        System.out.println(esVocal(letra));
    }

    public static boolean esVocal(char l){
        if (l == 'a' || l == 'e' || l == 'i' || l == 'u') {
            return true;
        }else  {
            return false;
        }
    }
}

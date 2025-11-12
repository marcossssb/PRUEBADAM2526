package tema4;

import java.util.Scanner;

public class Ejercicio10recursiva {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el numero base: ");
        double base = sc.nextDouble();
        System.out.print("Ingrese el numero potencia: ");
        int potencia = sc.nextInt();
        System.out.println(nElevado(base, potencia));
    }

    public static double nElevado(double b, int p){
        if(p == 0){
            return 1;
        }
        return b * nElevado(b, p-1);
    }
}

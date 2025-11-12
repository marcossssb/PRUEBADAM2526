package tema4;

import java.util.Scanner;

public class Ejercicio10 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Ingrese el numero base: ");
        double base = sc.nextDouble();
        System.out.print("Ingrese el numero potencia: ");
        int potencia = sc.nextInt();
        System.out.println(nElevado(base, potencia));
    }

    public static double nElevado(double b, int p){
        double resultado = 1;
        for (int i = 1; i <= p; i++){
            resultado *= b;
        }
        return (resultado);
    }
}

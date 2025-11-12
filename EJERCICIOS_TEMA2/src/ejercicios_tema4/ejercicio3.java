package tema4;

import java.util.Scanner;

public class ejercicio3 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("\n1. Calcular area un cilindro\n2. Calcular volumen un cilindro\n3. Salir: \n");
        int opcion = sc.nextInt();
        double radio, altura;

        switch (opcion) {

            case 1:
                System.out.print("Introduce el radio: ");
                radio = sc.nextInt();
                System.out.print("Introduce la altura: ");
                altura = sc.nextFloat();
                System.out.println("El area es: "+area(altura, radio));

                break;
            case 2:
                System.out.print("Introduce el radio: ");
                radio = sc.nextInt();
                System.out.print("Introduce la altura: ");
                altura = sc.nextFloat();
                System.out.println("El volumen es: " + volumen(altura, radio));
                break;
            case 3:
                System.out.print("Saliendo....\nPrograma finalizado");
                break;
        }
    }

    public static double area(double h, double r) {
        double operacion = 2 * Math.PI * r * (h + r);
        return operacion;
    }

    public static double volumen(double h, double r) {
        double operacion = Math.PI * Math.pow(r, 2) * h;
        return operacion;
    }
}

package ejercicios_tema4;

import java.util.Scanner;

public class Ejercicio7aula {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int opcion;
        System.out.print("Introduce el valor del radio: ");
        double radio = sc.nextDouble();
        do {
            System.out.println("\n==============================");
            System.out.println("\n--- MENÚ DE CÁLCULOS CIRCULARES ---");
            System.out.println("1. Longitud de la circunferencia");
            System.out.println("2. Área del círculo");
            System.out.println("3. Área de la esfera");
            System.out.println("4. Área del cilindro");
            System.out.println("5. Volumen de la esfera");
            System.out.println("6. Volumen del cilindro");
            System.out.println("7. Nuevo radio");
            System.out.println("8. Terminar");
            System.out.print("Selecciona una opción: ");
            opcion = sc.nextInt();

            switch (opcion) {
                case 1:
                    System.out.print("Longitud de la circunferencia: \n" + longCircun(radio));
                    break;
                case 2:
                    System.out.print("Área del círculo: \n" + areaCirculo(radio));
                    break;
                case 3:
                    System.out.print("Área de la esfera: \n"+ areaEsfera(radio));
                    break;
                case 4:
                    System.out.print("Área del cilindro: \n"+ areaCilindro(radio, pedirH(sc)));
                    break;
                case 5:
                    System.out.print("Volumen de la esfera: \n"+ volumenEsfera(radio));
                    break;
                case 6:
                    System.out.print("Volumen del cilindro \n"+ volumenCilindro(radio, pedirH(sc)));
                    break;
                case 7:
                    System.out.print("Introduce el valor del radio: ");
                    radio = sc.nextDouble();
                    break;
                case 8:
                    System.out.print("Programa terminado.");
                    System.out.print("==============================\n");
                    break;
                default:
                    System.out.print("Opción no válida.");
            }
        } while (opcion != 8);

    }

    public static double pedirH(Scanner sc) {
        System.out.print("Introduce la altura: ");
        return sc.nextDouble();
    }

    public static double longCircun(double r) {
        return 2 * Math.PI * r;
    }

    public static double areaCirculo(double r) {
        return Math.PI * r * r;
    }

    public static double areaEsfera(double r) {
        return 4 * Math.PI * r * r;
    }

    public static double areaCilindro(double r, double h) {

        return 2 * Math.PI * r * (r + h);
    }

    public static double volumenEsfera(double r) {
        return (4.0 / 3.0) * Math.PI * Math.pow(r, 3);
    }

    public static double volumenCilindro(double r, double h) {
        return Math.PI * r * r * h;
    }

}

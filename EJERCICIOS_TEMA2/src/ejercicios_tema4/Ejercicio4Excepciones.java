package ejercicios_tema4;

import java.util.InputMismatchException;
import java.util.Scanner;

public class Ejercicio4Excepciones {
    public static void main(String[] args) {
        leerEdad("Introduce tu edad: ");
    }

    public static int leerEdad(String mensaje){
        Scanner sc = new Scanner(System.in);
        int edad = 0;
        boolean valido = false;
        System.out.print(mensaje);
        while (!valido){
            try {
                edad = sc.nextInt();
                if(edad>0 && edad<=120){
                    valido = true;
                }else{
                    throw new IllegalArgumentException("Edad no posible");
                }

            }catch(InputMismatchException e){
                System.out.print("ERROR: Debes introducir un numero.\nIntroduce la edad de nuevo: ");
                sc.nextLine();
            }catch(IllegalArgumentException e){
                System.out.print("ERROR: "+ e.getMessage()+"\nIntroduce la edad de nuevo: ");
                sc.nextLine();
            }


        }
        return edad;
    }
}

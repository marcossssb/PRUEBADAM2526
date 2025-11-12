/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_tema3;

/**
 *
 * @author Alumno
 */
public class CuerdaE25 {

    public static void main(String[] args) {
        int fuerza = 0;
        int offset = 7 + (int) (Math.random() * 4);

        while (true) {
            fuerza = (int) (Math.random() * 10);
            System.out.println("Fuerza aplicada: " + fuerza);
            System.out.println("offset: " + offset);
            if (offset >= fuerza) {
                for (int i = 0; i < fuerza; i++) {
                    System.out.print("* ");
                }
                System.out.println();
            } else {

                System.out.println("se ha roto la cuerda");
                break;
            }
        }

    }
}

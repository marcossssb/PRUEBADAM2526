/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_tema3;


/**
 *
 * @author Alumno
 */
public class TablaMultiplicarE23 {

    public static void main(String[] args) {
        int num = 0, multiplicador = 0, tabla = 0;
        for (int j = 0; j <= 10; j++) {
            if (j % 2 == 0) {
                continue;
            }
            System.out.println("tabla del: " + j);
            for (int i = 0; i <= 10; i++) {
                multiplicador += 1;
                if (i % 2 == 0) {
                    continue;
                }
                tabla = j * multiplicador;
                System.out.println(j + "*" + multiplicador + " = " + tabla);

            }
            multiplicador = 0;
        }
    }

}

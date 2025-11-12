/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_tema3;

/**
 *
 * @author Alumno
 */
/*
public class DadoE24 {
    public static void main(String[] args) {
        for (int i = 0; i < 10; i++) {
            for (int j = 0; j < 5; j++) {
            int dado = (int) (Math.random()*30);
                if(i>1 && dado>10&& dado<20){
                    continue;
                }
                System.out.print(dado+" ");
            }
            System.out.println(" ");
            
        }
    }
}
 */
public class DadoE24 {

    public static void main(String[] args) {
        int dado = 0, fila = 0, contador=0;
        while (dado!=15) {
            int columnas = 0;
            while (columnas < 5) {
                dado = (int) (Math.random() * 30);
                if (dado == 15) {
                    System.out.println("Salio 15, contador: "+contador);
                    break;
                }
                if (fila > 1 && dado >= 10 && dado <= 20) {
                    continue;
                }
                System.out.print(dado + " ");
                contador++;

                columnas++;
            }
            fila++;
            System.out.println();
        }
    }
}

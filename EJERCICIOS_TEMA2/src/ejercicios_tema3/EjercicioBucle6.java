/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_tema3;

/**
 *
 * @author Alumno
 */
public class EjercicioBucle6 {
    public static void main(String[] args) {
        int dados, numProhibido,sumaGanancias = 0;
        do{
        dados = (int) (Math.random()*6)+1;
        System.out.println(dados);
        numProhibido = (int) (Math.random()*6)+1;
        sumaGanancias = sumaGanancias + dados;
        }while(dados != numProhibido);
        System.out.println("Fin del programa, ha salido el numero prohibido era: "+ numProhibido+" y te ha salido en los dados el: "+dados);
        System.out.println("Ganancias obtenidas: "+(sumaGanancias-numProhibido));

    }
    
    
}

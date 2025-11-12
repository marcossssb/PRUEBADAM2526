/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_tema3;

import java.util.Scanner;

/**
 *
 * @author Alumno
 */
public class EjercicioBucle7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int numTiradas, dados, numImpar = 0,numPar = 0, cPar=0,cImpar=0;
        System.out.print("Introduce un numero de tiradas: ");
        numTiradas = sc.nextInt();
        do{
            dados = (int) (Math.random()*100)+1;
            System.out.println(dados);
            if (dados % 2 == 0) {
                numPar += dados;
                cPar++;
            } else {
                numImpar += dados;
                cImpar++;
            }
        numTiradas--;
        }while(numTiradas>=0);
        System.out.println("Se han obtenido "+cPar+" numeros pares y su suma da "+numPar+", de impares hay "+cImpar+" y la suma da: "+numImpar);
    }
    
    
}

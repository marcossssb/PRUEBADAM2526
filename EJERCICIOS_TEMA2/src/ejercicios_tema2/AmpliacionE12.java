/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicios_tema2;

import java.util.Scanner;

/**
 *
 * @author Alumno
 */
public class AmpliacionE12 {
     public static void main(String[] args) {
        // TODO code application logic here
        Scanner sc = new Scanner(System.in);
        boolean fechaCorrecta = false;
        System.out.print("introduce dia: ");
        int dia = sc.nextInt();
        System.out.print("introduce mes(1-12): ");
        int mes = sc.nextInt();
        System.out.print("introduce year: ");
        int year = sc.nextInt();
        int diasFebrero = (year % 4 == 0 && (year % 100 != 0 || year % 400 == 0)) ? 29 : 28;

        
        if(year == 0){
            System.out.println("ERROR, año no puede ser 0");
            fechaCorrecta = false;
        }

        if ( mes == 2 &&(dia>=1 && dia <=diasFebrero)){
            fechaCorrecta = true;
        }else{
            fechaCorrecta = false;
            System.out.println("febrero solo tiene: "+diasFebrero+" en el year "+year);
            
        }
           switch (mes) {
               case 4,6,9,11:
                   if (dia>=1 && dia<=30){
                       fechaCorrecta = true;
                   }else{
                       fechaCorrecta = false;                            
                   }       
                   break;
                case 1,3,5,7,8,10,12:
                    if (dia >30){
                       fechaCorrecta = false;
                       System.out.println("no puede tener dia 31 el mes: "+mes);
                   }else{
                        fechaCorrecta = true;
                    }  
               default:
                  ;
           }
           if (fechaCorrecta == true){
                System.out.print("fecha correcta");
           }else{
                System.out.print("fecha incorrecta =(");
           
           }
       }
    
}

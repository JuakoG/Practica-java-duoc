/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio.pkg1;

import java.util.Scanner;

/**
 *
 * @author Usuario
 */
public class Ejercicio9 {
     public static void main(String[] args) {
        Scanner userText = new Scanner(System.in);
         System.out.println("Cuanto mide la base del rectangulo?"); 
        int text = userText.nextInt();
        
        System.out.println("Cuanto mide la altura del rectangulo?"); 
        int altura = userText.nextInt();
        
        int resultado = altura * text;
        
        System.out.println("El area del rectangulo es " + resultado);
    }
    
}

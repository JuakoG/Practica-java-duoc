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
public class Ejercicio10 {
    public static void main(String[] args ){
 
   Scanner teclado = new Scanner(System.in);
   System.out.println("Programa para medir el perimetro de un cuadrado");
   
   int perimetro = teclado.nextInt();
   
   int resultado = perimetro * 4;
   
   System.out.println("El perimetro es: " + resultado);
   
}
}
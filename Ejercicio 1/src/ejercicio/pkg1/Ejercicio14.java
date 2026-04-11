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
public class Ejercicio14 {
    public static void main(String[] args){
    
    Scanner teclado = new Scanner(System.in);
    
    
    System.out.println("Programa para nombre y apellido");
    
    System.out.println("Ingrese su nombre");
    String nombre = teclado.next();
    
    System.out.println("Ingrese apellido");
    String apellido = teclado.next();
    
    System.out.println("El nombre completo es: " + nombre + " " + apellido);
   
    
    }
    
}

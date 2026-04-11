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
public class Ejercicio12 {
    public static void main(String[] args){
    
    Scanner teclado = new Scanner(System.in);
    
    System.out.println("Ingrese horas trabajadas");
    
    int horas = teclado.nextInt();
    
    System.out.println("Ingrese valor por hora");
    
    int valor = teclado.nextInt();
    
    int resultado = valor * horas;
    
    System.out.println("El sueldo diario es: " + resultado);
    
    
    }
    
}

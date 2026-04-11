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
public class Ejercicio15 {
   public static void main(String[] args){
   
   Scanner teclado = new Scanner(System.in);
   
   System.out.println("Nombre del producto");
   
   String producto = teclado.next();
   
   System.out.println("Precio del producto");
   
   int precio = teclado.nextInt();
   
   System.out.println("Stock del producto");
    int stock = teclado.nextInt();
   
    
    System.out.println( "Producto: " + producto );
    System.out.println("Precio: " + precio);
    System.out.println("Stock " + stock);
    
   
   } 
    
    
}

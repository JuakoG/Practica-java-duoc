package ejercicio.pkg1;

import java.util.InputMismatchException;
import java.util.Scanner;

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
/**
 *
 * @author Usuario
 */
public class Ejercicio6 {

    public static void main(String[] args) {
        
        
        Scanner userText = new Scanner(System.in);
        
        try{
        System.out.println("¿Cual es el producto?");
        String text = userText.nextLine();
        System.out.println("Su producto es" + text);

        System.out.println(" ¿cual es el precio? ");
        int precio = userText.nextInt();
        System.out.println("La cantidad es " + precio);

        System.out.println("¿Cuanta cantidad desea comprar?");
        int cantidad = userText.nextInt();
        System.out.println("La cantidad es " + cantidad);
         
        int resultado = precio * cantidad;
        
        System.out.println( " El total a de " + text + " pagar es " + resultado);
        } catch(InputMismatchException e){
            System.out.println("Error")
        
        }
        
    }
}

/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio.pkg1;

import java.util.Scanner;
import java.util.InputMismatchException;

/**
 *
 * @author Usuario
 */
public class Ejercicio7 {

    public static void main(String[] args) {

        try {
            Scanner userText = new Scanner(System.in);
            System.out.println("¿Ingreso metros a convertir");
            double text = userText.nextDouble();
            double resultado = text * 100;
            System.out.println("La conversion es :  " + resultado + " cm");

        } catch (InputMismatchException e) {
            System.out.println("Error");

        }
    }
}

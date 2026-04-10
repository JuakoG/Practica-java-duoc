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
public class Ejercicio4 {

    public static void main(String[] args) {
        System.out.println("Progama para hacer sumas ");

        Scanner a = new Scanner(System.in);
        System.out.println("Ingrese el primer numero ");
        int numero1 = a.nextInt();
        System.out.println("Numero elegido: " + numero1);
        System.out.println("Ingrese el Segundo numero ");
        int numero2 = a.nextInt();

        System.out.println("Numero elegido: " + numero2);

        int resultado = numero1 + numero2;

        System.out.println("La suma de los numeros es: " + resultado);

    }

}

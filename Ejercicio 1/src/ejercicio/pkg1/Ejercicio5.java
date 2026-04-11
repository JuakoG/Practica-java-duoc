package ejercicio.pkg1;

import java.util.Scanner;
import java.util.InputMismatchException;

public class Ejercicio5 {

    public static void main(String[] args) {

        try {
            Scanner a = new Scanner(System.in);

            System.out.println("Programa para calcular notas");

            System.out.println("Ingrese la primera nota");
            double numero1 = a.nextDouble();

            if (numero1 < 1.0 || numero1 > 7.0) {
                System.out.println("Error: nota fuera de rango");
                 return; // --> termina el programa
            } else {
                System.out.println("Nota válida");
                

            }

            System.out.println("Ingrese la segunda nota");
            double numero2 = a.nextDouble();

            if (numero2 < 1.0 || numero2 > 7.0) {
                System.out.println("Error: nota fuera de rango");
                 return; // --> termina el programa
            } else {
                System.out.println("Nota válida");
               
            }
            System.out.println("Ingrese la tercera nota");
            double numero3 = a.nextDouble();
            if (numero3 < 1.0 || numero3 > 7.0) {
                System.out.println("Error: nota fuera de rango");
                 return; // --> termina el programa
            } else {
                System.out.println("Nota válida");
                
            }

            double resultado = (numero1 + numero2 + numero3) / 3;

            System.out.println("El promedio final es: " + resultado);

        } catch (InputMismatchException e) {
            System.out.println("Error: debes ingresar un número válido.");
        }
    }
}

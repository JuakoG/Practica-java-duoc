package ejercicio.pkg1;

import javax.swing.*;
import java.awt.event.ActionEvent;
import java.awt.GridLayout;
import java.awt.BorderLayout;

import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.IOException;

public class GestiondePréstamoDeUnaBiblioteca extends JFrame {

    private final String FILE_BIBLIOTECA = "prestamos_libros.txt";

    private JButton botonRegistrarPrestamos, botonHistorial, botonSalir;

    public GestiondePréstamoDeUnaBiblioteca() {

        setTitle("Gestión de Préstamos de una Biblioteca"); 
        setSize(450, 200);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(10, 10));

        JPanel panelBotones = new JPanel();
        panelBotones.setLayout(new GridLayout(3, 1, 10, 10));
        panelBotones.setBorder(BorderFactory.createEmptyBorder(15, 25, 15, 25));
   

        botonRegistrarPrestamos = new JButton("1. Registrar Nuevos Prestamos");
        botonHistorial = new JButton("2. Ver Historial de Prestamos (desde archivo)");
        botonSalir = new JButton("3. Salir");
        panelBotones.add(botonRegistrarPrestamos);
        panelBotones.add(botonHistorial);
        panelBotones.add(botonSalir);

        add(panelBotones, BorderLayout.CENTER);

        botonRegistrarPrestamos.addActionListener((ActionEvent e) -> {
            registrarPrestamos();
        }); 

        botonHistorial.addActionListener((ActionEvent e) -> {
            verHistorial();
        });

        botonSalir.addActionListener((ActionEvent e) -> {
            JOptionPane.showMessageDialog(GestiondePréstamoDeUnaBiblioteca.this, "Cerrando programa...", "Salir", JOptionPane.INFORMATION_MESSAGE);
            System.exit(0);
        });
        setVisible(true);
    }

    public void registrarPrestamos() {

        boolean valido = false;
        int cantidad = 0;
        while (!valido) {
            try {

                String campoCantidad = JOptionPane.showInputDialog("Ingrese Cantidad de libros a registrar ");
                
                if (campoCantidad == null ){
                    return;
                }

                cantidad = Integer.parseInt(campoCantidad);

                if (cantidad <= 0) {
                    JOptionPane.showMessageDialog(this, " ERROR,Ingrese solo numeros  enteros positivos y mayores que 0.");

                } else {
                    valido = true;
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(this, "Error de formato");
            } catch (Exception e) {
                JOptionPane.showMessageDialog(this, "Error en datos");
            }

        }

        for (int i = 0; i < cantidad; i++) {
          

            String nombreLibro = JOptionPane.showInputDialog("Nombre del libro" + " :");
              
            if(nombreLibro == null || nombreLibro.trim().isEmpty()){
               JOptionPane.showMessageDialog(this, "Error debe ingresar un nombre", "Info", JOptionPane.INFORMATION_MESSAGE);
                        return;
            }
             
         
            
           
              boolean diasValido = false;
            int prestamoDias = 0;
            String prestamo = "";
            while (!diasValido) {
                try {
                    
                    

                    String dias = JOptionPane.showInputDialog(this, " Ingrese los dias de prestamo para \"" + nombreLibro + "\"");

                    if (dias == null || dias.trim().isEmpty()) {
                        JOptionPane.showMessageDialog(this, " Tarea no guardada.", "Info", JOptionPane.INFORMATION_MESSAGE);
                        return;

                    }

                    prestamoDias = Integer.parseInt(dias);

                    if (prestamoDias > 15) {
                        prestamo = " El prestamo es por: 15 dias o mas";
                        JOptionPane.showMessageDialog(this, prestamo);
                        diasValido = true;

                    } else if (prestamoDias > 0 && prestamoDias <= 15) {
                        prestamo = " El prestamo es por: 15 dias o menos";
                        JOptionPane.showMessageDialog(this, prestamo);
                        diasValido = true;
                    } else {
                        JOptionPane.showMessageDialog(this, "Numero invalido.", "Info", JOptionPane.INFORMATION_MESSAGE);

                    }

                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this,
                            "Error de formato");

                }

            }
            guardar(nombreLibro, prestamoDias, prestamo);

        }
    }

    public void guardar(String nombre, int prestamoDias, String prestamo) {
        try {
            BufferedWriter bw = new BufferedWriter(
                    new FileWriter("prestamos_libros.txt", true)
            );
            int contador = contarHistorial("prestamos_libros.txt") + 1;

            bw.write("Registro " + contador + " :" + "," + nombre + "," + prestamoDias + "," + prestamo + ".");
            bw.newLine();
            bw.close();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar");
        }
    }

    public void verHistorial() {
        StringBuilder historial = new StringBuilder("--- HISTORIAL ---\n");

        historial.append(leerHistorial(FILE_BIBLIOTECA));

        JOptionPane.showMessageDialog(this, historial.toString(), "Ver Historial", JOptionPane.INFORMATION_MESSAGE);

    }

    public String leerHistorial(String nombreArchivo) {
        StringBuilder contenido = new StringBuilder();
        try {

            BufferedReader reader = new BufferedReader(new FileReader(nombreArchivo));

            String linea;

            while ((linea = reader.readLine()) != null) {
                contenido.append(linea).append("\n");
            }
            reader.close();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "No existe un archivo");

        }
        return contenido.toString();
    }

    public int contarHistorial(String nombreArchivo) {
        StringBuilder contenido = new StringBuilder();
        int count = 0;
        try {

            BufferedReader reader = new BufferedReader(new FileReader(nombreArchivo));

            String linea;

            while ((linea = reader.readLine()) != null) {

                count++;
            }
            reader.close();
            

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "No existe un archivo");

        }
        return count;
    }

    public static void main(String[] args) {
        new GestiondePréstamoDeUnaBiblioteca().setVisible(true);

    }

}

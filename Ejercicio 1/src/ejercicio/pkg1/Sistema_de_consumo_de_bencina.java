/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio.pkg1;
 // ..
import java.awt.BorderLayout;
import java.awt.Dimension;
import java.awt.FlowLayout;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JScrollPane;
import javax.swing.JTextArea;
import javax.swing.JTextField;

/**
 *
 * @author Usuario
 */
public class Sistema_de_consumo_de_bencina extends JFrame {

    private final String FILE_CONSUMO_BENCINA = "consumo_bencina.txt";

    private JButton botonMostrarRegistros, botonRegistrar, botonVerEstadisticas, botonFiltrarRendimiento;
    private JTextField campoPatente, campoKm, campoLitros;
    private JTextArea mostrar;
    private boolean historialVisible = false;

    public Sistema_de_consumo_de_bencina() {

        // PANEL 
        setTitle(" Sistema de consumo de bencina.");
        setSize(500, 500);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 30));

        //BOTONES
        botonRegistrar = new JButton(" Registrar ");
        botonMostrarRegistros = new JButton(" Mostrar ");
        botonVerEstadisticas = new JButton(" Ver estadisticas ");
        botonFiltrarRendimiento = new JButton(" Filtrar rendimiento ");

        // PANEL DE CAMPOS
        JPanel panelCampo = new JPanel();

        panelCampo.setBorder(BorderFactory.createEmptyBorder(20, 30, 10, 30));

        // PANEL REGISTRAR
        JPanel panelRegistrar = new JPanel();
        botonRegistrar.setPreferredSize(new Dimension(200, 30));

        // PANEL INFERIOR
        JPanel panelInferior = new JPanel();
        panelInferior.setLayout(new BorderLayout());

        // PANEL BOTONES
        JPanel panelBotones = new JPanel();

        // Ventana Registros
        mostrar = new JTextArea(15, 50);
        mostrar.setEditable(false);
        JScrollPane scroll = new JScrollPane(mostrar);

        // Campos
        campoPatente = new JTextField(8);
        campoKm = new JTextField(8);
        campoLitros = new JTextField(8);

        panelRegistrar.setLayout(new FlowLayout());

        // AGREGAR AL PANEL
        panelCampo.add(new JLabel("Patente: "));
        panelCampo.add(campoPatente);

        panelCampo.add(new JLabel("Km: "));
        panelCampo.add(campoKm);

        panelCampo.add(new JLabel("Litros: "));
        panelCampo.add(campoLitros);

        panelRegistrar.add(botonRegistrar);
        panelBotones.add(botonMostrarRegistros);
        panelBotones.add(botonVerEstadisticas);
        panelBotones.add(botonFiltrarRendimiento);
        panelInferior.add(panelBotones, BorderLayout.NORTH);
        panelInferior.add(scroll, BorderLayout.CENTER);

        add(panelCampo, BorderLayout.NORTH);
        add(panelRegistrar, BorderLayout.CENTER);
        add(panelInferior, BorderLayout.SOUTH);

        setVisible(true);

        cargarDesdeArchivo();  // metodo

        botonRegistrar.addActionListener(e -> {

            if (registrar()) {
                limpiarCampos();

                if (historialVisible) {
                    mostrarHistorialConsumo();
                }
            }
        });

        // ESCUCHADORES MAS VENTANA DESPLEGABLE
        botonMostrarRegistros.addActionListener(e -> {

            mostrarHistorialConsumo();
            historialVisible = true;

        });

        botonVerEstadisticas.addActionListener(e -> {
            if (listaRegistros.isEmpty()) {
                JOptionPane.showMessageDialog(Sistema_de_consumo_de_bencina.this, "La lista de registros esta vacia, Ingresar datos.", "Error:", JOptionPane.ERROR_MESSAGE);
                return;
            } else {

                mostrar.setText(mostrarEstadisticas());
            }
        });

        botonFiltrarRendimiento.addActionListener(e -> {
            if (listaRegistros.isEmpty()) {
                JOptionPane.showMessageDialog(Sistema_de_consumo_de_bencina.this, "La lista de registros esta vacia, Ingresar datos.", "Error:", JOptionPane.ERROR_MESSAGE);
                return;
            }

            String resultado = filtrarRendimiento();

            if (resultado.isEmpty()) {
                JOptionPane.showMessageDialog(
                        Sistema_de_consumo_de_bencina.this,
                        "No existen vehículos con rendimiento bajo"
                );
                mostrar.setText("");
            } else {
                mostrar.setText(resultado);
            }

        });

    }
    private ArrayList<Registro> listaRegistros = new ArrayList<>();

    public class Registro {

        private String patente;
        private double km;
        private double litros;

        public Registro(String patente, double km, double litros) {
            this.patente = patente;
            this.km = km;
            this.litros = litros;

        }

        public String getPatente() {
            return patente;
        }

        public double getKm() {
            return km;
        }

        public double getLitros() {
            return litros;
        }

        public double getRendimiento() {
            return km / litros;
        }

        public void setPatente(String patente) {
            this.patente = patente;
        }

        public void setKm(double km) {
            this.km = km;
        }

        public void setLitros(double litros) {
            this.litros = litros;
        }

    }

    public boolean registrar() {

        String patente = campoPatente.getText().toUpperCase();
        String km = campoKm.getText();
        String litros = campoLitros.getText();

        // PATENTE
        if (patente == null || patente.trim().isEmpty()) {
            JOptionPane.showMessageDialog(Sistema_de_consumo_de_bencina.this, "Campo vacío. añada patente.", "Error:", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        if (patente.startsWith(".") || patente.startsWith(",") || patente.endsWith(".") || patente.endsWith(",")) {
            JOptionPane.showMessageDialog(
                    Sistema_de_consumo_de_bencina.this,
                    "Formato inválido.", "Error:", JOptionPane.ERROR_MESSAGE
            );
            return false;
        }

        // KM
        if (km == null || km.trim().isEmpty()) {
            JOptionPane.showMessageDialog(Sistema_de_consumo_de_bencina.this, "Campo vacío. añada km.", "Error:", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        if (km.startsWith(".") || km.startsWith(",")
                || km.endsWith(".") || km.endsWith(",")) {

            JOptionPane.showMessageDialog(
                    Sistema_de_consumo_de_bencina.this,
                    "Formato inválido.",
                    "Error:",
                    JOptionPane.ERROR_MESSAGE
            );
            return false;
        }

        double conversionKm;

        try {

            conversionKm = Double.parseDouble(km.trim().replace(",", "."));

            if (conversionKm <= 0) {
                JOptionPane.showMessageDialog(Sistema_de_consumo_de_bencina.this, "Los km deben ser mayor que 0.", "Error:", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(Sistema_de_consumo_de_bencina.this, "Debe ingresar un número valido.", "Error:", JOptionPane.ERROR_MESSAGE);
            return false;

        }
        // Litros
        double conversionLitros;

        if (litros.startsWith(".") || litros.startsWith(",") || litros.endsWith(".") || litros.endsWith(",")) {
            JOptionPane.showMessageDialog(Sistema_de_consumo_de_bencina.this, "Formato inválido.", "Error:", JOptionPane.ERROR_MESSAGE
            );
            return false;
        }

        if (litros == null || litros.trim().isEmpty()) {
            JOptionPane.showMessageDialog(Sistema_de_consumo_de_bencina.this, "Campo vacío. añada litros.", "Error:", JOptionPane.ERROR_MESSAGE);
            return false;
        }
        try {
            conversionLitros = Double.parseDouble(litros.trim().replace(",", "."));

            if (conversionLitros <= 0) {
                JOptionPane.showMessageDialog(Sistema_de_consumo_de_bencina.this, "Los litros deben ser mayor que 0.", "Error:", JOptionPane.ERROR_MESSAGE);
                return false;
            }
        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(Sistema_de_consumo_de_bencina.this, "Debe ingresar un número valido.", "Error:", JOptionPane.ERROR_MESSAGE);
            return false;

        }
        // crear un nuevo objeto y guardando en nuevo registro
        Registro nuevoRegistro = new Registro(
                patente,
                conversionKm,
                conversionLitros
        );

        // GUARDAR EN ARRAYLIST
        listaRegistros.add(nuevoRegistro);

        guardarEnArchivo(patente, conversionKm, conversionLitros);

        JOptionPane.showMessageDialog(this, " registrado correctamente.");
        return true;
    }

    public void limpiarCampos() {

        campoPatente.setText("");
        campoKm.setText("");
        campoLitros.setText("");

    }

    public void guardarEnArchivo(String patente, double conversionKm, double conversionLitros) {
        double rendimiento = conversionKm / conversionLitros;
        try {
            BufferedWriter bw = new BufferedWriter( // escribre texto
                    new FileWriter(FILE_CONSUMO_BENCINA, true) // modo append
            );
            int contador = contarHistorial(FILE_CONSUMO_BENCINA) + 1;  // cuenta cuantos archivos hay y suma 1 (para que pase al sigueinte)

            bw.write("Registro " + contador
                    + " , Patente: " + patente
                    + " , Km: " + conversionKm
                    + " , Litros: " + conversionLitros
                    + " , Rendimiento: " + rendimiento + " Km/lt");
            bw.newLine();
            bw.close();

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al guardar");
        }
    }

    public void mostrarHistorialConsumo() { // abre txt y devuelve texto
        StringBuilder historialConsumo = new StringBuilder();

        historialConsumo.append(leerHistorialConsumo(FILE_CONSUMO_BENCINA));

        mostrar.setText(historialConsumo.toString());

    }

    public String leerHistorialConsumo(String nombreArchivo) {  // lee el archivo  , toma el texto leido y devuelve el contenido.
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

    public int contarHistorial(String nombreArchivo) {   // contar lineas y registros del archivo y suma al contador.   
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

    public void cargarDesdeArchivo() {  // leer el archivo .txt y volver a cargar los registros dentro del ArrayList listaRe

        listaRegistros.clear();

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_CONSUMO_BENCINA))) {

            String linea;

            while ((linea = br.readLine()) != null) {

                try {
                    String[] datos = linea.split("\\,");

                    String patente = datos[1].split(":")[1].trim();
                    double km = Double.parseDouble(datos[2].split(":")[1].trim());
                    double litros = Double.parseDouble(datos[3].split(":")[1].trim());

                    listaRegistros.add(new Registro(patente, km, litros));

                } catch (Exception e) {
                    System.out.println("Línea inválida: " + linea);
                }
            }

        } catch (IOException e) {
            System.out.println(" Error no existe archivo ");

        }
    }

    public String mostrarEstadisticas() {
        StringBuilder estadisticas = new StringBuilder();

        estadisticas.append(
                "Rendimiento promedio: " + promedioRegistro() + " Km/lt" + "\n"
                + "Mayor rendimiento: " + registroMayorRendimiento().getPatente()
                + " (" + registroMayorRendimiento().getRendimiento() + " Km/lt" + ")\n"
                + "Menor rendimiento: " + registroMenorRendimiento().getPatente()
                + " (" + registroMenorRendimiento().getRendimiento() + " Km/lt" + ")\n"
        );

        return estadisticas.toString();
    }

    // CALCULOS
    double promedioRegistro() {
        if (listaRegistros.isEmpty()) {
            return 0;

        }

        double total = 0;

        for (Registro registro : listaRegistros) {
            total += registro.getRendimiento();

        }

        return total / listaRegistros.size();

    }

    public Registro registroMayorRendimiento() {
        if (listaRegistros.isEmpty()) {
            return null;
        }
        Registro maximo = listaRegistros.get(0);

        for (Registro registro : listaRegistros) {
            if (registro.getRendimiento() > maximo.getRendimiento()) {
                maximo = registro;

            }
        }
        return maximo;
    }

    public Registro registroMenorRendimiento() {
        if (listaRegistros.isEmpty()) {
            return null;
        }
        Registro minimo = listaRegistros.get(0);

        for (Registro registro : listaRegistros) {
            if (registro.getRendimiento() < minimo.getRendimiento()) {
                minimo = registro;

            }
        }
        return minimo;
    }

    public String filtrarRendimiento() {

        StringBuilder resultado = new StringBuilder();  // guarda el texto del resultado
        resultado.append("Filtrado vehiculos menor 10 Km/lt: \n\n");

        try (BufferedReader br = new BufferedReader(new FileReader(FILE_CONSUMO_BENCINA))) { // lee

            String linea;

            while ((linea = br.readLine()) != null) {

                try {
                    String[] datos = linea.split("\\,"); // separa el txt

                    String patente = datos[1].split(":")[1].trim();
                    String rendimientoTexto = datos[4]
                            .split(":")[1]
                            .replace("Km/lt", "")
                            .trim();

                    double rendimiento = Double.parseDouble(rendimientoTexto);

                    if (rendimiento < 10) {
                        resultado.append(
                                "Patente: " + patente
                                + " | Rendimiento: " + rendimiento + " Km/lt\n"
                        );

                    }

                } catch (Exception e) {
                    JOptionPane.showMessageDialog(this, "Línea inválida: " + linea);
                }
            }

        } catch (IOException e) {
            JOptionPane.showMessageDialog(this, "Error al cargar archivo");
        }

        return resultado.toString();
    }

    public static void main(String[] args) {
        new Sistema_de_consumo_de_bencina();

    }
}

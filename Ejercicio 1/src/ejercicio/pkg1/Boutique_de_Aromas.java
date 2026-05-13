/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio.pkg1;

import java.awt.BorderLayout;
import java.awt.FlowLayout;
import java.awt.event.ActionEvent;
import java.util.ArrayList;
import javax.swing.BorderFactory;
import javax.swing.JButton;
import javax.swing.JFrame;
import javax.swing.JLabel;
import javax.swing.JOptionPane;
import javax.swing.JPanel;
import javax.swing.JTextArea;

import javax.swing.JTextField;

/**
 *
 * @author Usuario
 *
 *
 *
 */
public class Boutique_de_Aromas extends JFrame {

    private JButton botonAgregarProducto, botonEditarProducto, botonCalcularEstadistica, botonBorrarUltimoRegistro;
    private JTextField codigoProducto, nombreProducto, precioProducto, origenProducto;
    private boolean editando = false;
    private String codigoAEditar = null;

    public String getCodigoAEditar() {
        return codigoAEditar;
    }

    public void setCodigoAEditar(String codigoAEditar) {
        this.codigoAEditar = codigoAEditar;
    }

    public boolean getEditando() {
        return editando;
    }

    public void setEditando(boolean editando) {
        this.editando = editando;
    }

    private JTextArea listaProductos;

    public Boutique_de_Aromas() {

        // PANEL 
        setTitle("Caja Boutique de Aromas");
        setSize(1550, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout(15, 10));
        JPanel panel = new JPanel();
        panel.setLayout(new FlowLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 10, 5, 30));

        //BOTONES
        botonAgregarProducto = new JButton("Agregar Producto");
        botonEditarProducto = new JButton("Editar Producto (por el código del producto)");
        botonCalcularEstadistica = new JButton("Calcular Estadísticas");
        botonBorrarUltimoRegistro = new JButton("Borrar último registro");

        // TEXTO + ESPACIO
        codigoProducto = new JTextField(10);
        nombreProducto = new JTextField(10);
        precioProducto = new JTextField(10);
        origenProducto = new JTextField(10);
        listaProductos = new JTextArea(50, 50);

        // AGREGAR AL PANEL
        panel.add(new JLabel("Código: "));
        panel.add(codigoProducto);

        panel.add(new JLabel("Nombre: "));
        panel.add(nombreProducto);

        panel.add(new JLabel("Precio: "));
        panel.add(precioProducto);

        panel.add(new JLabel("Origen: "));
        panel.add(origenProducto);

        panel.add(botonAgregarProducto);
        panel.add(botonEditarProducto);
        panel.add(botonCalcularEstadistica);
        panel.add(botonBorrarUltimoRegistro);
        listaProductos.setEditable(false);
        add(panel, BorderLayout.NORTH);
        add(listaProductos, BorderLayout.CENTER);
        setVisible(true);

         // Escuchador de eventos.
        botonAgregarProducto.addActionListener((ActionEvent e) -> {
            agregarProducto();
            limpiarCampos();
        });

        botonEditarProducto.addActionListener((ActionEvent e) -> {
            if (!getEditando()) {
                String codigoProducto = buscarProductoParaEditar();

                if (codigoProducto != null) {
                    setEditando(true);
                    setCodigoAEditar(codigoProducto);
                    cambiarEstadoBotones(false);
                }

            } else {
                guardarEdicion(getCodigoAEditar());
                limpiarCampos();
                setCodigoAEditar(null);
                mostrarProductos();
                setEditando(false);
                cambiarEstadoBotones(true);
            }

        });

        botonCalcularEstadistica.addActionListener((ActionEvent e) -> {
            if (totalProductos.isEmpty()) {
                JOptionPane.showMessageDialog(Boutique_de_Aromas.this, "No hay productos para calcular.", "Error:", JOptionPane.ERROR_MESSAGE);

            } else {
                mostrarEstadisticas();
            }
        });

        botonBorrarUltimoRegistro.addActionListener((ActionEvent e) -> {
            boolean eliminado = borrarProducto();

            if (!eliminado) {
                JOptionPane.showMessageDialog(Boutique_de_Aromas.this, "No hay productos para borrar", "Error:", JOptionPane.ERROR_MESSAGE);

                return;
            }

            mostrarProductos();
        });
    }

    private ArrayList<Producto> totalProductos = new ArrayList<>();

    public class Producto {

        private String codigo;
        private String nombre;
        private int precio;
        private String origen;

        public Producto(String codigo, String nombre, int precio, String origen) {
            this.codigo = codigo;
            this.nombre = nombre;
            this.precio = precio;
            this.origen = origen;
        }

        public String getCodigo() {
            return codigo;
        }

        public String getNombre() {
            return nombre;
        }

        public int getPrecio() {
            return precio;
        }

        public String getOrigen() {
            return origen;
        }

        public void setNombre(String nombre) {
            this.nombre = nombre;
        }

        public void setPrecio(int precio) {
            this.precio = precio;
        }

        public void setOrigen(String origen) {
            this.origen = origen;
        }
    }
     // AGREGAR PRODUCTO + VALIDACIONES
    public void agregarProducto() {
        String codigo = codigoProducto.getText();
        String nombre = nombreProducto.getText();
        String precio = precioProducto.getText();
        String origen = origenProducto.getText();

        if (codigo == null || codigo.trim().isEmpty()) {
            JOptionPane.showMessageDialog(Boutique_de_Aromas.this, "Campo vacío en código. Añada el campo solicitado.", "Error:", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // NOMBRE
        if (nombre == null || nombre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(Boutique_de_Aromas.this, "Campo vacío en nombre. Añada el campo solicitado.", "Error:", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // PRECIO
        if (precio == null || precio.trim().isEmpty()) {
            JOptionPane.showMessageDialog(Boutique_de_Aromas.this, "Campo vacio en precio . Añada el campo solicitado..", "Error:", JOptionPane.ERROR_MESSAGE);
            return;
        }

        int realPrecio;

        try {
            realPrecio = Integer.parseInt(precio.trim());

            if (realPrecio <= 0) {
                JOptionPane.showMessageDialog(Boutique_de_Aromas.this, "El precio debe ser mayor o igual a 0.", "Error:", JOptionPane.ERROR_MESSAGE);
                return;
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(Boutique_de_Aromas.this, "Debe ingresar un número entero.", "Error:", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // ORIGEN
        if (!esSoloLetras(origen)) {
            return;
        }

        // guardar
        Producto nuevo = new Producto(codigo, nombre, realPrecio, origen);

        totalProductos.add(nuevo);

        mostrarProductos();
        JOptionPane.showMessageDialog(this,
                "Productos registrados correctamente.");
        return;

    }

    public boolean esSoloLetras(String origen) {

        if (origen == null || origen.trim().isEmpty()) {
            JOptionPane.showMessageDialog(Boutique_de_Aromas.this, "Añada el origen del producto en el campo solicitado.", "Error:", JOptionPane.ERROR_MESSAGE);
            return false;
        }

        for (int i = 0; i < origen.length(); i++) {

            char c = origen.charAt(i);

            if (c == ' ') {
                continue;
            }

            if (!((c >= 'A' && c <= 'Z') || (c >= 'a' && c <= 'z'))) {
                JOptionPane.showMessageDialog(Boutique_de_Aromas.this, "En el origen solo se permiten letras.", "Error:", JOptionPane.ERROR_MESSAGE);

                return false;
            }
        }

        return true;
    }

    public void limpiarCampos() {

        codigoProducto.setText("");
        nombreProducto.setText("");
        precioProducto.setText("");
        origenProducto.setText("");

    }

    public void mostrarProductos() {

        StringBuilder contenido = new StringBuilder();

        int contador = 0;
        contenido.append(" ---  Lista de prodcctos registrados  --- \n");
        for (Producto p : totalProductos) {
            contador++;

            contenido.append(contador + ". Codigo: " + p.getCodigo() + " | Nombre: " + p.getNombre() + " | Precio: $" + p.getPrecio() + " | Origen: " + p.getOrigen() + "\n");

        }
        listaProductos.setText(contenido.toString());

    }

    public void mostrarEstadisticas() {
        mostrarProductos();

        StringBuilder estadistica = new StringBuilder();
        estadistica.append("\n ---  Estadisticas  --- \n");
        estadistica.append(
                "Total: $" + totalPrecio() + "\n"
                + "Promedio: $" + promedioProductos() + "\n"
                + "Producto más caro: " + productoCaro().getNombre() + " ($" + productoCaro().getPrecio() + ")\n"
                + "Producto más barato: " + productoBarato().getNombre() + " ($" + productoBarato().getPrecio() + ")\n"
                + descuento()
        );

        listaProductos.append(estadistica.toString());

    }
    // EDITAR

    private String buscarProductoParaEditar() {

        if (totalProductos.isEmpty()) {
            JOptionPane.showMessageDialog(Boutique_de_Aromas.this, "No existen productos registrados.", "Error:", JOptionPane.ERROR_MESSAGE);

            return null;
        }
        String codigoBuscado = JOptionPane.showInputDialog(this, "Ingresa el código del producto:", codigoProducto.getText().trim());

        if (codigoBuscado == null || codigoBuscado.trim().isEmpty()) {
            JOptionPane.showMessageDialog(Boutique_de_Aromas.this, "Campo vacío. Debe introducir un código.", "Error:", JOptionPane.ERROR_MESSAGE);

            return null;
        }

        boolean encontrado = buscarCodigo(codigoBuscado);
        if (encontrado) {

            for (Producto producto : totalProductos) {

                if (producto.getCodigo().equalsIgnoreCase(codigoBuscado)) {
                    codigoProducto.setText(producto.getCodigo());
                    nombreProducto.setText(producto.getNombre());
                    precioProducto.setText(Integer.toString(producto.getPrecio()));
                    origenProducto.setText(producto.getOrigen());

                }

            }
            return codigoBuscado;
        } else {

            cambiarEstadoBotones(true);
            JOptionPane.showMessageDialog(Boutique_de_Aromas.this, "Código no encontrado", "Error:", JOptionPane.ERROR_MESSAGE);
            return null;
        }

    }

    public void guardarEdicion(String codigoBuscado) {
        String nombre = nombreProducto.getText();
        String precio = precioProducto.getText();
        String origen = origenProducto.getText();

        // NOMBRE
        if (nombre == null || nombre.trim().isEmpty()) {
            JOptionPane.showMessageDialog(Boutique_de_Aromas.this, "Campo vacio en nombre. Añada campo solicitado", "Error:", JOptionPane.ERROR_MESSAGE);
            return;
        }

        // PRECIO
        if (precio == null || precio.trim().isEmpty()) {
            JOptionPane.showMessageDialog(Boutique_de_Aromas.this, " Campo vacio en precio . Añada el campo solicitado.", "Error:", JOptionPane.ERROR_MESSAGE);
            return;

        }

        int realPrecio;

        try {
            realPrecio = Integer.parseInt(precio);

            if (realPrecio <= 0) {
                JOptionPane.showMessageDialog(Boutique_de_Aromas.this, "El precio debe ser mayor mayor o igual a 0.", "Error.", JOptionPane.ERROR_MESSAGE);
                return;
            }

        } catch (NumberFormatException e) {
            JOptionPane.showMessageDialog(Boutique_de_Aromas.this, "Debe ingresar un número entero.", "Error.", JOptionPane.ERROR_MESSAGE);
            return;

        }

        // ORIGEN
        if (!esSoloLetras(origen)) {
            return;
        }

        for (Producto producto : totalProductos) {
            if (producto.getCodigo().equalsIgnoreCase(codigoBuscado)) {

                int precioParseado = Integer.parseInt(precio);

                producto.setNombre(nombre);
                producto.setPrecio(precioParseado);
                producto.setOrigen(origen);

            }

        }

    }
     // PARA BLOQUEAR BOTONES AL HACER CLICK.
    public void cambiarEstadoBotones(boolean activar) {  // CAMBIAR
        botonAgregarProducto.setEnabled(activar);
        botonCalcularEstadistica.setEnabled(activar);
        botonBorrarUltimoRegistro.setEnabled(activar);

        codigoProducto.setEditable(activar);

    }

    public void editarPorCodigo(String codigoNuevo, String nombreNuevo, int precioNuevo, String origenNuevo) {

        for (Producto producto : totalProductos) {
            if (producto.getCodigo().equalsIgnoreCase(codigoNuevo)) {

                producto.setNombre(nombreNuevo);
                producto.setPrecio(precioNuevo);
                producto.setOrigen(origenNuevo);

            }
        }
    }

    public boolean buscarCodigo(String codigoNuevo) {
        boolean encontrado = false;

        for (Producto producto : totalProductos) {
            if (producto.getCodigo().equalsIgnoreCase(codigoNuevo)) {

                encontrado = true;

            }
        }
        return encontrado;
    }

    // BORRAR 
    public boolean borrarProducto() {
        if (totalProductos.isEmpty()) {
            return false;
        }
        totalProductos.remove(totalProductos.size() - 1);

        return true;
    }

    // CALCULOS
    public int totalPrecio() {
        int total = 0;

        for (Producto producto : totalProductos) {
            total += producto.getPrecio();

        }

        return total;
    }

    public double promedioProductos() {
        if (totalProductos.isEmpty()) {
            return 0;

        }
        return totalPrecio() / (double) totalProductos.size();

    }

    public Producto productoCaro() {
        if (totalProductos.isEmpty()) {
            return null;
        }
        Producto caro = totalProductos.get(0);

        for (Producto producto : totalProductos) {
            if (producto.getPrecio() > caro.getPrecio()) {
                caro = producto;

            }
        }
        return caro;
    }

    public Producto productoBarato() {
        if (totalProductos.isEmpty()) {
            return null;
        }
        Producto barato = totalProductos.get(0);

        for (Producto producto : totalProductos) {
            if (producto.getPrecio() < barato.getPrecio()) {
                barato = producto;

            }
        }
        return barato;
    }

    public String descuento() {
        int total = totalPrecio();

        if (total > 100000) {
            return "Gracias por elegir fragancias conscientes! Has ganado un set exclusivo de velas aromáticas ";

        } else if (total >= 30000 && total <= 100000) {
            return "Obtienes un cupón del 15% de descuento en tu próxima visita";

        } else {
            return "Gracias por tu compra. ¡Esperamos verte pronto en Boutique de Aromas!";
        }
    }

    public static void main(String[] args) {
        new Boutique_de_Aromas();

    }

}

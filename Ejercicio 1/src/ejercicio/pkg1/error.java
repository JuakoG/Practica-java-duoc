/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ejercicio.pkg1;

/**   boolean codigoValido = false;
     

        while (!codigoValido) {

          String campoCodigo =  codigoProducto.getText();

            if (campoCodigo == null) {
                return;

            }

            if (campoCodigo.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Error: hay campos vacíos. Complete todos los datos.");
            } else {
                codigoValido = true;
            }

        }

        // NOMBRE
        boolean nombrevalido = false;
           String campoNombre = "" ;
        while (!nombrevalido) {

            campoNombre = JOptionPane.showInputDialog("Ingrese el nombre del producto.");

            if (campoNombre == null) {
                return;

            }

            if (campoNombre.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Error: hay campos vacíos. Añada el nombre del producto en el campo.");
            } else {
                nombrevalido = true;
            }
        }

        // PRECIO
        boolean precioValido = false;
           String campoPrecio = "" ;
        while (!precioValido) {

           campoPrecio = JOptionPane.showInputDialog("Ingrese precio del producto.");

            if (campoPrecio == null) {
                return;

            }

            if (campoPrecio.trim().isEmpty()) {
                JOptionPane.showMessageDialog(this,
                        "Error: ingrese el precio del producto.");
            } else {
                try {

                    int precio = Integer.parseInt(campoPrecio);

                    if (precio <= 0) {
                        JOptionPane.showMessageDialog(this,
                                "Error: el precio debe ser mayor que 0.");
                    } else {
                        precioValido = true;
                    }

                } catch (NumberFormatException e) {
                    JOptionPane.showMessageDialog(this,
                            "Error: debe ingresar un numero");
                }
            }
        }
            

            // ORIGEN
            boolean origenValido = false;
            String campoOrigen = "" ;

            while (!origenValido) {

                 campoOrigen = JOptionPane.showInputDialog("Ingrese el origen del producto.");

                if (campoOrigen == null || campoOrigen.trim().isEmpty()) {
                    JOptionPane.showMessageDialog(null, "Campo vacío.");
                } else {

                    boolean valido = true;

                    for (int i = 0; i < campoOrigen.length(); i++) {
                        char c = campoOrigen.charAt(i);

                        if (c == ' ') {
                            continue;
                        }

                        if (!Character.isLetter(c)) {
                            valido = false;
                            break;
                        }
                    }

                    if (valido) {
                        origenValido = true;
                    } else {
                        JOptionPane.showMessageDialog(null, "Solo letras.");
                    }
                }
            }
           ArrayList<productos> guardarProductos = new ArrayList<>();
           
            String codigo = campoCodigo.getText();
            String nombre = campoNombre;
            int precio = Integer.parseInt(campoPrecio);
            String origen = campoOrigen;

            productos nuevo = new productos(codigo, nombre, precio, origen);

            guardarProductos.add(nuevo);
        
    

    
    }
 *
 * @author Usuario
 */
public class error {
    
}

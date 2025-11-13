package S_Tienda;

import java.util.*;
import javax.swing.*;

public class C_Prueba {

    public static void main(String[] args) {

        String[] opciones = {"Impresion de lista", "Salir"};
        int opcion;
        ArrayList<Producto> productos = new ArrayList<>();
        //Crear instancias de las clases concretas
        Bicicleta bici = new Bicicleta("Alubike Kodiak", 11000, "R29");
        Telefono tel = new Telefono("SAMSUNG Galaxy M35 5G", 5500, 6);
        Audifonos audifonos = new Audifonos("QCY MeloBuds Pro", 749.10, "Negro");
        Teclado tecla = new Teclado("TERPORT TR95 TKL", 700, "Mecanico");
        productos.add(audifonos);
        productos.add(tecla);
        productos.add(bici);
        productos.add(tel);

        while (true) {
            opcion = JOptionPane.showOptionDialog(null, "Seleccione alguna de las opciones",
                    "Menu de opciones", -1, 1, null, opciones, opciones[0]);

            switch (opcion) {
                case 0:
                    StringBuilder detallesProducto = new StringBuilder("==Detalles de los productos==\n");
                    for (Producto producto : productos) {
                        detallesProducto.append(producto.mostrarDetalles()).append("\n");
                    }
                    JOptionPane.showMessageDialog(null, detallesProducto.toString(),
                            "Detalles de los productos", 1);
                    StringBuilder descuentosAplicados = new StringBuilder("==Aplicando descuentos==\n");
                    // Aplicar descuento a los productos que implementan la interfaz Descuento
                    for (Producto producto : productos) {
                        if (producto instanceof Descuento) {
                            ((Descuento) producto).aplicarDescuento(15);
                            descuentosAplicados.append("Descuento aplicado a: ").append(producto.nombre)
                                    .append(", Nuevo precio: $")
                                    .append(String.format("%.2f", producto.precio)).append("\n");
                        }
                    }
                    JOptionPane.showMessageDialog(null, descuentosAplicados.toString(),
                            "Aplicación de Descuentos", 1);

                    StringBuilder detallesDespuesDescuento = new StringBuilder("==Detalles "
                            + "de los productos después de aplicar descuentos==\n");
                    for (Producto producto : productos) {
                        detallesDespuesDescuento.append(producto.mostrarDetalles()).append("\n");
                    }
                    JOptionPane.showMessageDialog(null, detallesDespuesDescuento.toString(),
                            "Detalles Actualizados", 1);
                    break;
                case 1:
                    JOptionPane.showMessageDialog(null, "**Saliendo del programa**", "Salida", 0);
                    System.exit(0);
                    break;
            }
        }
    }
}

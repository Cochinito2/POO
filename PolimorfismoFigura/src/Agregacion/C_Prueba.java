package Agregacion;

import java.util.*;
import javax.swing.*;

public class C_Prueba {

    public static void main(String[] args) {

        String[] opciones = {"Circulo", "Rectangulo", "Salir"};
        int opcion;
        String nombre, color;
        double radio, alto, ancho;

        while (true) {
            opcion = JOptionPane.showOptionDialog(null, "Seleccione alguna figura que desea almacenar",
                    "Menu De Opciones", -1, 1, null, opciones, opciones[0]);

            switch (opcion) {
                case 0:
                    nombre = JOptionPane.showInputDialog("Ingrese el nombre: ");
                    color = JOptionPane.showInputDialog("Ingrese el color:");
                    radio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el radio:"));
                    Circulo c = new Circulo(nombre, color, radio);
                    c.dibuja();
                    break;
                case 1:
                    nombre = JOptionPane.showInputDialog("Ingrese el nombre: ");
                    color = JOptionPane.showInputDialog("Ingrese el color:");
                    ancho = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el ancho:"));
                    alto = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el alto:"));
                    Rectangulo rec = new Rectangulo(nombre, color, alto, ancho);
                    rec.dibuja();
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null, "**Saliendo del programa.**", "Salida", -1);
                    System.exit(0);
                    break;
            }
        }
    }
}

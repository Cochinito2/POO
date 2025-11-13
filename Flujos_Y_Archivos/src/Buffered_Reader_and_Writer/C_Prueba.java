package Buffered_Reader_and_Writer;

import javax.swing.JOptionPane;

public class C_Prueba {

    public static void main(String[] args) {
        int opcion;
        String texto, leer;
        String[] opciones = {"Escribir Archivo", "Leer Archivo", "Salir"};
        ArchivoText archivo = new ArchivoText("datos.txt");

        while (true) {
            opcion = JOptionPane.showOptionDialog(null, "Selecciona alguna de "
                    + "las opciones", "OPCIONES", -1, 1, null, opciones, opciones[0]);

            switch (opcion) {
                case 0:
                    texto = JOptionPane.showInputDialog("Escriba lo que desea guardar.");
                    archivo.escribir(texto);
                    JOptionPane.showMessageDialog(null, "Escritura guardada con exito.",
                            "GUARDADO", 1);
                    break;
                case 1:
                    leer = archivo.leer();
                    JOptionPane.showMessageDialog(null, "Contenido Del Archivo. " 
                            + "\n" + leer,"Archivo", 1);
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null, "**Saliendo del programa**",
                            "SALIDA", 0);
                    System.exit(0);
                    break;
            }
        }
    }
}
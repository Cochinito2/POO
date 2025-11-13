package Archivos_De_Texto;

import javax.swing.JOptionPane;

public class Prueba_Archivo {

    public static void main(String[] args) {
        String nombreArchivo = JOptionPane.showInputDialog("Ingrese el nombre "
                + "de archivo (ej. archivo.txt)");
        archivoPrincipal gestorArchivos = new archivoPrincipal(nombreArchivo);
        int opcion;
        String[] opciones = {"Crear Archivo", "Escribir En El Archivo",
            "Leer El Archivo", "Ver Propiedades Del Archivo", "Salir"};

        while (true) {
            opcion = JOptionPane.showOptionDialog(null, "Seleccione alguna"
                    + "de las siguientes opciones", "Menu De Opciones",
                    -1, 1, null, opciones, opciones[0]);

            switch (opcion) {
                case 0:
                    if (gestorArchivos.crearArchivo()) {
                        JOptionPane.showMessageDialog(null, "Archivo creado exitosamente.",
                                "SUBIDO", 1);
                    } else {
                        JOptionPane.showMessageDialog(null, "El archivo ya existia o no se "
                                + "pudo crear.", "ERROR", 0);
                    }
                    break;
                case 1:
                    String contenido = JOptionPane.showInputDialog("Ingrese el texto que desea escribir: ");
                    int append = JOptionPane.showConfirmDialog(null, "¿Desea agregar "
                            + "al final del archivo?", "MODO ESCRITURA", JOptionPane.YES_NO_OPTION);
                    gestorArchivos.escribirArchivos(contenido, append == JOptionPane.YES_OPTION);
                    JOptionPane.showMessageDialog(null, "Texto escrito correctamente.",
                             "Archivo", 1);
                    break;
                case 2:
                    JOptionPane.showMessageDialog(null, "Contenido del archivo: ",
                            "Propiedades del archivo",1);
                    gestorArchivos.leerArchivo();
                    break;
                case 3:
                    gestorArchivos.mostrarPropiedades();
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null, "**Saliendo del programa**",
                            "SALIDA", 1);
                    System.exit(0);
                    break;
            }
        }

        /*JOptionPane.showMessageDialog(null, "Creando archivo...", "INICIALIZANDO", 1);
        if (gestorArchivos.crearArchivo()) {
            JOptionPane.showMessageDialog(null, "Archivo creado exitosamente.",
                    "SUBIDO", 1);
        } else {
            JOptionPane.showMessageDialog(null, "El archivo ya existia o no se "
                    + "pudo crear.", "ERROR", 0);
        }
        
        JOptionPane.showMessageDialog(null, "Escribiendo en el archivo...",
                    "INICIALIZANDO", 1);
        JOptionPane.showMessageDialog(null, 
                gestorArchivos.escribirArchivos("Primera linea del archivo.",false),
                    "SUBIDO", 1);*/
    }
}

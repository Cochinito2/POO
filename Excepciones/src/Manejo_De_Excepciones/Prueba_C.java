package Manejo_De_Excepciones;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;
import javax.swing.JOptionPane;

public class Prueba_C {

    public static String Leer(String rutaArchivo) throws IOException {
        BufferedReader br = null;

        try {
            br = new BufferedReader(new FileReader(rutaArchivo));
            return br.readLine();
        } finally {
            if (br != null) {
                br.close();
            }
        }
    }

    public static void main(String[] args) {
        String nombreArchivo = "\\C:\\Users\\lezrr\\OneDrive\\Documentos\\trueRuta.txt";
        String primeraLinea;

        try {
            nombreArchivo = JOptionPane.showInputDialog("Introduce la ruta del archivo: ");
            primeraLinea = Leer(nombreArchivo);
            JOptionPane.showMessageDialog(null, "Primera linea del archivo es: "
                    + primeraLinea, "Archivo", 1);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Ocurrio un error al leer el archivo: "
                    + e.getMessage(), "ERROR", 0);
            JOptionPane.showMessageDialog(null, "Por favor, Asegurate de que "
                    + "la ruta sea correcta y exista.", "AVISO", 0);
        } catch (Exception e) {
            JOptionPane.showMessageDialog(null, "Ocurrio un error inesperado > "
                    + e.getMessage(), "ERROR", 0);
        } finally {
            JOptionPane.showMessageDialog(null, "El programa finalizo correctamente.",
                    "SALIDA", 1);
        }
    }
}
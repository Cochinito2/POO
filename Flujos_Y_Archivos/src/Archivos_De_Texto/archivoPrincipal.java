package Archivos_De_Texto;

import java.io.*;
import javax.swing.JOptionPane;

public class archivoPrincipal {

    private File archivo;

    //constructor
    public archivoPrincipal(String nombreArchivo) {
        this.archivo = new File(nombreArchivo);
    }

    //Metodos
    //Crear un archivo si no existe
    public boolean crearArchivo() {
        try {
            if (!archivo.exists()) {
                return archivo.createNewFile();
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al crear el archivo: "
                    + e.getMessage(), "ERROR", 0);
        }
        return false;
    }

    //Escribir texto al archivo
    public void escribirArchivos(String contenido, boolean append) {
        try ( FileWriter file = new FileWriter(archivo, append);  
                BufferedWriter bw = new BufferedWriter(file)) {
            bw.write(contenido);
            bw.newLine();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al escribir en el archivo: "
                    + e.getMessage(), "ERROR", 0);
        }
    }

    //Leer archivo completo
    public void leerArchivo() {
        if (!archivo.exists()) {
            JOptionPane.showMessageDialog(null, "El archivo no existe.",
                    "Archivo no existente", 1);
            return;
        }
        try ( BufferedReader br = new BufferedReader(new FileReader(archivo))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                JOptionPane.showMessageDialog(null, linea);
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al leer el archivo completo.",
                    "ERROR", 0);
        }
    }

    //Mostrar porpiedades del los archivos
    public String toString() {
        return "Nombre: " + archivo.getName() + "\nRuta Absoluta: " + archivo.getAbsolutePath()
                + "\nTamano (Bytes): " + archivo.length() + "\nEscribible: " + archivo.canWrite()
                + "\nLegible: " + archivo.canRead()
                + "\nUltima Modificacion: " + archivo.lastModified();
    }

    public void mostrarPropiedades() {
        if (!archivo.exists()) {
            JOptionPane.showMessageDialog(null, "El archivo no existe.",
                    "ARCHIVO NO EXISTENTE", 0);
            return;
        }
        JOptionPane.showMessageDialog(null, toString(), "PROPIEDADES DEL ARCHIVO", 1);
    }

    //getter para acceder de afuera
    public File getArchivo() {
        return archivo;
    }
}

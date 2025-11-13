package Buffered_Reader_and_Writer;

import java.io.*;
import javax.swing.*;

public class ArchivoText {

    private String rutaArchivo;

    //Constructor
    public ArchivoText(String rutaArchivo) {
        this.rutaArchivo = rutaArchivo;
    }

    //Metodo para escribir en el archivo
    public void escribir(String contenido) {
        try ( BufferedWriter BW = new BufferedWriter(new FileWriter(rutaArchivo))) {
            BW.write(contenido);
            BW.newLine();
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al escribir en el archivo."
                    + e.getMessage(), "ERROR", 0);
        }
    }

    //Metodo para leer el archivo
    public String leer() {
        StringBuffer contenido = new StringBuffer();
        try ( BufferedReader BR = new BufferedReader(new FileReader(rutaArchivo))) {
            String line;
            while ((line = BR.readLine()) != null) {
                contenido.append(line).append("\n");
            }
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al leer el archivo."
                    + e.getMessage(), "ERROR", 0);
        }
        return contenido.toString();
    }
}
package Archivos_Binarios;

import java.io.*;
import java.util.*;
import javax.swing.*;

public class Datos implements Serializable {

    private ArrayList<Double> valores;

    public Datos() {
        valores = new ArrayList<>();
    }

    public void agregarvalores(double valor) {
        valores.add(valor);
    }

    public ArrayList<Double> getValores() {
        return valores;
    }

    public void setValores(ArrayList<Double> valores) {
        this.valores = valores;
    }

    //Metodo para guardar el objeto en un archivo binario
    public void guardarArchivo(String nombreArchivo) {
        try ( ObjectOutputStream OOS = new ObjectOutputStream(new FileOutputStream(nombreArchivo))) {
            OOS.writeObject(this);
            JOptionPane.showMessageDialog(null, "Datos almacenados correctamente "
                    + "en el archivo binario.", "GUARDADO", 1);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al guardar los datos en el archivo binario. "
                    + e.getMessage(), "GUARDADO", 1);
        }
    }

    //Metodo para leer un objeto de datos en un archivo binario
    public static Datos leerArchivo(String nombreArchivo) {
        try ( ObjectInputStream OIS = new ObjectInputStream(new FileInputStream(nombreArchivo))) {
            return (Datos) OIS.readObject();
        } catch (IOException | ClassNotFoundException e) {
            JOptionPane.showMessageDialog(null, "Error al leer el archivo: " + e.getMessage(),
                    "ERROR", 0);
            return null;
        }
    }

    //Metodo para agregar un valor nuevo a un archivo binario =
    public static void agregarValorArchivo(String nombreArchivo, double nuevoValor) {
        Datos datosExistentes = leerArchivo(nombreArchivo);
        if (datosExistentes == null) {
            datosExistentes = new Datos();
        }
        datosExistentes.agregarvalores(nuevoValor);
        datosExistentes.guardarArchivo(nombreArchivo);
    }
}

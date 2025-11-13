package EJ_19;

import javax.swing.JOptionPane;
import java.text.DateFormat;
import java.util.*;

public class C_Prueba {

    // ---- META ----
    public static void meta() {
        JOptionPane.showMessageDialog(null,
                "PROGRAMA: Serie de Fibonacci\n"
                + "Autor: Lezrra Jahir Rocha Sainez\n"
                + "Objetivo: Calcular la serie de Fibonacci "
                        + "y medir el tiempo de ejecución.",
                "Meta", JOptionPane.INFORMATION_MESSAGE);
    }

    // ---- DATOS ----
    public static int datos(SerieFibonacci obj) {
        return obj.pedirDatos();
    }

    // ---- PROCESO ----
    public static String proceso(SerieFibonacci obj, int n) {
        return obj.calcularSerie(n);
    }

    // ---- RESULTADOS ----
    public static void resultados(SerieFibonacci obj, String serie, 
            long tiempoEjecucion) {
        obj.mostrarResultados(serie, tiempoEjecucion);
    }

    // ---- NAVEGABILIDAD ----
    public static void navegabilidad() {
        int opc = JOptionPane.showConfirmDialog(null, 
                "¿Desea calcular otra serie?",
                "Continuar", JOptionPane.YES_NO_OPTION);
        if (opc == JOptionPane.YES_OPTION) {
            main(null);
        } else {
            JOptionPane.showMessageDialog(null, "Gracias por usar el programa."
                    + "\nFin de la ejecución.");
            System.exit(0);
        }
    }

    // ---- MAIN ----
    public static void main(String[] args) {
        meta();

        DateFormat fecha = DateFormat.getDateInstance();
        DateFormat hora = DateFormat.getTimeInstance(DateFormat.MEDIUM, 
                Locale.FRANCE);
        JOptionPane.showMessageDialog(null, "Hoy es: " + fecha.format(new Date())
                + "\nHora actual: " + hora.format(new Date()), "Fecha y hora", 
                JOptionPane.INFORMATION_MESSAGE);

        SerieFibonacci obj = new SerieFibonacci();

        long inicio = System.currentTimeMillis();
        int n = datos(obj);
        String serie = proceso(obj, n);
        long fin = System.currentTimeMillis();

        long tiempoEjecucion = fin - inicio;
        resultados(obj, serie, tiempoEjecucion);
        navegabilidad();
    }
}

package EJ_19;

import javax.swing.*;
import java.awt.*;
import java.text.DateFormat;
import java.util.*;

public class C_Prueba_2 {

    // ---------- META ----------
    public static void meta() {
        JOptionPane.showMessageDialog(null,
                "PROGRAMA: Serie de Fibonacci\n"
                + "Autor: Lezrra Jahir Rocha Sainez\n"
                + "Objetivo: Calcular la serie de Fibonacci y "
                + "medir el tiempo de ejecución.\n"
                + "Regla: No se permiten números negativos ni cero.",
                "Meta", JOptionPane.INFORMATION_MESSAGE);
    }

    // ---------- DATOS ----------
    public static int datos(SerieFibonacci obj) {
        int n = 0;
        boolean valido = false;

        while (!valido) {
            try {
                n = Integer.parseInt(JOptionPane.showInputDialog(
                        "Ingrese el número de términos que desea "
                        + "para la serie Fibonacci:"));
                if (n > 0) {
                    valido = true;
                } else {
                    JOptionPane.showMessageDialog(null,
                            "⚠️ Error: Ingrese un número entero positivo "
                            + "mayor que cero.",
                            "Dato inválido", JOptionPane.WARNING_MESSAGE);
                }
            } catch (NumberFormatException e) {
                JOptionPane.showMessageDialog(null,
                        "⚠️ Error: Debe ingresar un número entero válido.",
                        "Dato inválido", JOptionPane.WARNING_MESSAGE);
            }
        }

        return n;
    }

    // ---------- PROCESO ----------
    public static String proceso(SerieFibonacci obj, int n) {
        return obj.calcularSerie(n);
    }

    // ---------- RESULTADOS ----------
    public static void resultados(SerieFibonacci obj, String serie,
            long tiempoEjecucion) {
        obj.mostrarResultados(serie, tiempoEjecucion);
    }

    // ---------- NAVEGABILIDAD ----------
    public static void navegabilidad() {
        int opc = JOptionPane.showConfirmDialog(null, "¿Desea calcular otra serie?",
                "Continuar", JOptionPane.YES_NO_OPTION);
        if (opc == JOptionPane.YES_OPTION) {
            main(null);
        } else {
            JOptionPane.showMessageDialog(null, "Gracias por usar el programa."
                    + "\nFin de la ejecución.");
            System.exit(0);
        }
    }

    // ---------- MAIN ----------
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

package EJ_19;

import javax.swing.*;
import java.awt.*;

public class SerieFibonacci_2 {
    private int n;
    private String serie;

    public SerieFibonacci_2() {
        this.n = 0;
        this.serie = "";
    }

    // ---- PROCESO ----
    public String calcularSerie(int n) {
        int fnm1 = 0, fnm2 = 1, fn;
        StringBuilder sb = new StringBuilder();
        sb.append(fnm1);

        if (n > 1) {
            sb.append(", ").append(fnm2);
        }

        for (int i = 3; i <= n; i++) {
            fn = fnm1 + fnm2;
            sb.append(", ").append(fn);
            fnm1 = fnm2;
            fnm2 = fn;
        }

        serie = sb.toString();
        return serie;
    }

    // ---- RESULTADOS (con JTable) ----
    public void mostrarResultados(String serie, long tiempoEjecucion) {
        String[] elementos = serie.split(",\\s*");

        // Determinar cuántas columnas mostrar
        int columnas = 5;
        int filas = (int) Math.ceil((double) elementos.length / columnas);

        // Crear matriz de datos
        String[][] datos = new String[filas][columnas];
        int k = 0;
        for (int i = 0; i < filas; i++) {
            for (int j = 0; j < columnas; j++) {
                if (k < elementos.length) {
                    datos[i][j] = elementos[k++];
                } else {
                    datos[i][j] = "";
                }
            }
        }

        // Encabezados
        String[] headers = new String[columnas];
        for (int i = 0; i < columnas; i++) {
            headers[i] = "Término " + (i + 1);
        }

        JTable tabla = new JTable(datos, headers);
        tabla.setEnabled(false);
        tabla.setRowHeight(25);

        JScrollPane scroll = new JScrollPane(tabla);
        scroll.setPreferredSize(new Dimension(500, 200));

        JOptionPane.showMessageDialog(null, scroll,
                "Serie Fibonacci\nTiempo de ejecución: " + tiempoEjecucion + " ms",
                JOptionPane.INFORMATION_MESSAGE);
    }
}

package EJ_19;

import javax.swing.JOptionPane;

public class SerieFibonacci {

    private int n;
    private String serie;

    public SerieFibonacci() {
        this.n = 0;
        this.serie = "";
    }

    // ---- MÉTODO: Datos ----
    public int pedirDatos() {
        n = Integer.parseInt(JOptionPane.showInputDialog(
                "Ingrese el número de términos que desea para la serie "
                + "Fibonacci:"));
        return n;
    }

    // ---- MÉTODO: Proceso ----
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

// ---- MÉTODO: Resultados ----
    public void mostrarResultados(String serie, long tiempoEjecucion) {
        // Convertir la serie a arreglo
        String[] elementos = serie.split(",\\s*");

        // Crear tabla en texto (5 columnas por fila)
        StringBuilder tabla = new StringBuilder("Tabla de la serie Fibonacci:"
                + "\n\n");
        int columnas = 5; // Puedes cambiar este valor

        for (int i = 0; i < elementos.length; i++) {
            tabla.append(String.format("%-10s", elementos[i])); // ancho fijo
            if ((i + 1) % columnas == 0) {
                tabla.append("\n"); // salto de línea cada 5 columnas
            }
        }

        tabla.append("\n\nTiempo de ejecución: " + tiempoEjecucion + " ms");

        JOptionPane.showMessageDialog(null, tabla.toString(), "Tabla Fibonacci"
                , JOptionPane.INFORMATION_MESSAGE);
    }

}

/*
    public static void main(String args[]) {
        SerieFibonacci ej = new SerieFibonacci();
        DateFormat formateadorFecha = DateFormat.getDateInstance();
        DateFormat formateadorHora = DateFormat.getTimeInstance(DateFormat.MEDIUM, Locale.FRANCE);

        System.out.println("Calcula tiempo de ejecución de la serie Fibonacci\n");
        System.out.println("Hoy es: " + formateadorFecha.format(new Date()));

        long inicio = System.currentTimeMillis();
        int n = ej.data();
        ej.fibonacci(n);

        long fin = System.currentTimeMillis();
        long tiempoEjecucion = fin - inicio;

        System.out.println("\nEl tiempo de ejecución es: " + tiempoEjecucion + " milisegundos");

    }*/

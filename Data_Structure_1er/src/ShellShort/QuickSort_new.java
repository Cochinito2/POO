package ShellShort;

import cstio.*;
import java.io.*;
import java.util.*;

public class QuickSort_new {
    double A[] = new double[100];
    Pizarra p = new Pizarra();
    Dialog d = new Dialog();

    public void inicio() {
        p.out("Programa para ilustrar la lectura de archivos\n");
        p.out("para Ordenar ascendentemente sus datos con QuickSort:\n");
        p.setVisible(true);
    }

    public int datosin() {
        String file;
        int i = 0;

        file = d.readString("Deme nombre del archivo: ");
        if (!file.equals("")) 
            try {
                Scanner in = new Scanner(new File(file));

                while (in.hasNextDouble()) {
                    A[i++] = in.nextDouble();
                }
                in.close();
            } catch (IOException e) {
                e.printStackTrace();
            }
        else {
            d.display("No se pudo abrir el archivo:" + file);
        }
        return i;
    }

    // Implementación de QuickSort (tomado del que está en la pantalla)
    public void quickSort(double a[], int iz, int de) {
        int i = iz, j = de;
        double x, w;

        x = a[(iz + de) / 2]; // Pivote

        do {
            while (a[i] < x) i++;
            while (a[j] > x) j--;
            if (i <= j) {
                w = a[i];
                a[i] = a[j];
                a[j] = w;
                i++;
                j--;
            }
        } while (i <= j);

        if (iz < j) quickSort(a, iz, j);
        if (i < de) quickSort(a, i, de);
    }

    public void ordena(int n, double A[]) {
        quickSort(A, 0, n - 1);
    }

    public void reporta(int i) {
        p.out("Datos leídos: " + i + "\n");
        for (int j = 0; j < i; j++) {
            if (j % 10 == 0) {
                p.out("\n");
            }
            p.out(A[j] + "   ");
        }
        p.out("\n");
    }

    public void datosOut(String file, double[] A, int n) {
        PrintStream out = null;

        try {  // abre el archivo de salida
            out = new PrintStream(new FileOutputStream(file));

            for (int j = 0; j < n; j++) {
                if (j % 10 == 0) {
                    out.print("\n");
                }
                out.print(A[j] + "   ");
            }
            d.display("Se escribieron los datos en: " + file);
        } catch (FileNotFoundException e) {
            System.out.println("Error al dar salida en archivo: " + file);
            e.printStackTrace();
        } finally {
            if (out != null) out.close();
        } // cierra el archivo de salida
    }

    public static void main(String args[]) {
        QuickSort_new wf = new QuickSort_new();
        String target;
        int i;

        wf.inicio();
        i = wf.datosin();
        wf.reporta(i);

        wf.ordena(i, wf.A);  // QuickSort en lugar de ShellSort
        wf.reporta(i);

        target = wf.d.readString("Elige archivo de salida:");
        if (target.length() != 0) {
            wf.datosOut(target + ".qsort", wf.A, i);
        }
    }
}

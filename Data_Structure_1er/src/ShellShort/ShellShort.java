package ShellShort;

import cstio.*;
import java.io.*;
import java.util.*;

public class ShellShort {

    double A[] = new double[100];
    Pizarra p = new Pizarra();
    Dialog d = new Dialog();

    public void inicio() {
        p.out("Programa para ilustrar la lectura de archivos");
        p.out("para Ordenar ascendentemente sus datos:\n");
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
        } else {
            d.display("No se pudo abrir el archivo:" + file);
        }
        return i;
    }

    public void ordena(int n, double A[]) {
        double aux;
        int salto, k, j, ordenado;

        salto = n;
        while (salto > 1) {
            salto = salto / 2;
            do {
                ordenado = 1;
                for (j = 0; j <= n - 1 - salto; j++) {
                    k = j + salto;
                    if (A[j] > A[k]) {
                        aux = (float) A[j];
                        A[j] = A[k];
                        A[k] = aux;
                        ordenado = 0;
                    }
                }
            } while (ordenado == 0);
        }
    }

    public void reporta(int i) {
        p.out("Datos leidos:" + i + "\n");
        for (int j = 0; j < i; j++) {
            if (j % 10 == 0) {
                p.out("\n");
            }
            p.out(A[j] + "   ");
        }
    }

    public void datosOut(String file, double[] A, int n) {
        PrintStream out = null;

        try {  // abre el archivo de salida
            out = new PrintStream(new FileOutputStream(file));

            for (int j = 0; j < n; j++) {
                if (j % 10 == 0) {
                    p.out("\n");
                }
                out.print(A[j] + "   ");
            }
            d.display("Se escribieron los datos en:" + file);
        } catch (FileNotFoundException e) {
            System.out.println("Error al dar salida en archivo:" + file);
            e.printStackTrace();
        } finally {
            out.close();
        } // cierra el archivo de salida
    }

    public static void main(String args[]) {
        ShellShort wf = new ShellShort();
        String target;
        int i;

        wf.inicio();
        i = wf.datosin();
        wf.reporta(i);
        wf.ordena(i, wf.A);
        wf.reporta(i);
        target = wf.d.readString("Elige archivo de salida:");
        if (target.length() != 0) {
            wf.datosOut(target + ".short", wf.A, i);
        }

    }
}

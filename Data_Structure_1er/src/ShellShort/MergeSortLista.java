package ShellShort;

import cstio.*;
import java.io.*;
import java.util.*;
import javax.swing.*;

public class MergeSortLista {

    Pizarra P = new Pizarra();
    Dialog D = new Dialog();
    String ve1, ve2, vSort, file3;
    Scanner f1, f2, f3;
    PrintStream out = null;

    public void Inicio() {
        String text;
        text = "Programa para ilustrar la mezcla de archivos "
                + "previamente ordenados e intercalarlos para obtener: \n"
                + "Un nuevo archivo mas grande ordenando \n\n";
        JOptionPane.showMessageDialog(null, text, "INICIO", -1);
        P.setVisible(true);
    }

    void listaArchivos(String path) {
        File canal = new File(path);
        File[] lista = canal.listFiles();
        String l = "Archivos presentes en el subdirectorio de trabajo: ";

        l += path + "\n\n";
        for (int i = 0; i < lista.length; i++) {
            l = l + lista[i] + "\n";
            P.out(l);
        }
    }

    String data(String prompt) {
        String nombre = null;
        do {
            nombre = D.readString(prompt);
            if (nombre.equals("")) {
                listaArchivos("");
            }
        } while (nombre.length() <= 0);
        return nombre;
    }

    public boolean abrirArchivos() {
        String file1 = "", file2 = "";
        File arch1, arch2;

        file1 = data("Nombre del 1er archivo o <Enter> : ");
        file2 = data("De nombre del 2 archivo o <Enter> : ");
        file3 = data("Archivo de resultados? : ");
        arch1 = new File(file1);
        arch2 = new File(file2);

        if (arch1.exists() && arch2.exists()) {
            try {
                f1 = new Scanner(new File(file1));
                f2 = new Scanner(new File(file2));
                out = new PrintStream(file3);
                return true;
            } catch (IOException e) {
                D.display("Error al abrir archivos: " + file1 + "" + file2);
                e.printStackTrace();
                return false;
            }
        } else {
            D.display("No se puede abrir el archivo: ");
        }
        return false;
    }

    public void reporta(String file3){
        File arch3;
        String data;

        try {
            arch3 = new File(file3);
            if (arch3.exists()) {
                P.out("Datos ordenados en: " + file3 + "\n");
                f3 = new Scanner(new File(file3));
                while (f3.hasNextLine()) {
                    data = f3.nextLine();
                    P.out(data + "\n");
                }
            } else {
                P.out("No existe el archivo: " + file3);
            }
        } catch (FileNotFoundException fnfe) {
            fnfe.printStackTrace();
        }
    }

    public void intercala(Scanner f1, Scanner f2, PrintStream out) {
        if (f1.hasNextLine()) {
            ve1 = f1.nextLine();
        } else {
            System.out.println("No hay datos en el archivo 1 ");
        }
        if (f2.hasNextLine()) {
            ve2 = f2.nextLine();
        } else {
            System.out.println("No hay datos en el archivo 2 ");
        }
        while (f1.hasNextLine() && f2.hasNextLine()) {
            if (ve1.compareTo(ve2) <= 0) {
                //vSort = ve1;
                out.print(ve1 + "\n");
                ve1 = f1.nextLine();
            } else {
                //vSort = ve2;
                out.print(ve2 + "\n");
                ve2 = f2.nextLine();
            }
        }
        while (f1.hasNextLine()) {
            ve1 = f1.nextLine();
            out.print(ve1 + "\n");
        }
        while (f2.hasNextLine()) {
            ve2 = f2.nextLine();
            out.print(ve2 + "\n");
        }
        D.display("Se escribieron los datos en: " + file3);
    }

    public static void main(String args[]) {
        MergeSortLista MSL = new MergeSortLista();
        boolean sigue = false;

        MSL.Inicio();
        do {
            sigue = MSL.abrirArchivos();
        } while (!sigue);
        MSL.intercala(MSL.f1, MSL.f2, MSL.out);
        MSL.out.close();
        MSL.f1.close();
        MSL.f2.close();
        MSL.reporta(MSL.file3);
    }
}

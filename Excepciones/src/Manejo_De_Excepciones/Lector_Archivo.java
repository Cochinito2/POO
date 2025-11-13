package Manejo_De_Excepciones;

import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Lector_Archivo {

    public static  String Leer(String rutaArchivo) throws IOException {
        BufferedReader br = null;

        try {
            br = new BufferedReader(new FileReader(rutaArchivo));
            return br.readLine();
        } finally {
            if (br != null);
            br.close();
        }
    }
}

package Copia_Imagenes_Binarios;

import java.io.*;
import javax.swing.JOptionPane;

public class Imagene_Binaria {

    public static void main(String[] args){

        //Rutas de entradas y salidas
        String inputImagePath = "C:\\Users\\lezrr\\Downloads\\Hackeado.jpg";
        String outputImagePath = "C:\\Users\\lezrr\\Downloads\\Image.jpeg";

        //Proceso de copiado
        try ( FileInputStream inputStream = new FileInputStream(inputImagePath);  
              FileOutputStream outputStream = new FileOutputStream(outputImagePath)) {

            byte[] buffer = new byte[1024];//bloques de lectura
            int bytesRead;

            //Lectura y escritura hasta que no haya mas datos
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }
            JOptionPane.showMessageDialog(null, "Imagen copiada exactamente.",
                    "GUARDADO", 1);
        } catch (IOException e) {
            JOptionPane.showMessageDialog(null, "Error al copiar la imagen." + e.getMessage(),
                    "ERROR", 0);
            e.printStackTrace();
        }
    }
}
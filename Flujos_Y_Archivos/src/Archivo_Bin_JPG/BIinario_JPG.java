package Archivo_Bin_JPG;

import java.awt.image.BufferedImage;
import java.io.File;
import java.io.IOException;
import javax.imageio.ImageIO;
import javax.swing.JOptionPane;

public class BIinario_JPG {

    public static void main(String[] args){
        
        String inputImagePath = "C:\\Users\\lezrr\\Downloads\\cubo.png";
        String outputImagePath = "C:\\Users\\lezrr\\Downloads\\Copia_cubo.jpg";
        
        try {
            // Leer la imagen original
            BufferedImage originalImage = ImageIO.read(new File(inputImagePath));

            // Crear una nueva imagen en escala de grises con el doble de ancho y alto
            int width = originalImage.getWidth();
            int height = originalImage.getHeight();
            BufferedImage grayscaleImage = new BufferedImage(width * 2, height * 2, 10);

            // Copiar la imagen original en los cuatro cuadrantes
            for (int y = 0; y < height; y++) {
                for (int x = 0; x < width; x++) {
                    int rgb = originalImage.getRGB(x, y);
                    //Superior izq
                    grayscaleImage.setRGB(x, y, rgb);
                    //Superior derech
                    grayscaleImage.setRGB(x + width, y, rgb);
                    // Inferior izq 
                    grayscaleImage.setRGB(x, y + height, rgb);
                    // Inferior derech
                    grayscaleImage.setRGB(x + width, y + height, rgb);
                }
            }
            // Guardar la imagen resultante
            ImageIO.write(grayscaleImage, "jpg", new File(outputImagePath));
            JOptionPane.showMessageDialog(null, "Imagen convertida exitosamente "
                    + "con cuatro duplicaciones", "CONVERSION", 1);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

public class Image {
    public static void main(String[] args) {
        // Rutas de entrada y salida
        String inputImagePath = "ruta/a/tu/imagen.jpg";
        String outputImagePath = "ruta/a/tu/nueva_imagen.jpg";

        // Proceso de copiado
        try (FileInputStream inputStream = new FileInputStream(inputImagePath);
             FileOutputStream outputStream = new FileOutputStream(outputImagePath)) {

            byte[] buffer = new byte[1024]; // Bloques de lectura
            int bytesRead;

            // Lectura y escritura hasta que no haya más datos
            while ((bytesRead = inputStream.read(buffer)) != -1) {
                outputStream.write(buffer, 0, bytesRead);
            }

            System.out.println("✅ Imagen copiada exitosamente.");

        } catch (IOException e) {
            System.err.println("❌ Error al copiar la imagen:");
            e.printStackTrace();
        }
    }
}

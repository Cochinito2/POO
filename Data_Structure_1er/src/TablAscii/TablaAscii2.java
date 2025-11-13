package TablAscii;

import javax.swing.*;
import java.awt.*;
import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;
import java.nio.charset.Charset;

public class TablaAscii2 {

    public static void main(String[] args) {
        SwingUtilities.invokeLater(TablaAscii2::ejecutar);
    }

    private static void ejecutar() {
        String tabla = generarTabla();
        mostrarEnPantalla(tabla);
        guardarEnArchivo(tabla, "Tabla_CP437.txt");
    }

    // Generar tabla como texto
    private static String generarTabla() {
        StringBuilder sb = new StringBuilder();

        // Usamos la página de códigos IBM PC original (437)
        Charset cp437 = Charset.forName("Cp437");
        byte[] bytes = new byte[256];
        for (int i = 0; i < 256; i++) {
            bytes[i] = (byte) i;
        }
        String mapa = new String(bytes, cp437);

        sb.append("TABLA DE CÓDIGOS IBM PC (Code Page 437) - 1980\n");
        sb.append("Formato: DEC (HEX) CAR\n\n");

        // Mostrar tabla con DEC, HEX y CAR
        for (int i = 0; i < 256; i++) {
            char ch = mapa.charAt(i);
            boolean imprimible = (i >= 32 && i != 127);
            String celda = imprimible ? String.valueOf(ch) : "·";
            sb.append(String.format("%3d (0x%02X) %-2s   ", i, i, celda));

            if ((i + 1) % 8 == 0) {
                sb.append("\n");
            }
        }

        // Leyenda de controles ASCII
        sb.append("\n\nCaracteres de control (0–31 y 127):\n");
        String[] controles = {
            "00 NUL", "01 SOH", "02 STX", "03 ETX", "04 EOT", "05 ENQ", "06 ACK"
                , "07 BEL","08 BS ", "09 TAB", "0A LF ", "0B VT ", "0C FF ", 
                "0D CR ", "0E SO ", "0F SI ","10 DLE", "11 DC1", "12 DC2", 
                "13 DC3", "14 DC4", "15 NAK", "16 SYN", "17 ETB","18 CAN", 
                "19 EM ", "1A SUB", "1B ESC", "1C FS ", "1D GS ", "1E RS ", 
                "1F US ","7F DEL"
        };
        for (int i = 0; i < controles.length; i++) {
            sb.append(controles[i]);
            if ((i + 1) % 8 == 0) {
                sb.append("\n");
            } else {
                sb.append("   ");
            }
        }

        sb.append("\n\nNota: Usa una fuente monoespaciada con soporte" +
                "CP437/Unicode\n"
                + "(Consolas, DejaVu Sans Mono, Lucida Console, etc.) "
                + "para ver símbolos y trazos.\n");

        return sb.toString();
    }

    // Mostrar tabla en JOptionPane con scroll
    private static void mostrarEnPantalla(String tabla) {
        JTextArea area = new JTextArea(tabla);
        area.setEditable(false);
        area.setFont(new Font("Consolas", Font.PLAIN, 14));
        area.setLineWrap(false);

        JScrollPane scroll = new JScrollPane(area);
        scroll.setPreferredSize(new Dimension(950, 600));

        JOptionPane.showMessageDialog(
                null,
                scroll,
                "Tabla IBM PC - Code Page 437",
                JOptionPane.PLAIN_MESSAGE
        );
    }

    // Guardar tabla en archivo TXT
    private static void guardarEnArchivo(String tabla, String nombreArchivo) {
        try ( BufferedWriter writer = new BufferedWriter(new FileWriter(nombreArchivo))) {
            writer.write(tabla);
            JOptionPane.showMessageDialog(
                    null,
                    "La tabla se guardó correctamente en:\n" + nombreArchivo,
                    "Archivo generado",
                    JOptionPane.INFORMATION_MESSAGE
            );
        } catch (IOException e) {
            JOptionPane.showMessageDialog(
                    null,
                    "Error al guardar el archivo: " + e.getMessage(),
                    "Error",
                    JOptionPane.ERROR_MESSAGE
            );
        }
    }
}
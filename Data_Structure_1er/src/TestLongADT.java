// TAREA 1: TestLongADT
// ADT: java.lang.Long
// Autor: Rocha Sainez Lezrra Jahir
// Fecha: 20 de octubre de 2025
// Este programa prueba las prestaciones principales del tipo Long del paquete java.lang
// Se muestra en una ventana a pantalla completa con texto desplazable

import javax.swing.*;
import java.awt.*;

public class TestLongADT{

    public static void main(String[] args) {
        // ===== META =====
        JOptionPane.showMessageDialog(null,
                "TAREA 1 - ESTRUCTURAS DE DATOS\nADT: java.lang.Long\n\n"
              + "Este programa muestra varias prestaciones del tipo Long "
                        + "en una ventana completa.",
                "META", JOptionPane.INFORMATION_MESSAGE);

        // ===== DATOS =====
        long[] valores = {0L, 1L, -1L, Long.MAX_VALUE, Long.MIN_VALUE, 15L, 
            9876543210L};
        String[] cadenas = {"12345", "-98765", "9223372036854775807", 
            "18446744073709551615", "no-num"};
        StringBuilder salida = new StringBuilder();

        // ===== CÁLCULOS Y RESULTADOS =====
        salida.append("=== PRUEBA DE java.lang.Long ===\n\n");

        // 1) CREACIÓN Y MÉTODOS BÁSICOS
        salida.append("1) CREACIÓN Y MÉTODOS BÁSICOS:\n");
        salida.append(String.format("%-25s %-20s %-20s %-20s%n", "Valor", "longValue()", "toString()", "hashCode()"));
        salida.append("--------------------------------------------------------------------------\n");
        for (long v : valores) {
            Long L = Long.valueOf(v);
            salida.append(String.format("%-25d %-20d %-20s %-20d%n",
                    v, L.longValue(), L.toString(), L.hashCode()));
        }

        // 2) CONSTANTES
        salida.append("\n2) CONSTANTES:\n");
        salida.append(String.format("  Long.MAX_VALUE = %d%n", Long.MAX_VALUE));
        salida.append(String.format("  Long.MIN_VALUE = %d%n", Long.MIN_VALUE));
        salida.append(String.format("  Long.SIZE = %d bits%n", Long.SIZE));

        // 3) PARSEO DESDE STRING
        salida.append("\n3) PARSEO DESDE STRING:\n");
        for (String s : cadenas) {
            try {
                long p = Long.parseLong(s);
                salida.append(String.format("  parseLong(\"%s\") => %d%n", s, p));
            } catch (NumberFormatException e) {
                salida.append(String.format("  parseLong(\"%s\") => ERROR: %s%n", s, e.getMessage()));
            }
            try {
                long pu = Long.parseUnsignedLong(s);
                salida.append(String.format("  parseUnsignedLong(\"%s\") => %s%n", s, Long.toUnsignedString(pu)));
            } catch (NumberFormatException e) {
                salida.append(String.format("  parseUnsignedLong(\"%s\") => ERROR: %s%n", s, e.getMessage()));
            }
        }

        // 4) COMPARACIONES Y UTILIDADES
        long a = 123456789012345L;
        long b = -9876543210L;
        salida.append("\n4) COMPARACIONES Y UTILIDADES:\n");
        salida.append(String.format("  a = %d, b = %d%n", a, b));
        salida.append(String.format("  Long.compare(a,b) = %d%n", Long.compare(a, b)));
        salida.append(String.format("  Long.sum(a,b) = %d%n", Long.sum(a, b)));
        salida.append(String.format("  Long.max(a,b) = %d%n", Long.max(a, b)));
        salida.append(String.format("  Long.min(a,b) = %d%n", Long.min(a, b)));

        // 5) OPERACIONES A NIVEL DE BITS
        long bitEjemplo = 46080L;
        salida.append("\n5) OPERACIONES A NIVEL DE BITS:\n");
        salida.append(String.format("  bitEjemplo = %d (binario: %s)%n", bitEjemplo, Long.toBinaryString(bitEjemplo)));
        salida.append(String.format("  bitCount = %d%n", Long.bitCount(bitEjemplo)));
        salida.append(String.format("  highestOneBit = %d%n", Long.highestOneBit(bitEjemplo)));
        salida.append(String.format("  lowestOneBit = %d%n", Long.lowestOneBit(bitEjemplo)));
        salida.append(String.format("  rotateLeft(4) = %d%n", Long.rotateLeft(bitEjemplo, 4)));
        salida.append(String.format("  rotateRight(4) = %d%n", Long.rotateRight(bitEjemplo, 4)));
        salida.append(String.format("  reverseBytes = %d%n", Long.reverseBytes(bitEjemplo)));

        // 6) REPRESENTACIÓN UNSIGNED
        long unsignedSample = -1L;
        salida.append("\n6) REPRESENTACIÓN UNSIGNED:\n");
        salida.append(String.format("  signed: %d, toUnsignedString: %s%n",
                unsignedSample, Long.toUnsignedString(unsignedSample)));

        // 7) EQUALS Y HASHCODE
        Long x1 = Long.valueOf(1000L);
        Long x2 = Long.valueOf("1000");
        Long x3 = Long.valueOf(2000L);
        salida.append("\n7) EQUALS Y HASHCODE:\n");
        salida.append(String.format("  x1.equals(x2)? %b | hashCodes: %d / %d%n", x1.equals(x2), x1.hashCode(), x2.hashCode()));
        salida.append(String.format("  x1.equals(x3)? %b%n", x1.equals(x3)));

        salida.append("\n=== FIN DE PRUEBAS ===");

        // ===== VENTANA A PANTALLA COMPLETA =====
        JFrame frame = new JFrame("Resultados de la prueba del ADT Long");
        frame.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        frame.setExtendedState(JFrame.MAXIMIZED_BOTH); // pantalla completa

        JTextArea area = new JTextArea();
        area.setText(salida.toString());
        area.setFont(new Font("Consolas", Font.PLAIN, 16));
        area.setEditable(false);

        JScrollPane scroll = new JScrollPane(area);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        scroll.setHorizontalScrollBarPolicy(JScrollPane.HORIZONTAL_SCROLLBAR_ALWAYS);

        frame.add(scroll);
        frame.setVisible(true);
    }
}
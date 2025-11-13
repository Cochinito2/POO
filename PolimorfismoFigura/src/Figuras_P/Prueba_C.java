package Figuras_P;

import javax.swing.JOptionPane;

public class Prueba_C {

    public static void main(String[] args) {

        int opcion , lado;
        double radio, altura, base;
        String[] opciones = {"Circulo", "Cuadrado", "Triangulo", "Salir"};

        while (true) {
            opcion = JOptionPane.showOptionDialog(null, "Seleccione alguna opcion",
                    "MENU DE OPCIONES", -1, 1, null, opciones, opciones[0]);

            switch (opcion) {
                case 0:
                    radio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el radio deseado: "));
                    Ciculo c = new Ciculo(radio);
                    JOptionPane.showMessageDialog(null, c, "CIRCULO", 1);
                    break;
                case 1:
                    lado = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de lados: "));
                    Cuadrado cuadrado = new Cuadrado(lado);
                    JOptionPane.showMessageDialog(null, cuadrado.toString(), "CUADRADO", 1);
                    break;
                case 2:
                    altura = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la altura: "));
                    base = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la base: "));
                    Triangulo trian = new Triangulo(base, altura);
                    JOptionPane.showMessageDialog(null, trian.toString(), "TRIANGULO", 1);
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "**Saliendo del programa**", "SALIDA", -1);
                    System.exit(0);
                    break;
            }
        }
    }
}

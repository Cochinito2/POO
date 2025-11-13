package Figura_P2;

import javax.swing.JOptionPane;

public class C_Prueba {

    public static void main(String[] args) {

        int opcion, lado;
        double radio, altura, base;
        Figuras_2[] figuras = new Figuras_2[5];
        int contador = 0; // Contador para almacenar figuras
        String[] opciones = {"Circulo", "Cuadrado", "Triangulo", "Mostrar Figuras", "Salir"};

        while (true) {
            opcion = JOptionPane.showOptionDialog(null, "Seleccione alguna opcion",
                    "MENU DE OPCIONES", -1, 1, null, opciones, opciones[0]);

            switch (opcion) {
                case 0:
                    radio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese el radio deseado: "));
                    Circulo circulo = new Circulo(radio);
                    figuras[contador++] = circulo;//almacena circulo
                    break;
                case 1:
                    lado = Integer.parseInt(JOptionPane.showInputDialog("Ingrese el numero de "
                            + "lados para calcular el area: "));
                    Cuadrado cuadrado = new Cuadrado(lado);
                    figuras[contador++] = cuadrado;
                    break;
                case 2:
                    altura = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la altura: "));
                    base = Double.parseDouble(JOptionPane.showInputDialog("Ingrese la base: "));
                    Triangulo trian = new Triangulo(base, altura);
                    figuras[contador++] = trian;
                    break;
                case 3:
                    StringBuilder bull = new StringBuilder("--Figuras Almacenadas--\n");
                    for (int i = 0; i < contador; i++) {
                        bull.append("Figura: ").append(i + 1).append(":\n");
                        bull.append("Area: ").append(figuras[i].calcularArea()).append("\n");
                        bull.append("Numero de lados: ").append(figuras[i].numLados()).append("\n");
                        bull.append("==================\n");
                    }
                    JOptionPane.showMessageDialog(null, bull.toString(), "Figuras", 1);
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null, "**Saliendo del programa**", "SALIDA", -1);
                    System.exit(0);
                    break;
            }
        }
    }
}

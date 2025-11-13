package Herencia;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class ClasePrueba {

    public static void main(String[] args) {
        int opcion;
        int x, y;
        double radio, alto, ancho, baseMayor, baseMenor, altura;
        ArrayList<Figura> figuras = new ArrayList<>(); //Lista donde se almacenan las figuras creadas
        String[] opciones = {"Iniciar Rectangulo", "Iniciar Trapecio",
            "Iniciar Circulo", "Mostrar Figuras", "Salir"};// Arreglo con las opciones del menu

        while (true) {
            opcion = JOptionPane.showOptionDialog(null, "   **Seleccione una opcion**",
                    "MENU DE FIGURAS", JOptionPane.DEFAULT_OPTION, 1, null,
                    opciones, opciones[0]);

            switch (opcion) {
                case 0://Rectangulo
                    x = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la posicion de X: "));
                    y = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la posición de Y: "));
                    alto = Double.parseDouble(JOptionPane.showInputDialog("Ingresa el alto: "));
                    ancho = Double.parseDouble(JOptionPane.showInputDialog("Ingresa el acho: "));
                    //figuras.add se usa para agregar objetos al arraylist
                    figuras.add(new Rectangulo(x, y, ancho, alto));
                    break;
                case 1://Trapecio
                    x = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la posicion de X: "));
                    y = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la posición de Y: "));
                    baseMenor = Double.parseDouble(JOptionPane.showInputDialog("Ingresa la base menor: "));
                    baseMayor = Double.parseDouble(JOptionPane.showInputDialog("Ingresa la base mayor: "));
                    altura = Double.parseDouble(JOptionPane.showInputDialog("Ingresa la altura: "));
                    figuras.add(new Trapecio(x, y, baseMenor, baseMayor, altura));
                    break;
                case 2://Circulo
                    x = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la posicion de X: "));
                    y = Integer.parseInt(JOptionPane.showInputDialog("Ingrese la posición de Y: "));
                    radio = Double.parseDouble(JOptionPane.showInputDialog("Ingresa el radio: "));
                    figuras.add(new Circulo(x, y, radio));
                    break;
                case 3://Mostrar figuras
                    //Para concatenar todas las figuras almacenadas
                    StringBuilder bull = new StringBuilder("===Figuras Registradas===\n");
                    for (Figura fig : figuras){//Recorre la figura dentro de la lista
                        bull.append(fig.toString()).append("\n");
                    }
                    JOptionPane.showMessageDialog(null, bull.toString(),"RESULTADOS",1);
                    break;
                case 4:
                    JOptionPane.showMessageDialog(null, "**Saliendo del programa**", "SALIDA",0);
                    System.exit(0);
                    break;
            }
        }
    }
}
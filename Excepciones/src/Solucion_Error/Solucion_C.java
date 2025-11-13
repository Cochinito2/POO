package Solucion_Error;

import javax.swing.JOptionPane;

public class Solucion_C {

    public static void main(String[] args) {
        int opcion, lado;
        double radio, altura, base;
        String[] opciones = {"Circulo", "Cuadrado", "Triangulo", "Salir"};
        //Error: java.lang.NumberFormatException
        boolean entrada = false;
        //catch: Manejar errores
        //try: Validar una entrada
        //"!": Negacion

        while (true) {
            opcion = JOptionPane.showOptionDialog(null, "Seleccione alguna opcion",
                    "MENU DE OPCIONES", -1, 1, null, opciones, opciones[0]);

            if (opcion == 0) {
                while (!entrada) {
                    try {
                        String radioStr = JOptionPane.showInputDialog("Ingrese el radio deseado: ");
                        if (radioStr == null) {//Presiona cancelar
                            break;
                        }
                        radio = Double.parseDouble(radioStr);
                        Ciculo c = new Ciculo(radio);
                        JOptionPane.showMessageDialog(null, c, "CIRCULO", 1);
                        entrada = true;//entrada valida
                    } catch (NumberFormatException e) {//Entrada invalida
                        JOptionPane.showMessageDialog(null, "!CUIDADO¡,Debes ingresar "
                                + "numeros doubles", "AVISO", 0);
                        JOptionPane.showMessageDialog(null, "Intentalo de nuevo.");
                    }
                }
            }
            if (opcion == 1) {
                while (!entrada) {
                    try {
                        String ladoStr = JOptionPane.showInputDialog("Ingrese los lados "
                                + "que desee para calcular el area: ");
                        if (ladoStr == null) {
                            break;
                        }
                        lado = Integer.parseInt(ladoStr);
                        Cuadrado cubo = new Cuadrado(lado);
                        JOptionPane.showMessageDialog(null, cubo, "CUADRADO", 1);
                        entrada = true;
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "!Cuidado¡,Debes ingresar "
                                + "numeros doubles", "AVISO", 0);
                        JOptionPane.showMessageDialog(null, "Intentalo de nuevo.");
                    }
                }
            }
            if (opcion == 2) {
                while (!entrada) {
                    try {
                        String alturaStr = JOptionPane.showInputDialog("Ingrese la altura que desee: ");
                        String baseStr = JOptionPane.showInputDialog("Ingrese la base que desee: ");
                        if (alturaStr == null && baseStr == null) {
                            break;
                        }
                        altura = Double.parseDouble(alturaStr);
                        base = Double.parseDouble(baseStr);
                        Triangulo t = new Triangulo(base, altura);
                        JOptionPane.showMessageDialog(null, t, "TRIANGULO", 1);
                        entrada = true;
                    } catch (NumberFormatException e) {
                        JOptionPane.showMessageDialog(null, "!Cuidado¡,Debes ingresar "
                                + "numeros doubles", "AVISO", 0);
                        JOptionPane.showMessageDialog(null, "Intentalo de nuevo.");
                    }
                }
            } else if (opcion == 3) {
                JOptionPane.showMessageDialog(null, "**Saliendo del programa, "
                        + "Gracias por utilizar el programa.**", "SALIDA", 0);
                System.exit(0);
            } else {//Cuando el usuario cerro la ventana
                break;// salir del bucle
            }
        }
    }
}
/*
            **Ejemplo que implemente**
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
        }*/
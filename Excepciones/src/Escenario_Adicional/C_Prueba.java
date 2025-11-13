package Escenario_Adicional;

import javax.swing.JOptionPane;

public class C_Prueba {

    public static void main(String[] args) {
        String[] opciones = {"RETIRO", "DEPOSITO", "SALIR"};
        int opcion;
        cuentaAhorro cuenta = new cuentaAhorro(500.00);

        while (true) {
            opcion = JOptionPane.showOptionDialog(null, "Selecione algunas de las opciones "
                    + "presentadas", "Menu de opciones", -1, 1, null, opciones, opciones[0]);

            switch (opcion) {
                case 0: 
                    try {
                    double cantidadRetiro = Double.parseDouble(
                            JOptionPane.showInputDialog("Ingrese la cantidad que desea retirar:"));
                    cuenta.retiro(cantidadRetiro);
                } catch (fondosInsuficientes e) {
                    JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(),
                            "ERROR", 0);
                }
                break;
                case 1:
                    try {
                    double cantidadDeposito = Double.parseDouble(
                            JOptionPane.showInputDialog("Ingrese la cantidad a depositar:"));
                    cuenta.deposito(cantidadDeposito);
                } catch (depositoExcesivo e) {
                    JOptionPane.showMessageDialog(null, "¡Error!, Intento hacer un deposito"
                            + "excesivo de >> " + e.getMessage(), "ERROR", 0);
                }
                break;
                case 2:
                    JOptionPane.showMessageDialog(null, "**Saliendo del programa.**", "Salida", -1);
                    System.exit(0);
                    break;
            }
        }
    }
}
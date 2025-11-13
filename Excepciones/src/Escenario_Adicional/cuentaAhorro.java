package Escenario_Adicional;

import javax.swing.JOptionPane;

public class cuentaAhorro {

    private double saldo;

    public cuentaAhorro(double saldo) {
        this.saldo = saldo;
    }

    public void retiro(double cantidad) throws fondosInsuficientes {
        if (cantidad > saldo) {
            throw new fondosInsuficientes("Saldo insuficiente para retirar >> "
                    + cantidad);
        } else {
            saldo -= cantidad;
            JOptionPane.showMessageDialog(null, "Has retirado >> " + cantidad + "$",
                    "Retiro", 1);
            JOptionPane.showMessageDialog(null, "Saldo actual >> " + saldo + "$",
                    "Saldo", 1);
        }
    }

    public void deposito(double cantidad) throws depositoExcesivo {
        if (cantidad > 100000) {
            throw new depositoExcesivo("Saldo excesivo, "
                    + "Supera nuestro limite de saldo");
        } else {
            saldo += cantidad;
            JOptionPane.showMessageDialog(null, "Deposito >> " + cantidad + "$",
                    "DEPOSITOS", 1);
            JOptionPane.showMessageDialog(null, "Nuevo saldo >> " + saldo + "$",
                    "SALDO", 1);
        }
    }
}

package CrearManejar_ExcepcionesP;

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
            JOptionPane.showMessageDialog(null, "Has retirado >> " + cantidad,
                    "Retiro", 1);
            JOptionPane.showMessageDialog(null, "Saldo actual >> " + saldo,
                    "Saldo", 1);
        }
    }
}

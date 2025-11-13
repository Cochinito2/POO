package CrearManejar_ExcepcionesP;

import javax.swing.JOptionPane;

public class C_Prueba {

    public static void main(String[] args) {
        
        cuentaAhorro cuenta = new cuentaAhorro(500.00);
        try {
            cuenta.retiro(150.00);
        } catch (fondosInsuficientes e) {
            JOptionPane.showMessageDialog(null, "Error: " + e.getMessage(),
                    "ERROR", 0);
        }
    }
}

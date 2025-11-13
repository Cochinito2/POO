package Exepciones_Personalizadas;

import javax.swing.JOptionPane;

public class validadorPassword {

    public void validar(String password) throws Password {

        password = JOptionPane.showInputDialog("Ingrese una contraseña para su sesion: ");

        if (password.length() < 8) {
            throw new Password("Contraseña demasiado corta. Debe contener almenos 8 caracteres.");
        }
        if (!password.matches(".*\\d.*")) {
            throw new Password("La contraseña debe tener almenos un numero.");
        }
        if (!password.matches(".*[A-Z].*")) {
            throw new Password("La contraseña debe tener almenos una letra mayuscula.");
        }
        JOptionPane.showMessageDialog(null, "Contraseña: " + password, 
                "Contraseña valida, Sesion abierta.", 1);
    }
}
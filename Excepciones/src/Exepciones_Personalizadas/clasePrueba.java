package Exepciones_Personalizadas;

import javax.swing.JOptionPane;

public class clasePrueba {

    public static void main(String[] args) {
        //throw > lanzar una exepcion manualmente

        validadorPassword validador = new validadorPassword();
        try {
            validador.validar("abc");
        } catch (Password e) {
            JOptionPane.showMessageDialog(null, e.getMessage(), "Error de validadcion.", 0);
        }
    }
}
package Agregacion;

import java.awt.*;
import javax.swing.*;

class Circulo extends Figura {

    private double radio;

    public Circulo(String nombre, String color, double radio) {
        super(nombre, color);
        this.radio = radio;
    }

    @Override
    public void dibujar() {
    }

    @Override
    public String toString() {
        return super.toString() + "\nRadio del circulo: " + radio;
    }

    public void dibuja() {
        JFrame ventana = new JFrame("Imagen Ajustada");
        ventana.setSize(500, 400);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLayout(new BorderLayout());
        ImageIcon rutaImagen = new ImageIcon(getClass().getResource("/Imagenes/circulo.png"));
        Image imagenescala = rutaImagen.getImage().getScaledInstance(500, 400, Image.SCALE_SMOOTH);
        ImageIcon escalada = new ImageIcon(imagenescala);
        JOptionPane.showMessageDialog(null, this.toString(), "Circulo",
                JOptionPane.YES_OPTION, escalada);
        JLabel imagen = new JLabel(escalada);
        ventana.add(imagen, BorderLayout.CENTER);
    }
}
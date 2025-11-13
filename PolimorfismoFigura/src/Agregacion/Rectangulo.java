package Agregacion;

import java.awt.*;
import javax.swing.*;

class Rectangulo extends Figura {

    private double alto;
    private double ancho;

    public Rectangulo(String nombre, String color, double alto, double ancho) {
        super(nombre, color);
        this.alto = alto;
        this.ancho = ancho;
    }

    @Override
    public void dibujar() {
    }

    @Override
    public String toString() {
        return super.toString() + "\nAlto del rectangulo: " + alto
                + "\nAncho del rectangulo: " + ancho;
    }

    public void dibuja() {
        JFrame ventana = new JFrame("Imagen Ajustada");
        ventana.setSize(500, 400);
        ventana.setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        ventana.setLayout(new BorderLayout());
        ImageIcon rutaImagen = new ImageIcon(getClass().getResource("/Imagenes/rectangulo.jpg"));
        Image imagenescala = rutaImagen.getImage().getScaledInstance(500, 400, Image.SCALE_SMOOTH);
        ImageIcon escalada = new ImageIcon(imagenescala);
        JOptionPane.showMessageDialog(null, this.toString(), "Rectangulo",
                JOptionPane.YES_OPTION, escalada);
        JLabel imagen = new JLabel(escalada);
        ventana.add(imagen, BorderLayout.CENTER);
    }
}
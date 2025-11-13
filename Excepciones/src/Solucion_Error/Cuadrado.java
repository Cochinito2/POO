package Solucion_Error;

import Figuras_P.*;

class Cuadrado extends Figura implements Lados {

    private int lado;

    public Cuadrado(int lado) {
        this.lado = lado;
    }

    @Override
    public double calcularArea() {
        return lado * lado;
    }

    @Override
    public int numLados() {
        return 4;
    }

    @Override
    public String toString() {
        return "Lados: " + lado + "\nCalculo Del Area: " + calcularArea()
                + "\nNumero De Lados: " + numLados();
    }
}

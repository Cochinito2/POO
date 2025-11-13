package Solucion_Error;

import Figuras_P.*;

class Triangulo extends Figura implements Lados {

    private double base;
    private double altura;

    public Triangulo(double base, double altura) {
        this.altura = altura;
        this.base = base;
    }

    @Override
    public double calcularArea() {
        return (base * altura) / 2;
    }

    @Override
    public int numLados() {
        return 3;
    }

    @Override
    public String toString() {
        return "\nBase: " + base + "\nAltura: " + altura + "\nCalculo Del Area: "
                + calcularArea() + "\nNumero De Lados: " + numLados();
    }
}
package Figuras_P;

public abstract class Figura {

    private double calcularArea;

    public abstract double calcularArea();

    @Override
    public String toString() {
        return "Calculo del area: " + calcularArea;
    }

}

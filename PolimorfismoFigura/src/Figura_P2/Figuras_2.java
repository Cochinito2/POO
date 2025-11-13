package Figura_P2;

public abstract class Figuras_2 {

    private double calcularArea;

    public abstract double calcularArea();
    public abstract int numLados();

    @Override
    public String toString() {
        return "Calculo del area: " + calcularArea + "";
    }

}

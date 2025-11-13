package Herencia;

class Circulo extends Figura {

    protected double radio;

    public Circulo(int x, int y, double radio) {
        super(x, y);
        this.radio = radio;
    }

    @Override
    public double area() {
        return Math.PI * radio * radio;
    }

    public String toString() {
        return "--Circulo: " + super.toString() + "--" + "\nRadio: " + radio
                + "\nArea: " + area();
    }
}

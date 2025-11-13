package Herencia;

class Rectangulo extends Figura {

    protected double ancho, alto;

    public Rectangulo(int x, int y, double ancho, double alto) {
        super(x, y);
        this.alto = alto;
        this.ancho = ancho;
    }

    @Override
    public double area() {
        return ancho * alto;
    }

    public String toString() {
        return "--Rectangulo: " + super.toString() + "--" + "\nAncho: " + ancho
                + "\nAlto: " + alto + "\nArea: " + area();
    }
}
package Figura_P2;

class Circulo extends Figuras_2 implements Lados_2{

    private double radio;

    public Circulo(double radio) {
        this.radio = radio;
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
    
    @Override
    public String toString(){
        return "Radio: " + radio + "\nCalculo Del Area: " + calcularArea();
    }

    @Override
    public int numLados() {
        return 0;
    }

}

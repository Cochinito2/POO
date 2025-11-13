package Herencia;

class Trapecio extends Figura {

    protected double baseMenor, baseMayor, altura;

    public Trapecio(int x, int y, double baseMenor, double baseMayor, double altura) {
        super(x, y);
        this.altura = altura;
        this.baseMayor = baseMayor;
        this.baseMenor = baseMenor;
    }

    @Override
    public double area() {
        return (((baseMenor + baseMayor) / 2) * altura);
    }

    public String toString() {
        return "--Trapecio: " + super.toString() + "--" + "\nBase Menor: " + baseMenor
                + "\nBase Mayor: " + baseMayor + "\nAltura: " + altura + "\nArea: "
                + area();
    }
}
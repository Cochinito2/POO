package Figura_P2;

class Cuadrado extends Figuras_2 implements Lados_2 {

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
    public String toString(){
        return "Lados: " + lado + "\nCalculo Del Area: " + calcularArea()
                + "\nNumero De Lados: " + numLados();
    }

}

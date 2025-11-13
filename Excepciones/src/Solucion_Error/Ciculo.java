package Solucion_Error;

import Figuras_P.*;

class Ciculo extends Figura{

    private double radio;

    public Ciculo(double radio) {
        this.radio = radio;
    }

    Ciculo() {
    }

    @Override
    public double calcularArea() {
        return Math.PI * radio * radio;
    }
    
    @Override
    public String toString(){
        return "Radio: " + radio + "\nCalculo Del Area: " + calcularArea();
    }

}
//Equipo 1 Rocha Sainez Lezrra Jahir
public class Triangulo {
    
    private double base;    // entrada
    private double altura;    // entrada
    private double area;    // salida
    
    public void setBase (double value){
        base = value;
    }
    public void setAltura(double value){
        altura = value;
    }
    public double calcularArea(){
        area = (base * altura) / 2;
        return area;
    }
}

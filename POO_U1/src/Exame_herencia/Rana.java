package Exame_herencia;

public class Rana extends Anfibio {
    
    private String color;
    private boolean venenoso;
    private int saltos;
    
    public Rana(String especie, String caracter, String habitat,
            String color, boolean venenoso, int saltos) {
        super(especie, caracter, habitat);
        this.color = color;
        this.venenoso = venenoso;
        this.saltos = saltos;
    }
    
    @Override
    public String toString(){
        return "==Rana==" + super.toString() + "\nColor: " + color + "\nVeneno: " + (venenoso ? "Si" : "No") 
                + "\nSaltos que da por minuto: "+ saltos;
    }
}

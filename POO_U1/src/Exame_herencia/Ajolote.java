package Exame_herencia;

class Ajolote extends Anfibio {
    
    private String color;
    private boolean regeneracion;
    private double longitud;
    
    public Ajolote(String especie, String caracter, String habitat,
            String color, boolean regeneracion, double longitud) {
        super(especie, caracter, habitat);
        this.color = color;
        this.longitud = longitud;
        this.regeneracion = regeneracion;
    }
    
    @Override
    public String toString() {
        return "==Ajolote==" + super.toString() + "\nColor: " + color + "\nLongitud: " + longitud + " Cm" 
                + "\nRegeneracion: "+ (regeneracion ? "Si" : "No");
    }
    
}

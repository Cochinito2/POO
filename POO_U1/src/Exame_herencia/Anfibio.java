package Exame_herencia;

public abstract class Anfibio {

    private String especie;
    private String caracter;
    private String habitat;
    
    public Anfibio(){
    }
    
    public Anfibio(String especie, String caracter, String habitat){
        this.caracter = caracter;
        this.especie = especie;
        this.habitat = habitat;
    }
    
    @Override
    public String toString(){
        return "\nCaracter: " + caracter + "\nEspecie: " + especie + "\nHabitat: "
                + habitat; 
    }
    
}

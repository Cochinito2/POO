
package Videojuego_H;
//Clase derivada

class Guerrero extends Personaje{
    private int fuerza;

    //Constructor
    public Guerrero(String nombre, int nivel, int puntosDeVida, int fuerza, 
            String armaDefault, String habilidades){
        super(nombre,nivel,puntosDeVida,habilidades,armaDefault);
        this.fuerza = fuerza;
    }
    //Metodos
    @Override
    public void Atacar(){
        System.out.println(nombre + " Ataca con una espada con fuerza >> " + fuerza
        + "%!");
    }
    
    @Override
    public void Habilidades(){
        System.out.println("Su personaje " + nombre + " tiene una habilidad"
                + " especial >> " + habilidades);
    }
    //Metodo toString 
    @Override
    public String toString(){
        return super.toString() + "\nFuerza>> " + fuerza + "%";
    }
}
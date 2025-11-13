package Videojuego_H;
//Clase derivada

class Arquero extends Personaje {

    private int precision;
    //Contructor 
    public Arquero(String nombre, int nivel, int puntosDeVida, int precision,
            String habilidades, String armaDefault) {
        super(nombre, nivel, puntosDeVida, habilidades, armaDefault);
        this.precision = precision;
    }
    //Metodos
    @Override
    public void Atacar() {
        System.out.println(nombre + " Ataca con una flecha con una precision de >> " 
                + precision + "!%");
    }

    @Override
    public void Habilidades() {
        System.out.println("Su personaje " + nombre + " tiene una habilidad"
                + "especial " + habilidades);
    }
    //Metodo toString 
    @Override
    public String toString(){
        return super.toString() + "\nPrecision: " + precision + ".00%";
    }
}
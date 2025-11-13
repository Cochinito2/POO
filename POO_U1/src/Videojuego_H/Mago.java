package Videojuego_H;
//Clase derivada

class Mago extends Personaje {

    private int mana;
//Constructor
    public Mago(String nombre, int nivel, int puntosDeVida, int mana,
            String habilidades, String armaDefault) {
        super(nombre, nivel, puntosDeVida, habilidades, armaDefault);
        this.mana = mana;
    }
    //Metodos
    @Override
    public void Atacar() {
        System.out.println(nombre + " Ataco lanzando un hechizo --" +  mana + "!%");
    }

    @Override
    public void Habilidades() {
        System.out.println("Su personaje " + nombre + " tiene una habilidad"
                + " especial>> " + habilidades);
    }

    public void LanzarHechizo() {
        if(mana > 0){
            System.out.println(nombre + " Lanzo un hechizo, mana restante:" 
                    + (1 - mana));
        }
        else{
            System.out.println(nombre + " No tiene suficiente mana.");
        }
    }
    //Metodo toString
    @Override
    public String toString() {
        return super.toString() + "\nMana: " + mana + "%";
    }
}
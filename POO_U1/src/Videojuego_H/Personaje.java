package Videojuego_H;

//Clase base
public class Personaje {

    protected String nombre;
    protected int nivel;
    protected int puntosDeVida;
    protected String habilidades;
    protected String armaDefault;

    //Contructor
    public Personaje(String nombre, int nivel, int puntosDeVida, 
            String armaDefault, String habilidades) {
        this.nombre = nombre;
        this.nivel = nivel;
        this.puntosDeVida = puntosDeVida;
        this.armaDefault = armaDefault;
        this.habilidades = habilidades;
    }

    //Metodos
    public void Atacar() {
        System.out.println(nombre + " Ataca al enemigo!");
    }

    public void Habilidades() {
        System.out.println("Su personaje " + nombre + " tiene una habilidad"
                + " especial " + habilidades);
    }

    public void RecibirDano(int cantidad) {
        puntosDeVida -= cantidad;
        if (puntosDeVida < 0) {
            puntosDeVida = 0;
        }
        System.out.println(nombre + " Has recibido " + cantidad + " puntos de dano."
                + " Vida restante: " + puntosDeVida);
    }
    //metodo toString
    @Override
    public String toString() {
        return "Nombre: " + nombre + "\nNivel: " + nivel + "EXP" + 
                "\nPuntos De Vida: "+ puntosDeVida + "%" + "\nInvetario: "
                + armaDefault + "\nHabilidad: " + habilidades ;
    }
}
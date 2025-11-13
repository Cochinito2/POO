package Agregacion;

public abstract class Figura implements Dibujable{

    private String nombre;
    private String color;

    public Figura(String nombre, String color) {
        this.color = color;
        this.nombre = nombre;
    }

    @Override
    public String toString() {
        return "\nNombre de la figura: " + nombre + "\nColor de la figura: " + color;
    }
}
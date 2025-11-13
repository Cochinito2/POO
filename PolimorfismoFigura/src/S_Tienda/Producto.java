package S_Tienda;

public abstract class Producto {

    String nombre;
    double precio;

    public Producto(String nombre, double precio) {
        this.nombre = nombre;
        this.precio = precio;
    }

    abstract String mostrarDetalles();

    /*@verride
    public String toString() {
        return "Producto >> " + nombre + "\nPrecio >> $" + precio;
    }*/
}

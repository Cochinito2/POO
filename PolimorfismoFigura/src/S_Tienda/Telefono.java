package S_Tienda;

public class Telefono extends Producto implements Descuento, Categoria {

    private int almacenamiento;

    public Telefono(String nombre, double precio, int almacenamiento) {
        super(nombre, precio);
        this.almacenamiento = almacenamiento;
    }

    /*@Override
    public String toString() {
        return super.toString();
    }*/
    @Override
    String mostrarDetalles() {
        return this.Categoria() + "\nProducto >> " + nombre + "\nPrecio >> " + precio + "$"
                + "\nAlmacenamiento >> " + almacenamiento + "GB"
                + "\n------------------";
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        precio = precio - (precio * porcentaje / 100);
    }

    @Override
    public String Categoria() {
        return "\n--Categoria--" + "\nTecnologia";
    }
}

package S_Tienda;

class Audifonos extends Producto implements Descuento, Categoria {

    private String color;

    public Audifonos(String nombre, double precio, String color) {
        super(nombre, precio);
        this.color = color;
    }

    /*@Override
    public String toString() {
        return super.toString();
    }*/
    @Override
    public void aplicarDescuento(double porcentaje) {
        precio = precio - (precio * porcentaje / 100);
    }

    @Override
    String mostrarDetalles() {
        return this.Categoria() + "\nProducto >> " + nombre + "\nPrecio >> $" 
                + precio + "\nColor >> " + color + "\n------------------";
    }

    @Override
    public String Categoria() {
        return "\n--Categoria--" + "\nTecnologia";
    }
}

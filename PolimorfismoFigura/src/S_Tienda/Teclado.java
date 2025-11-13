package S_Tienda;

class Teclado extends Producto implements Descuento, Categoria {
    
    private String tipo;

    public Teclado(String nombre, double precio, String tipo) {
        super(nombre, precio);
        this.tipo = tipo;
    }

    @Override
    String mostrarDetalles() {
        return this.Categoria() + "\nProducto >> " + nombre + "\nPrecio >> $" + precio +
                "\nTipo >> " + tipo + "\n------------------";
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        precio = precio - (precio * porcentaje / 100);
    }

    /*@Override
    public String toString() {
        return super.toString();
    }*/

    @Override
    public String Categoria() {
        return "\n--Categoria--" + "\nTecnologia";
    }
}

package S_Tienda;

class Bicicleta extends Producto implements Descuento, Categoria {

    private String medida;
    
    public Bicicleta(String nombre, double precio, String medida) {
        super(nombre, precio);
        this.medida = medida;
    }
    /*@Override
    public String toString() {
        return super.toString();
    }*/
    @Override
    String mostrarDetalles() {
        return this.Categoria() + "\nProducto >> " + nombre + "\nPrecio >> $" + precio + 
                "\nMedida >> " + medida + this.Categoria() + "\n------------------";
    }

    @Override
    public void aplicarDescuento(double porcentaje) {
        precio = precio - (precio * porcentaje / 100);
    }

    @Override
    public String Categoria() {
        return "\n--Categoria--" + "\nMaquinaria";
    }
}

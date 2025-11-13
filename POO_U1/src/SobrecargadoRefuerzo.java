    
//Clase producto encapsulada 
class producto{
    
    private String nombre;
    private String categoria;
    private double precioVenta;
    
    public producto(String nombre,String categoria,double precioVenta){
        
        this.nombre = nombre;
        this.categoria = categoria;
        this.precioVenta = precioVenta;
        
    }
    //Getters

    public String getNombre(){
        return nombre;
    }
    
    public String getCategoria(){
        return categoria;
    }
    public double getPrecioVenta(){
        return precioVenta;
    }
    
    //Setters
    
    public void setNombre(String nombre){
        this.nombre = nombre;
    }
    
    public void setCategoria(String categoria){
        this.categoria = categoria;
    }
            
    public void setPrecioVenta(double precioVenta){
        this.precioVenta = precioVenta;
    }
    
    //Metodo descuento
    public double descuento (String codigo){
        double descuento = 0.0;
        
        //el metodo equalsIgnoreCase es para la comparacion de mayusculas y minusculas
        if (codigo.equalsIgnoreCase("PROMO10")) {
            descuento = precioVenta * 0.10;
        }       
        else if (codigo.equalsIgnoreCase("PROMO10")) {
            descuento = precioVenta * 0.20;
       }
        return precioVenta - descuento;
    }
    //Metodo toString
    
    @Override
    public String toString(){
        return "Nombre: " + nombre + "\nCategoria: " + categoria + "\nPrecio: $" + precioVenta;
    }
}
//Imprimir resultados
public class SobrecargadoRefuerzo {
    public static void main(String[] args) {
        
        producto vender = new producto("Polera", "Estilo Preppy", 1795.00);
        
        System.out.print(vender);
        
        System.out.println("\n\nPrecio con descuento aplicado(PROMO10) > $" + vender.descuento("PROMO10"));
        System.out.println("Precio con descunto aplicado(PROMO20) > $"+ vender.descuento("PROMO20"));
        
        
    }
    
}

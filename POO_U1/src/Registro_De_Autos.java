
//Clase encapsulada
class auto{
    
    private double precio;
    private String modelo;
    private double km;
    
    public auto(String modelo, double precio, double km){
        this.km = km;
        this.modelo = modelo;
        this.precio = precio;
    }
    //Getters
    
    public String getModelo(){
        return modelo;
    }
    
    public double getpPrecio(){
        return precio;
    }
    
    public double getKm(){
        return km;
    }
    //Setters
    
    public void setModelo(String modelo){
        this.modelo = modelo;
    }
    
    public void setPrecio(double precio){
        this.precio = precio;
    }
    
    public void setKm (double km){
        this.km = km;
    }
    
    //Metodo descuento
    public double descuento(char tipo){
        double descuento = 0.0;
        if(tipo == 'A' || tipo == 'a'){
            descuento = precio * 0.10;
        }
        else if(tipo == 'C' || tipo == 'c'){
        descuento = precio * 0.15;
    }
        return precio - descuento;
    }
    
    //Metodo toString
    
    @Override
    public String toString(){
        return "Modelo: " + modelo + "\nKilometraje: " + km + "Km" + "\nPrecio de venta: $" + precio;
    }
}
    //Imprimir resultados
    public class Registro_De_Autos {
        
        public static void main(String[] args) {
     
            auto autoVenta = new auto("Mercedes Benz - GLE Coupe", 1997000, 0 );
            
            System.out.print(autoVenta);
            
            System.out.println("\nPrecio con descuento aplicado (A)> $"+ autoVenta.descuento('A'));
            System.out.println("Precio con descuento aplicado (C)> $"+ autoVenta.descuento('C'));
            
    }
    }
    


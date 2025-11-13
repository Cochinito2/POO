class Telefono{//clase
    private String marca;
    private String modelo;
    private double precio;
    private int almacenamiento;
    //Constructor
    public Telefono(String marca, String modelo, double precio, int almacenamiento){
        this.marca = marca;
        this.modelo = modelo;
        this.precio = precio;
        this.almacenamiento = almacenamiento;
    }
    //getters
    public String getMarca(){
        return marca;
    }
    public String getModelo(){
        return modelo;
    }
    public double getPrecio(){
        return precio;
    }
    public int getAlmacenamiento(){
        return almacenamiento;
    }
    //Setters
    public void setMarca(String marca){
        this.marca = marca;
    }
    public void setModelo(String modelo){
        this.modelo = modelo;
    }
    public void setPrecio(double precio){
        this.precio = precio;
    }
    public void setAlmacenamiento(int almacenamiento){
        this.almacenamiento = almacenamiento;
    }
    
    public double getDescuento(char tipo){
        double descuento = 0.0;
        
        if(tipo == 'A' || tipo == 'a'){
            descuento = precio * 0.5;
        }
        else if(tipo == 'B' || tipo == 'b'){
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
        return "Marca:" + marca + "\nModelo: " + modelo + "\nPrecio: " + precio
                + "\nAlmacenamiento: " + almacenamiento + "GB";
    }
}
public class practicaExam2 {

    public static void main(String[] args) {
        Telefono tel = new Telefono("Samsung", "M35 5g", 5499.00, 128);
        
        System.out.println(tel);
        
        System.out.println("\nPrecio con descuento aplicado (A):" 
                + "$" + tel.getDescuento('A'));
        System.out.println("Precio con descuento aplicado (B):" + 
                "$" + tel.getDescuento('B'));
        System.out.println("Precio con descuento aplicado (C):" 
                + "$"+ tel.getDescuento('C'));
    }
}

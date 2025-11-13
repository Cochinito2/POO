
import java.util.Scanner;

public class Lapiz {
    private String cuerpo;
    private String grafito;
    private String madera;
    private String color;
    private static double costo = 15.20;
    
    public Lapiz(String cuerpo, String madera, String grafito, String color){
        this.cuerpo = cuerpo;
        this.grafito = grafito;
        this.color = color;
        this.madera = madera;
        
    }
    // Getters para los atributos
    public String getCuerpo(){
        return cuerpo;
    }
    public String getGrafito(){
        return grafito;
    }
    public String getMadera(){
        return madera;
    }
    public String getColor(){
        return color;
    }
    public double getCosto(){
        return costo;
    }
    //Muestra funcional
    public void mostrarDatos(){
        System.out.println("\n---Datos del lapiz---");
        System.out.println("Forma: " + cuerpo);
        System.out.println("Material del cuerpo del lapiz: " + madera);
        System.out.println("Material de la mina: " + grafito);
        System.out.println("Color: " + color);
        System.out.println("Costo del lapiz: $" + costo);
        System.out.println("--------------------------");
    }
    
    public static void main(String[] args) {
        Scanner scan = new Scanner (System.in);
       
        String cuerpo, material, mina, color;
        
        cuerpo = solicitarForma(scan);
        material = solicitarMaterial(scan);
        color = solicitarColor(scan);
        mina = solicitarMina(scan);
        
        Lapiz lapizJr = new Lapiz(cuerpo, material, mina, color);
        
        lapizJr.mostrarDatos();
        
        scan.close();
    }
        
    public static String solicitarForma(Scanner scan){
        System.out.print("Forma del lapiz--> ");
        return scan.next();
    }
    
    public static String solicitarMaterial(Scanner scan){
        System.out.print("Material del cuerpo --> ");
        return scan.next();
    }
    
    public static String solicitarMina(Scanner scan){
        System.out.print("Material de la mina --> ");
        return scan.next();
    }
    
    public static String solicitarColor(Scanner scan){
        System.out.print("Color del lapiz --> ");
        return scan.next();
    }
}

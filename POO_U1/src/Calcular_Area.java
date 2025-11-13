//Equipo 1 Rocha Sainez Lezrra Jahir
public class Calcular_Area {

    static Triangulo Trian;
    static Calcular_Area calcular;
    
    public static void main(String[] args) {
        Trian = new Triangulo();
        calcular = new Calcular_Area();
        
        Trian.setBase(18.5);
        Trian.setAltura(6);
        calcular.imprimir_area();
    }
    public void imprimir_area(){
        System.out.println("Impresion del area:" + Trian.calcularArea());
    }
}

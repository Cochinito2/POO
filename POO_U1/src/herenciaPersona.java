
class empleado extends Persona{
    private double salario;
    
    public empleado(String nombre, String domicilio, String telefono, double salario){
        super(nombre, domicilio, telefono);
        this.salario = salario; 
    }
    
    //getter de salario
    public double getSalario(){
        return salario;
    }
    //setter de salario
    public void setSalario(double salario){
        if(salario > 0){
          this.salario = salario;  
        }
        else{
            System.out.println("El valor no puede ser negativo");
        }
    }
    @Override
       public String toString(){
           return super.toString() + "\nSalario: $" + salario;
       }
}

public class herenciaPersona {
    public static void main(String[] args) {
        //Objeto persona 
        Persona person = new Persona("Rocha Lezrra", "Bosques de la pradera 212-A",
        "4779165208");
        System.out.println("Informacion Personal:");
        System.out.println(person.toString());
        
        System.out.println("\n==============================");
        //Objeto empleado
        empleado empleado1 = new empleado("Rocha Lezrra", 
                "Bosques de la pradera 212A", "4779165208", 20000.00);
        System.out.println("Informacion Del Empleado:");
        System.out.println(empleado1.toString());
        
        System.out.println("Salario Inicial de: "
                + empleado1.getNombre() + " $" + empleado1.getSalario());
        
        empleado1.setSalario(25000.00);
        System.out.println("Salario Nuevo de: " 
                + empleado1.getNombre() + " $" + empleado1.getSalario());
        
        empleado1.setSalario(-600);
    }
    
}

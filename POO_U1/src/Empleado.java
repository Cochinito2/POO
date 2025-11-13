import java.util.Scanner;

public class Empleado {
    
    private String Nombre;
    private String Puesto;
    private double Salario;
    private double SalarioNeto;
    private double Bono;
    private int años;
    private double impuesto;

    public Empleado(String Nombre, String Puesto, double Salario, int años) {
        this.Nombre = Nombre;
        this.Puesto = Puesto;
        this.Salario = Salario;
        this.años = años;
        this.impuesto = calcularimpuesto();
        this.Bono = calcularbono();
        this.SalarioNeto = calcularSalarioNeto();
    }
    
    public double calcularimpuesto() {
        return Salario * 0.10;
    }

    public double calcularbono() {
        if (años > 10) {
            return 5000;
        } else if (años >= 5) {
            return 3000;
        } else {
            return 1000;
        }
    }

    private double calcularSalarioNeto() {
        return Salario - impuesto + Bono;
    }
    
    public void MostrarDatos() {
        System.out.println("Nombre: " + Nombre);
        System.out.println("Puesto: " + Puesto);
        System.out.println("Salario Base: " + Salario);
        System.out.println("Salario Neto: " + SalarioNeto);
        System.out.println("Impuesto: " + impuesto);
        System.out.println("Bono: " + Bono);
        System.out.println("Años: " + años);
    }
}

class PruebaEmpleado {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        System.out.print("Ingrese el nombre del empleado: ");
        String Nombre = scanner.nextLine();

        System.out.print("Ingrese el puesto del empleado: ");
        String Puesto = scanner.nextLine();

        System.out.print("Ingrese el salario base del empleado: ");
        double Salario = scanner.nextDouble();

        System.out.print("Ingrese los años de experiencia del empleado: ");
        int años = scanner.nextInt();

        Empleado empleado1 = new Empleado(Nombre, Puesto, Salario, años);
        
        System.out.println("\nInformación del empleado:");
        empleado1.MostrarDatos();
        
        scanner.close();
    }
}
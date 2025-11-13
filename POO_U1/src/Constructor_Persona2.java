
import java.util.Scanner;
public class Constructor_Persona2 {

    public static void main(String[] args) {
         Scanner scan = new Scanner(System.in);
         int opcion = 0;
         Constructor_Persona persona1 = null, persona2 = null, persona3 = null;
         
         while(true){
             System.out.println("\n------------------");
             System.out.println("Menu de opciones:");
             System.out.println("------------------");
             System.out.println("\t1. Crea una persona con constructor vacio");
             System.out.println("\t2. Crea una persona con nombre, apellido y edad");
             System.out.println("\t3. Crea una persona con nombre, apellido, edad, correo y telefono");
             System.out.println("\t4. Mostrar la informacion creada");
             System.out.println("\t5. Salir");
             System.out.print("\nElige una opcion >> ");
             opcion = scan.nextInt();
         
        switch (opcion){
            
            case 1:
                persona1 = new Constructor_Persona();
                System.out.println("\t\nAVISO: > Persona creada con constructor vacio <");
                break;
                
            case 2:
                System.out.print("Ingrese nombre: ");
                String nombre = scan.next();
                System.out.print("Ingrese apellido: ");
                String apellido = scan.next();
                System.out.print("Ingrese edad: ");
                int edad = scan.nextInt();
                persona2 = new Constructor_Persona(nombre,apellido,edad);
                break;
                
            case 3:
                System.out.println("Ingrese nombre: ");
                nombre = scan.next();
                System.out.println("Ingrese apellido: ");
                apellido = scan.next();
                System.out.println("Ingrese edad: ");
                edad = scan.nextInt();
                System.out.println("Ingrese correo: ");
                String correo = scan.next();
                System.out.println("Ingresa telefono: ");
                String telefono = scan.next();
                persona3 = new Constructor_Persona(nombre,apellido,edad,correo,telefono);
                break;
                
            case 4:
                System.out.println("\nImpresion de informacion: ");
                if(persona1 != null)persona1.mostrarInfo();
                if(persona2 != null)persona2.mostrarInfo();
                if(persona3 != null)persona3.mostrarInfo();
                break;
                
            case 5:
                System.out.println("**Saliendo del programa**");
                scan.close();
                System.exit(0);
            default:
                System.out.println("\nOpcion no valida. Intente de nuevo por favor");
                
        }
        
    }
  }
}

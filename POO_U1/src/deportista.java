
import java.util.Scanner;

public class deportista {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        int opcion = 0;
        Deportista2 depo = new Deportista2();

        while (true) {
            System.out.println("\n------------------");
            System.out.println("Menu de opciones:");
            System.out.println("------------------");
            System.out.println("1. Crear un perfil deportista");
            System.out.println("2. Imprimir resultados");
            System.out.println("3. Salir");
            System.out.print("\nElige una opcion >> ");
            opcion = scan.nextInt();

            switch (opcion) {

                case 1:
                    System.out.println("Ingrese su curp: ");
                    String curp = scan.next();
                    System.out.println("Ingrese su nombre: ");
                    String nombre = scan.next();
                    System.out.println("Ingrese su apellido: ");
                    String apellido = scan.next();
                    System.out.println("Ingrese su edad: ");
                    short edad = scan.nextShort();
                    System.out.println("Ingrese su deporte: ");
                    String deporte = scan.next();
                    System.out.println("Ingrese su Alto Rendimiento: ");
                    boolean altoRendi = scan.nextBoolean();
                    depo = new Deportista2(curp, nombre, apellido, edad, deporte,
                            altoRendi);
                    break;
                case 2:
                    System.out.println("Impresion de informacion");
                    System.out.println(depo.toString());
                    break;
                case 3:
                    System.out.println("**Saliendo del programa**");
                    scan.close();
                    System.exit(0);
                default:
                    System.out.println("\nOpcion no valida, intente de nuevo");

            }
        }

    }

}

package Videojuego_H;

import Videojuego_H.Arquero;
import java.util.Scanner;

public class Clase_de_prueba {

    public static void main(String[] args) {
        Scanner scan = new Scanner(System.in);
        Personaje personaje = null;
        int cantidad = 20;
        int opcion = 0;

        System.out.println("====Bienvenido al editor de personajes====");
        System.out.println("\t--Crea tu personaje--");
        System.out.print("\nIngrese el nombre del personaje >> ");
        String nombre = scan.next();
        System.out.print("\nIngrese el nivel del personaje >> ");
        int nivel = scan.nextInt();
        System.out.print("\nIngrese los puntos de vida de su presonaje >> ");
        int puntosDeVida = scan.nextInt();
        System.out.print("\nIngrese la habilidad de su personaje >> ");
        String habilidades = scan.next();
        System.out.print("\nIngrese la arma o artefacto que tiene "
                + "su personaje >> ");
        String armaDefault = scan.next();

        while (true) {
            System.out.println("\n------------------");
            System.out.println("Menu de opciones:");
            System.out.println("------------------");
            System.out.println("**Seleccione el tipo de personaje a capturar**");
            System.out.println("1. Guerrero");
            System.out.println("2. Mago");
            System.out.println("3. Arquero");
            System.out.println("4. Imprimir el personaje capturado");
            System.out.println("5. Salir ");
            System.out.print("\nElige una opcion >> ");
            opcion = scan.nextInt();

            switch (opcion) {

                case 1:
                    System.out.print("Ingrese la fuerza del guerrero >> ");
                    int fuerza = scan.nextInt();
                    personaje = new Guerrero(nombre, nivel, puntosDeVida, fuerza,
                            habilidades, armaDefault);
                    break;
                case 2:
                    System.out.print("Ingrese el magna del mago >> ");
                    int mana = scan.nextInt();
                    personaje = new Mago(nombre, nivel, puntosDeVida, mana,
                            habilidades, armaDefault);
                    break;
                case 3:
                    System.out.print("Ingrese la presicion del arquero >> ");
                    int precision = scan.nextInt();
                    personaje = new Arquero(nombre, nivel, puntosDeVida, precision,
                            habilidades, armaDefault);
                case 4:
                    System.out.println("\n====Personajes capturados====");
                    System.out.println(personaje);
                    System.out.println("\t---Caulidades Del Personaje---");
                    personaje.Atacar();
                    personaje.RecibirDano(cantidad);
                    personaje.Habilidades();
                    if (personaje instanceof Mago){
                        ((Mago)personaje).LanzarHechizo();
                    }
                    break;
                case 5:
                    System.out.println("**Saliendo del programa**");
                    scan.close();
                    System.exit(0);
                default:
                    System.out.println("Opcion no valida, intente de nuevo por favor.");

            }
        }
    }
}
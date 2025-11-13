package Polimorfismo;

import javax.swing.JOptionPane;

public class Clase_Prueba {

    public static void main(String[] args) {
        int opcion;

        String[] opciones = {"Perro", "Gato", "Gallo", "Vaca", "Elefante", "Grillo",
            "Pollo", "Salir"};

        while (true) {
            opcion = JOptionPane.showOptionDialog(null, "**Seleccione un animal**",
                    "MENU DE OPCIONES", -1, 1, null, opciones, opciones[0]);

            switch (opcion) {

                case 0:
                    Perro perro = new Perro("El perro (Canis lupus familiaris) "
                            + "\nes un mamífero carnívoro que pertenece a la familia "
                            + "\nde los cánidos.", "Wow, wow", "\n*Son animales vertebrados"
                            + "\n*Tienen olfato muy fino");
                    JOptionPane.showMessageDialog(null, perro.toString(), "PERRO", 1);
                    break;
                case 1:
                    Gato gato = new Gato("'Miau, miau'", "Es el mamífero más grande de la tierra puede pesar "
                            + "\nhasta ocho toneladas y mide 3 metros de alto por 7 de largo.",
                            "Tienen una flexibilidad y agilidad impresionante. "
                            + "\npueden saltar desde más de 3 metros de altura. ");
                    JOptionPane.showMessageDialog(null, gato.toString(), "GATO", 1);
                    break;
                case 2:
                    Gallo gallo = new Gallo("'Kikiriki'", "El gallo es una especie doméstica perteneciente "
                            + "\na la familia Phasianidae. Este es un animal omnívoro",
                            "*Los gallos son corpulentos con barbillas violáceas. "
                            + "\n*Ojos rojos y pico fuerte y de mediana longitud. ");
                    JOptionPane.showMessageDialog(null, gallo.toString(), "GALLO", 1);
                    break;
                case 3:

                    Vaca vaca = new Vaca("'Muu, muu'", "La vaca es un animal mamífero "
                            + "\nporque mama leche de su madre.", "\n*Es un animal muy grande y pesado. "
                            + "\n*Tiene cuatro patas, un rabo y dos cuernos. ");
                    JOptionPane.showMessageDialog(null, vaca.toString(), "VACA", 1);
                    break;
                case 4:
                    Elefante elefan = new Elefante("'PRRW, PRRW'", "Es el mamífero más grande de la tierra puede pesar "
                            + "\nhasta ocho toneladas y mide 3 metros de alto por 7 de largo.",
                            "*\nEl elefante africano tiene tres dedos en la "
                            + "pata trasera y cinco en la parte delantera del pie. ");
                    JOptionPane.showMessageDialog(null, elefan.toString(), "ELEFANTE", 1);
                    break;
                case 5:
                    Grillo grillo = new Grillo("'CRI, CRI'", "Los grillos son insectos que se encuentran en el suelo, "
                            + "\nescondidos bajo plantas muertas o en plantas vivas.",
                            "\n*Los grillos tienen un cuerpo de tres partes. "
                            + "\n*Dos antenas y tres pares de patas articuladas.");
                    JOptionPane.showMessageDialog(null, grillo.toString(), "GRILLO", 1);
                    break;
                case 6:
                    Pollito pollo = new Pollito("'Pio, pio'", "El pollo es un ave gallinácea, "
                            + "\nmacho o hembra, de máximo 5 meses de vida.",
                            "\nLos gallos son corpulentos con barbillas violáceas, "
                            + "ojos rojos y pico fuerte y de mediana longitud. ");
                    JOptionPane.showMessageDialog(null, pollo.toString(), "POLLO", 1);
                    break;
                case 7:
                    JOptionPane.showMessageDialog(null, "**Saliendo del programa**", "Salir", -1);
                    System.exit(0);
                    break;
            }
        }
    }
}

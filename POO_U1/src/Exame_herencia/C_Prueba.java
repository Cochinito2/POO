package Exame_herencia;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class C_Prueba {

    public static void main(String[] args) {

        String especie, caracter, habitat, color;
        boolean venesoso, regeneracion;
        double longitud;

        ArrayList<Anfibio> lista = new ArrayList<>();
        String[] opciones = {"Ajolote", "Rana", "Mostrar Infomacion", "Salir"};
        int opcion, saltos;

        while (true) {
            opcion = JOptionPane.showOptionDialog(null, "**Elige alguna opcion que deseas editar**",
                    "MENU DE OPCIONES", -1, 1, null, opciones, opciones[0]);

            switch (opcion) {

                case 0:
                    especie = JOptionPane.showInputDialog("Ingrese su especie: ");
                    caracter = JOptionPane.showInputDialog("Ingrese su caracter: ");
                    habitat = JOptionPane.showInputDialog("Ingrese su habitat: ");
                    color = JOptionPane.showInputDialog("Ingrese su color distintivo: ");
                    regeneracion = JOptionPane.showInputDialog("¿Tiene capacidad de regeneracion? "
                            + "(Si/No)").equalsIgnoreCase("Si");
                    longitud = Double.parseDouble(JOptionPane.showInputDialog("Ingrese su longitud: "));
                    lista.add(new Ajolote(especie, caracter, habitat, color, regeneracion, longitud));
                    JOptionPane.showMessageDialog(null, "Ajolote agregado exitosamente.");
                    break;
                case 1:
                    especie = JOptionPane.showInputDialog("Ingrese su especie: ");
                    caracter = JOptionPane.showInputDialog("Ingrese su caracter: ");
                    habitat = JOptionPane.showInputDialog("Ingrese su habitat: ");
                    color = JOptionPane.showInputDialog("Ingrese su color distintivo: ");
                    venesoso = JOptionPane.showInputDialog("¿Tiene veneno la rana? (Si/No)").equalsIgnoreCase("Si");
                    saltos = Integer.parseInt(JOptionPane.showInputDialog("Ingresa los saltos que puede dar en un minuto:"));
                    lista.add(new Rana(especie, caracter, habitat, color, venesoso, saltos));
                    JOptionPane.showMessageDialog(null, "Rana agregado exitosamente.");
                    break;
                case 2:
                    if (lista.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "**No hay anfibios registrados.**", "ERROR", -1);
                    } else {
                        StringBuilder bull = new StringBuilder("===Anfibios Capturados===\n");
                        for (Anfibio anfibio : lista) {
                            bull.append(anfibio.toString()).append("\n------------------\n");
                        }
                        JOptionPane.showMessageDialog(null, bull.toString(),"LISTA IMPRESA", 1);
                    }
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "**Saliendo Del Programa.**", "SALIDA", -1);
                    System.exit(0);
                    break;
            }
        }
    }
}

package ExamenPolimorfismo;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class C_Prueba {

    public static void main(String[] args) {

        String opciones[] = {"Instalaciones", "Aula", "Auditorio", "Salir"};
        int opcion;
        String reserva;
        ArrayList<Instalacion> instalaciones = new ArrayList<>();

        Instalacion aula = new Aula("Aula 205", "Edificio C, Piso 2", 35, 28);
        Instalacion auditorio = new Auditorio("Salon de Actos", "Edificio Principal", 150, 120);
        Instalacion oficina = new Oficina("Despacho Rector", "Edificio A, Piso 3", 3, 2);
        Instalacion salaUsosMultiples = new salaDeUsosMultiples("Gimnasio Pequeno", "Anexo Deportivo", 40, "Madera");
        instalaciones.add(aula);
        instalaciones.add(auditorio);
        instalaciones.add(oficina);
        instalaciones.add(salaUsosMultiples);

        while (true) {
            opcion = JOptionPane.showOptionDialog(null, "Seleccione alguna opcion",
                    "MENU DE OPCIONES", -1, 1, null, opciones, opciones[0]);

            switch (opcion) {
                case 0:
                    StringBuilder sb = new StringBuilder("Información de las instalaciones:\n");
                    for (Instalacion instalacion : instalaciones) {
                        sb.append(instalacion.toString()).append("\n");
                        reserva = instalacion.estaDisponible() ? "Reservado..." : "Liberado...";
                        JOptionPane.showMessageDialog(null, "Instalacion: "
                                + instalacion.getNombre() + "\nEstadado:" + reserva);
                        instalacion.reservar();
                        instalacion.liberar();
                        sb.append("Estado despues de liberar/reservar: ").
                                append(instalacion.toString()).append("\n\n");
                    }
                    JOptionPane.showMessageDialog(null, sb.toString(), "Instalaciones completas", 1);
                    break;
                case 1:// Ejemplo de downcasting
                    if (aula instanceof Aula) {
                        Aula aulaEspe = (Aula) aula;
                        JOptionPane.showMessageDialog(null, "El aula '" + aulaEspe.getNombre()
                                + " tiene " + aulaEspe.NumeroPupitres() + " pupitres.",
                                "Detalle del Aula", 1);
                    }
                    break;
                case 2:// Ejemplo de downcasting
                    if (auditorio instanceof Auditorio) {
                        Auditorio auditorioEspe = (Auditorio) auditorio;
                        JOptionPane.showMessageDialog(null, "El auditorio "
                                + auditorioEspe.getNombre(), "Detalle del Auditorio", 1);
                    }
                    break;
                case 3:
                    JOptionPane.showMessageDialog(null, "Saliendo del programa",
                            "SALIDA", 0);
                    System.exit(0);
                    break;
            }
        }
    }
}
/* Array de tipo Instalacion para almacenar las referencias polimórficas
        Instalacion[] instalaciones = {aula, auditorio, oficina, salaUsosMultiples};
        Iterando sobre el array y llamando a métodos comunes
        System.out.println("Información de las instalaciones (a través de variables polimórficas):");
        JOptionPane.showInputDialog("Información de las instalaciones (a través de variables polimórficas):");
        for (Instalacion instalacion : instalaciones) {
            JOptionPane.showMessageDialog(null, instalacion,);
            System.out.println(instalacion);
            instalacion.reservar();
            instalacion.liberar();
            System.out.println();*/
// Ejemplo de downcasting (con precaución)
/*if (aula instanceof Aula) {
            Aula aulaEspecifica = (Aula) aula;
        JOptionPane.showInputDialog("El aula tiene " + aulaEspecifica.NumeroPupitres() + " pupitres.");

    }
}*/

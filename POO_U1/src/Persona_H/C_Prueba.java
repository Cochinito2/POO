package Persona_H;

import java.util.ArrayList;
import javax.swing.JOptionPane;

public class C_Prueba {

    public static void main(String[] args) {
        int opcion, edad, newEdad, numAlumno, numDocente;
        double promedio, newPromedio;
        String nombre, apellidoPaterno, apellidoMaterno, semestre, carrera,
                gradoAcademico, antiguedad, departamento, newAnti, newGrado,
                newDepa, newSemestre;
        String buscarName;
        ArrayList<Person_Base> usuario = new ArrayList<>();
        Person_Base persona = null;
        boolean encontrado = false;
        String[] opciones = {"Agregar Alumnos", "Agregar Docentes",
            "Actualizar Info. De Alumnos", "Actualizar Info. De Docentes",
            "Mostrar Informacion", "Salir"};

        while (true) {
            opcion = JOptionPane.showOptionDialog(null, "**Seleccione alguna opcion",
                    "MENU DE OPCIONES", -1, 1, null, opciones, opciones[0]);

            switch (opcion) {
                case 0:
                    numAlumno = Integer.parseInt(JOptionPane.showInputDialog("Ingrese "
                            + "el numero de alumnos que desea regresar: "));

                    for (int i = 0; i < numAlumno; i++) {
                        JOptionPane.showMessageDialog(null, "Ingresando Alumno: " + (i + 1),
                                "Docentes", 1);
                        nombre = JOptionPane.showInputDialog("Ingrese su nombre: ");
                        apellidoPaterno = JOptionPane.showInputDialog("Ingrese su apellido paterno: ");
                        apellidoMaterno = JOptionPane.showInputDialog("Ingrese su apellido materno: ");
                        edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese su edad: "));
                        promedio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese su promedio: "));
                        semestre = JOptionPane.showInputDialog("Ingrese el semestre en que cursa: ");
                        carrera = JOptionPane.showInputDialog("Ingrese su carrera cursada: ");
                        usuario.add(new Alumno(nombre, apellidoPaterno, apellidoMaterno, edad,
                                promedio, semestre, carrera));
                    }
                    break;
                case 1:
                    numDocente = Integer.parseInt(JOptionPane.showInputDialog("Ingrese "
                            + "el numero de docentes que desea regresar: "));

                    for (int i = 0; i < numDocente; i++) {
                        JOptionPane.showMessageDialog(null, "Ingresando Docente: " + (i + 1),
                                "Alumnos", 1);
                        nombre = JOptionPane.showInputDialog("Ingrese su nombre: ");
                        apellidoPaterno = JOptionPane.showInputDialog("Ingrese su apellido paterno: ");
                        apellidoMaterno = JOptionPane.showInputDialog("Ingrese su apellido materno: ");
                        edad = Integer.parseInt(JOptionPane.showInputDialog("Ingrese su edad: "));
                        gradoAcademico = JOptionPane.showInputDialog("Ingrese su grado academico: ");
                        antiguedad = JOptionPane.showInputDialog("Ingrese su antiguedad: ");
                        departamento = JOptionPane.showInputDialog("Ingrese su departamento: ");
                        usuario.add(new Docente(nombre, apellidoPaterno, apellidoMaterno,
                                edad, antiguedad, gradoAcademico, departamento));
                    }
                    break;
                case 2:
                    if (usuario.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No hay alumnos registrados.", "Error", -1);
                        break;
                    }
                    buscarName = JOptionPane.showInputDialog("Ingrese el nombre del usuario que desea modificar: ");
                    for (Person_Base per : usuario) {
                        if (per instanceof Alumno alumno && alumno.nombre.equalsIgnoreCase(buscarName)) {
                            newPromedio = Double.parseDouble(JOptionPane.showInputDialog("Ingrese su nuevo promedio: "));
                            alumno.actualizarPromedio(newPromedio);
                            newSemestre = JOptionPane.showInputDialog("Ingrese su nuevo semetre cursado: ");
                            alumno.actualizarSemestre(newSemestre);
                            JOptionPane.showMessageDialog(null, "**Informacion Actualizada Correctamente.**",
                                     "Actualizacion", 1);
                            encontrado = true;
                            break;
                        }
                    }
                    if (!encontrado) {
                        JOptionPane.showMessageDialog(null, "Docente no encontrado.", "ERROR", -1);
                    }
                case 3:
                    if (usuario.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No hay docentes registrados.", "Error", -1);
                        break;
                    }
                    buscarName = JOptionPane.showInputDialog("Ingrese el nombre del usuario que desea modificar: ");
                    for (Person_Base per : usuario) {
                        if (persona instanceof Docente docente && docente.nombre.equalsIgnoreCase(buscarName)) {
                            newAnti = JOptionPane.showInputDialog("Ingrese su nueva antiguedad: ");
                            docente.actualizarAnti(newAnti);
                            newGrado = JOptionPane.showInputDialog("Ingrese su nuevo grado: ");
                            docente.actulizarGrado(newGrado);
                            newDepa = JOptionPane.showInputDialog("Ingrese su nuevo departamento: ");
                            docente.actualizarDepa(newDepa);
                            JOptionPane.showMessageDialog(null, "**Informacion Actualizada Correctamente.**",
                                     "Actualizacion", 1);
                            encontrado = true;
                            break;
                        }
                    }
                    if (!encontrado) {
                        JOptionPane.showMessageDialog(null, "Docente no encontrado.", "ERROR", -1);
                    }
                case 4:
                    if (usuario.isEmpty()) {
                        JOptionPane.showMessageDialog(null, "No hay personas registradas",
                                "RESULTADOS", -1);
                    } else {
                        StringBuilder bull = new StringBuilder();
                        for (Person_Base per : usuario) {
                            bull.append(per.toString()).append("\n================");
                        }
                        JOptionPane.showMessageDialog(null, bull.toString(),
                                "Lista De Usuarios", 1);
                    }
                    break;
                case 5:
                    JOptionPane.showMessageDialog(null, "**Saliendo del programa**", "SALIDA", 0);
                    System.exit(0);
                    break;
            }
        }
    }
}

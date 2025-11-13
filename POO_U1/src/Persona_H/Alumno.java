package Persona_H;

class Alumno extends Person_Base {

    private double promedio;
    private String semestre;
    private String carrera;

    public Alumno(String nombre, String apellidoPaterno,
            String apellidoMaterno, int edad, double promedio,
            String semestre, String carrera) {
        super(nombre, apellidoPaterno, apellidoMaterno, edad);
        this.promedio = promedio;
        this.semestre = semestre;
        this.carrera = carrera;
    }

    public void actualizarPromedio(double newPromedio) {
        this.promedio = newPromedio;
    }

    public void actualizarSemestre(String newSemestre) {
        this.semestre = newSemestre;
    }

    @Override
    public String toString() {
        return super.toString() + "\nPromedio: " + promedio + "\nSemestre: " + semestre
                + "\nCarrera: " + carrera;
    }
}
package Persona_H;

class Docente extends Person_Base {

    private String gradoAcademico;
    private String antiguedad;
    private String departamento;

    public Docente(String nombre, String apellidoPaterno,
            String apellidoMaterno, int edad, String antiguedad,
            String gradoAcademico, String departamento) {
        super(nombre, apellidoPaterno, apellidoMaterno, edad);
        this.antiguedad = antiguedad;
        this.gradoAcademico = gradoAcademico;
        this.departamento = departamento;
    }
    
    public void actualizarAnti(String newAnti){
        this.antiguedad = newAnti;
    }
    
    public void actulizarGrado(String newGrado){
        this.gradoAcademico = newGrado;
    }
    
    public void actualizarDepa(String newDepa){
        this.departamento = newDepa;
    }

    @Override
    public String toString() {
        return super.toString() + "\nAntiguedad: " + antiguedad +
                " \nGrado Academico: " + gradoAcademico
                + "\nDepartamento: " + departamento;
    }
}
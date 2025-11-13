package ExamenPolimorfismo;

public class Auditorio extends Instalacion {

    private int numeroAsientos;

    public Auditorio(String nombre, String ubicacion, int capacidad, int numeroAsientos) {
        super(nombre, ubicacion, capacidad);
        this.numeroAsientos = numeroAsientos;
    }

    public int NumeroAsientos() {
        return numeroAsientos;
    }

    @Override
    public String toString() {
        return super.toString() + ", Número de Asientos: " + numeroAsientos;
    }
}
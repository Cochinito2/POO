package ExamenPolimorfismo;

class Oficina extends Instalacion {

    private int numeroEscritorios;

    public Oficina(String nombre, String ubicacion, int capacidad, int numeroEscritorios) {
        super(nombre, ubicacion, capacidad);
        this.numeroEscritorios = numeroEscritorios;
    }

    public int NumeroEscritorios() {
        return numeroEscritorios;
    }

    @Override
    public String toString() {
        return super.toString() + ", Número de Escritorios: " + numeroEscritorios;
    }
}

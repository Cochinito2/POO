package ExamenPolimorfismo;

class Aula extends Instalacion {

    private int numeroPupitres;

    public Aula(String nombre, String ubicacion, int capacidad, int numeroPupitres) {
        super(nombre, ubicacion, capacidad);
        this.numeroPupitres = numeroPupitres;
    }

    public int NumeroPupitres() {
        return numeroPupitres;
    }

    @Override
    public String toString() {
        return super.toString() + ", Número de Pupitres: " + numeroPupitres;
    }
}

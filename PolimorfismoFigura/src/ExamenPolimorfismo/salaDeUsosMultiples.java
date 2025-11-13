package ExamenPolimorfismo;

 class salaDeUsosMultiples extends Instalacion {

    private String tipoSuelo;

    public salaDeUsosMultiples(String nombre, String ubicacion, int capacidad, String tipoSuelo) {
        super(nombre, ubicacion, capacidad);
        this.tipoSuelo = tipoSuelo;
    }

    public String TipoSuelo() {
        return tipoSuelo;
    }

    @Override
    public String toString() {
        return super.toString() + ", Tipo de Suelo: " + tipoSuelo;
    }
}
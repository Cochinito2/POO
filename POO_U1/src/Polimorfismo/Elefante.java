package Polimorfismo;

class Elefante extends Animal {

    private String hablar;
    private String info;
    private String caracter;

    public Elefante() {
    }

    public Elefante(String hablar, String info, String caracter) {
        super.Animal(hablar);
        this.caracter = caracter;
        this.info = info;
    }

    @Override
    public String toString() {
        return "\nINFORMACION DEL ANIMAL: " + info
                + "\nCARACTERISTICAS: " + caracter + super.toString();
    }
}

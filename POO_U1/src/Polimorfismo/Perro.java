package Polimorfismo;

class Perro extends Animal {

    private String hablar;
    private String info;
    private String caracter;

    public Perro() {
    }

    public Perro(String info, String hablar, String caracter) {
        super.Animal(hablar);
        this.info = info;
        this.caracter = caracter;
    }

    @Override
    public String toString() {
        return "\nINFORMACION DEL ANIMAL: " + info
                + "\nCARACTERISTICAS: " + caracter + super.toString();
    }

}

package Polimorfismo;

class Vaca extends Animal {

    private String hablar;
    private String info ;
    private String caracter;

    public Vaca() {
    }

    public Vaca(String hablar, String info, String caracter) {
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

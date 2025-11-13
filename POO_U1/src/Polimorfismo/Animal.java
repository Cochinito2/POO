package Polimorfismo;

public abstract class Animal {

    private String hablar;

    public void Animal(String hablar) {
        this.hablar = hablar;
    }

    @Override
    public String toString() {
        return "\nSONIDO DEL ANIMAL: " + hablar;
    }
}

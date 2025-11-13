package ExamenPolimorfismo;

import javax.swing.JOptionPane;

abstract class Instalacion {
    protected String nombre;
    protected String ubicacion;
    protected int capacidad;
    protected boolean disponible;

    public Instalacion(String nombre, String ubicacion, int capacidad) {
        this.nombre = nombre;
        this.ubicacion = ubicacion;
        this.capacidad = capacidad;
        this.disponible = true;
    }

    public String getNombre() {
        return nombre;
    }

    public String getUbicacion() {
        return ubicacion;
    }

    public int getCapacidad() {
        return capacidad;
    }

    public boolean estaDisponible() {
        return disponible;
    }

    public void reservar() {
        if (disponible) {
            disponible = false;
            JOptionPane.showMessageDialog(null,"Instalación '" + nombre + "' reservada.","Reservar", 1);
        } else {
            JOptionPane.showMessageDialog(null,"La instalación '" + nombre + "' ya está reservada.",
                    "Reservar", 1);
        }
    }

    public void liberar() {
        if (!disponible) {
            disponible = true;
            JOptionPane.showMessageDialog(null, "Instalación '" + nombre + "' liberada.",
                    "Liberar", 1);
        } else {
            JOptionPane.showMessageDialog(null, "La instalación '" + nombre + 
                    "' ya está libre.", "Liberar", 1);
        }
    }

    @Override
    public String toString() {
        return "Nombre: " + nombre + ", Ubicación: " + ubicacion + ", Capacidad: "
                + capacidad + ", Disponible: " + disponible;
    }
}

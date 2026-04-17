package Ejercicio1;

public class Transporte {
    protected int capacidad;

    public Transporte(int capacidad) {
        this.capacidad = capacidad;
    }

    public void descripcion() {
        System.out.println("Vehículo con capacidad para " + capacidad + " personas.");
    }
}
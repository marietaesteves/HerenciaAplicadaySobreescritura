package Ejercicio1;

public class Empleado {
    protected String nombre;
    protected double salarioBase;

    public Empleado(String nombre, double salarioBase) {
        this.nombre = nombre;
        this.salarioBase = salarioBase;
    }

    public double calcularSalario() {
        return salarioBase;
    }

    public void mostrarDatos() {
        System.out.println("Empleado: " + nombre + " | Salario Total: Q" + calcularSalario());
    }
}
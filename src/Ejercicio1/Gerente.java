package Ejercicio1;

public class Gerente extends Empleado {
    private double bonoAdicional;

    public Gerente(String nombre, double salarioBase, double bonoAdicional) {
        super(nombre, salarioBase);
        this.bonoAdicional = bonoAdicional;
    }

    @Override
    public double calcularSalario() {
        // Sumamos el salario base que viene del padre + el bono del gerente
        return super.calcularSalario() + bonoAdicional;
    }
}

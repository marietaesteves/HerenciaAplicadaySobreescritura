package Ejercicio1;

public class Cuenta {
    protected double saldo;

    public Cuenta(double saldoInicial) {
        this.saldo = saldoInicial;
    }

    public void retirar(double monto) {
        if (monto <= saldo) {
            saldo -= monto;
            System.out.println("Retiro exitoso. Saldo restante: Q" + saldo);
        } else {
            System.out.println("Saldo insuficiente.");
        }
    }
    public void mostrarSaldo() {
        System.out.println("Saldo actual: Q" + saldo);
    }
}

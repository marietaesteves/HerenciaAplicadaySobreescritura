package Ejercicio1;

public class CuentaCorriente extends Cuenta {
    private double limiteSobregiro;

    public CuentaCorriente(double saldoInicial, double limiteSobregiro) {
        super(saldoInicial);
        this.limiteSobregiro = limiteSobregiro;
    }

    @Override
    public void retirar(double monto) {
        // La condición cambia: ahora es saldo + límite
        if (monto <= (saldo + limiteSobregiro)) {
            saldo -= monto;
            System.out.println("Retiro con sobregiro realizado.");
            System.out.println("Saldo resultante (puede ser negativo): Q" + saldo);
        } else {
            System.out.println("Error: El retiro excede el límite de sobregiro de Q" + limiteSobregiro);
        }
    }
}

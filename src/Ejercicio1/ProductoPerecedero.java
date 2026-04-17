package Ejercicio1;

import java.time.LocalDate; // Necesario para manejar fechas

public class ProductoPerecedero extends Producto {
    private LocalDate fechaVencimiento;

    public ProductoPerecedero(String nombre, double precio, LocalDate fechaVencimiento) {
        super(nombre, precio);
        this.fechaVencimiento = fechaVencimiento;
    }

    public boolean estaVencido() {
        // Compara la fecha de vencimiento con la fecha actual (hoy)
        return LocalDate.now().isAfter(fechaVencimiento);
    }

    @Override
    public void mostrarInfo() {
        super.mostrarInfo();
        System.out.println("Vence el: " + fechaVencimiento);
        if (estaVencido()) {
            System.out.println("ESTADO: ¡VENCIDO! (Retirar de estantería)");
        } else {
            System.out.println("ESTADO: Vigente");
        }
    }
}
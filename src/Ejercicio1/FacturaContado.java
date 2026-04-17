package Ejercicio1;

public class FacturaContado extends Factura {
	private double descuento;

	public FacturaContado(int numero, Cliente cliente, double total, double descuento) {
		super(numero, cliente, total);
		this.descuento = descuento;
	}

	@Override
    public double calcularTotal() {
        return total - descuento;
    }

    @Override
    public void mostrarFactura() {
        super.mostrarFactura();
        System.out.println("Descuento aplicado: Q" + descuento);
        System.out.println("TOTAL A PAGAR (Contado): Q" + calcularTotal());
    }
}
	
	



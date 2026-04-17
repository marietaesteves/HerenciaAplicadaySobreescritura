package Ejercicio1;

public class FacturaCredito extends Factura {
	private double recargo;
    private int cuotas;
    
	public FacturaCredito(int numero, Cliente cliente, double total, double recargo, int cuotas) {
		super(numero, cliente, total);
		this.recargo = recargo;
		this.cuotas = cuotas;
	}
	
	@Override
    public double calcularTotal() {
        return total + recargo;
    }

    @Override
    public void mostrarFactura() {
        super.mostrarFactura();
        System.out.println("Recargo por crédito: Q" + recargo);
        System.out.println("Cuotas: " + cuotas + " de Q" + (calcularTotal() / cuotas));
        System.out.println("TOTAL A PAGAR (Crédito): Q" + calcularTotal());
    }
}

	
    
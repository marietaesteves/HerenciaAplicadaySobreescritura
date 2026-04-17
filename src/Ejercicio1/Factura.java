package Ejercicio1;

public class Factura {
	protected int numero;
    protected Cliente cliente;
    protected double total;
    
    
	public Factura(int numero, Cliente cliente, double total) {
		super();
		this.numero = numero;
		this.cliente = cliente;
		setTotal(total);
	}
	public void setTotal(double total) {
        if (total < 0) {
            System.out.println("Error: El total no puede ser negativo. Se asignará 0.");
            this.total = 0;
        } else {
            this.total = total;
        }
    }
	public double calcularTotal() {
        return this.total;
    }

    public void mostrarFactura() {
        System.out.println("Factura No: " + numero + " | Cliente: " + cliente.getNombre() + " (NIT: " + cliente.getNit() + ")");
        System.out.println("Total Base: Q" + total);
    }
}
    



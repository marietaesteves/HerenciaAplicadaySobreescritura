package Ejercicio1;

public class Rectangulo extends Figura {
	private double base;
	private double altura;
	
	public Rectangulo(double base, double altura) {
		this.base = base;
		this.altura = altura;
	}

	public double CalcularArea() {
		return base*altura;
	}
	
	

}

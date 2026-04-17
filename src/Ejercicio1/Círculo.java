package Ejercicio1;

public class Círculo extends Figura{
	private double radio;

	public Círculo(double radio) {
		super();
		this.setRadio(radio);
	}

	@Override
	public double CalcularArea() {
		// TODO Auto-generated method stub
		return super.CalcularArea();
	}

	public double getRadio() {
		return radio;
	}

	public void setRadio(double radio) {
		this.radio = radio;
	}
	
	

}

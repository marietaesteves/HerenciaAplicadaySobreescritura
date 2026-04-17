package Ejercicio1;

public class Bus extends Transporte {
    private String ruta;

    public Bus(int capacidad, String ruta) {
        super(capacidad); // Enviamos la capacidad al constructor de Transporte
        this.ruta = ruta;
    }

    @Override
    public void descripcion() {
        // Usamos super para no repetir el texto de la capacidad
        super.descripcion(); 
        System.out.println("Ruta asignada: " + ruta);
    }
}
package Ejercicio1;

public class Docente extends Persona {
    private String especialidad;

    public Docente(String nombre, int edad, String especialidad) {
        super(nombre, edad); // Llama al constructor de Persona
        this.especialidad = especialidad;
    }

    @Override
    public void mostrar() {
        super.mostrar(); // Reutiliza el print de nombre y edad
        System.out.println("Especialidad: " + especialidad);
    }
}
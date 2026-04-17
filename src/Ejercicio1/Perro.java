 package Ejercicio1;

 class Perro extends Animal {

	    public Perro(String nombre) {
	        super(nombre); // <--- ESTO es lo que falta. Llama al constructor de Animal.
	    }

	    @Override
	    public void hacerSonido() {
	        System.out.println(nombre + " dice: ¡Guau! ¡Guau!");
	    }
	}

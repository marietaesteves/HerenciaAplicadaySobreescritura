package Ejercicio1;

import java.time.LocalDate;

public class Main {
    public static void main(String[] args) {
    	
    	//EJERCICIO1
        // Creamos un objeto de tipo Docente
        Docente catedratico = new Docente("Carlos Ruiz", 45, "Programación Java");
        
        // Creamos un objeto de tipo Estudiante
        Estudiante alumno = new Estudiante("Ana García", 20, "2024-00123");

        System.out.println("--- Información del Docente ---");
        catedratico.mostrar(); // Llama al método sobrescrito en Docente

        System.out.println("\n--- Información del Estudiante ---");
        alumno.mostrar(); // Llama al método sobrescrito en Estudiante
        
      //EJERCICIO2
        System.out.println("\n--- Prueba de Cuenta Corriente ---");
     // Iniciamos con Q100 y un límite de sobregiro de Q500
        CuentaCorriente miCuenta = new CuentaCorriente(100, 500);

        miCuenta.retirar(400); // Esto debería dejar el saldo en -300
        miCuenta.retirar(300); // Esto debería fallar porque excedería los -500
    
   
        //EJERCICIO3
        System.out.println("\n--- Prueba de Productos ---");

        // Un producto que vence en el año 2030 (Vigente)
        ProductoPerecedero leche = new ProductoPerecedero("Leche", 15.50, LocalDate.of(2030, 1, 1));

        // Un producto que venció el año pasado
        ProductoPerecedero pan = new ProductoPerecedero("Pan Integral", 12.00, LocalDate.of(2023, 5, 20));

        leche.mostrarInfo();
        System.out.println("---------------------------");
        pan.mostrarInfo();
   
      //EJERCICIO4
        System.out.println("\n--- Prueba de Transporte ---");

      // Creamos un bus para 45 pasajeros que va hacia Antigua Guatemala
        Bus busExtraurbano = new Bus(45, "Ciudad de Guatemala - Antigua");

        busExtraurbano.descripcion();
      //EJERCICIO5
        System.out.println("\n--- Nómina de Empleados ---");

     // Empleado estándar
        Empleado e1 = new Empleado("Juan Pérez", 5000.00);
        e1.mostrarDatos();

     // Gerente con bono de Q2000
        Gerente g1 = new Gerente("Marta Gómez", 8000.00, 2000.00);
        g1.mostrarDatos();
  
    }
     
    
}


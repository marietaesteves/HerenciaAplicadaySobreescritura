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
        
        
      //EJERCICIO 6:
        System.out.println("\n--- Sonidos de Animales ---");
        
        Animal miAnimal = new Animal("Animal Genérico");
        Perro miPerro = new Perro("Firulais");

        miAnimal.hacerSonido(); // Ejecuta el método original
        miPerro.hacerSonido();  // Ejecuta el método sobrescrito (@Override)
        
      //EJERCICIO 7: 
        System.out.println("\n--- Información de Vehículos ---");

        Vehiculo genérico = new Vehiculo("Toyota", 120);
        Moto miMoto = new Moto("Honda", 180, 600);

        genérico.mostrarInfo();
        System.out.println("---------------------------");
        miMoto.mostrarInfo();
        
     // EJERCICIO 8: 
        System.out.println("\n--- Cálculo de Áreas ---");

        Figura miRectangulo = new Rectangulo(5, 10);
        Figura miCirculo = new Círculo(3);

        System.out.println("Área del Rectángulo (5x10): " + miRectangulo.calcularArea());
        System.out.printf("Área del Círculo (r=3): %.2f\n", miCirculo.calcularArea());
       
     // EJERCICIO 9:
        System.out.println("\n--- Información de Libros ---");

        Libro libroFisico = new Libro("Cien años de soledad", "Gabriel García Márquez");
        LibroDigital libroEbook = new LibroDigital("Java para Principiantes", "Deitel & Deitel", 15.5);

        libroFisico.mostrarInfo();
        System.out.println("---------------------------");
        libroEbook.mostrarInfo();
        
     // EJERCICIO 10: Sistema de Facturación
        System.out.println("\n--- Sistema de Facturación ---");

        Cliente c1 = new Cliente("Juan Pérez", "1234567-K");

        // Caso 1: Factura al Contado con descuento de Q50
        FacturaContado fContado = new FacturaContado(101, c1, 500, 50);
        fContado.mostrarFactura();

        System.out.println("---------------------------");

        // Caso 2: Factura al Crédito con recargo de Q100 en 3 cuotas
        FacturaCredito fCredito = new FacturaCredito(102, c1, 1000, 100, 3);
        fCredito.mostrarFactura();

        System.out.println("---------------------------");

        // Caso 3: Validación de total negativo
		Factura facturaError = new Factura(103, c1, -100);
      
  
    }
    
    //METODOS SOBREESCRITOS
    
  //Ejercicio 1: mostrar() (en Docente y Estudiante)

  //Ejercicio 3: mostrarInfo() (en ProductoPerecedero)

  //Ejercicio 5: mostrarDatos() (en Gerente)

  //Ejercicio 6: hacerSonido() (en Perro)

  //Ejercicio 7: mostrarInfo() (en Moto)

  //Ejercicio 8: calcularArea() (en Rectangulo y Círculo)

  //Ejercicio 9: mostrarInfo() (en LibroDigital)

  //Ejercicio 10: calcularTotal() y mostrarFactura() (en FacturaContado y FacturaCredito)
    
    
    //COMO SE UTILIZO HERENCIA
    //Definí moldes generales: Creé clases base (padres) como Animal, Vehiculo o Figura para agrupar los atributos y comportamientos que todos sus hijos tienen en común.

    //Conecté las clases con extends: Usé esta palabra clave para que mis subclases (hijos) heredaran automáticamente todo lo del padre, evitando tener que escribir el mismo código varias veces.

    //Pasé datos hacia arriba con super: En los constructores de mis clases hijas, usé super() para mandarle los datos necesarios al padre y asegurar que el objeto se cree correctamente desde su base.

    //Personalicé con @Override: Aunque heredé los métodos, los sobrescribí en las clases hijas para que cada una haga algo específico (como que el perro ladre o el rectángulo use su propia fórmula de área), pero manteniendo el mismo nombre del método.

    //Usé protected en los atributos de los padres para que mis clases hijas puedan usarlos directamente, pero sin dejarlos totalmente públicos para el resto del programa.
     
    
}



package PracticaEjercicios;

public class Main {

	    public static void main(String[] args) {

	        System.out.println("===== EJERCICIO 1: Animal y Perro =====");
	        Animal animal = new Perro();
	        animal.hacerSonido();

	        System.out.println("\n===== EJERCICIO 2: Figura y Rectangulo =====");
	        Figura figura = new Rectangulo(5, 3);
	        System.out.println("Area del rectangulo: " + figura.area());

	        System.out.println("\n===== EJERCICIO 3: Empleado y Vendedor =====");
	        Empleado empleado = new Vendedor("Carlos", 250.50);
	        empleado.resumen();

	        System.out.println("\n===== EJERCICIO 4: Cuenta y CuentaAhorro =====");
	        Cuenta cuenta = new CuentaAhorro(1000);
	        cuenta.depositar(500);

	        System.out.println("\n===== EJERCICIO 5: Transporte y Avion =====");
	        Transporte transporte = new Avion();
	        transporte.moverse();

	        System.out.println("\n===== EJERCICIO 6: Persona y Estudiante =====");
	        Persona persona = new Estudiante("Yuliana", "2026-001", "Ingenieria en Sistemas");
	        persona.presentarse();

	        System.out.println("\n===== EJERCICIO 7: Vehiculo y Motocicleta =====");
	        Vehiculo vehiculo = new Motocicleta();
	        vehiculo.encender();

	        System.out.println("\n===== EJERCICIO 8: Producto y ProductoDigital =====");
	        Producto producto = new ProductoDigital("Curso de Java", 150);
	        producto.mostrarDescripcion();

	        System.out.println("\n===== EJERCICIO 9: Instrumento y Guitarra =====");
	        Instrumento instrumento = new Guitarra();
	        instrumento.tocar();

	        System.out.println("\n===== EJERCICIO 10: Trabajador y TrabajadorPorHora =====");
	        Trabajador trabajador = new TrabajadorPorHora(40, 25);
	        System.out.println("Pago del trabajador: Q" + trabajador.calcularPago());

	    }
	}

	/*
	==================== EXPLICACION ====================

	Herencia:
	Se utilizo "extends" para que una clase hija herede atributos y metodos
	de una clase padre. Ejemplo: Perro hereda de Animal.

	Sobreescritura:
	Se utilizo @Override para modificar el comportamiento de metodos heredados.
	Ejemplo: hacerSonido() en Perro, area() en Rectangulo, resumen() en Vendedor, etc.

	Polimorfismo:
	En todos los casos se utilizo una referencia del tipo base apuntando a un objeto
	de la clase hija. Ejemplo:
	Animal animal = new Perro();

	Esto permite que se ejecute el metodo sobrescrito de la clase hija.

	Casos de prueba:
	- Se prueba cada clase hija usando la referencia del padre.
	- Se imprimen resultados en consola para verificar el funcionamiento.
	- Se incluyen valores reales como base=5, altura=3, horas=40, etc.

	====================================================
	*/
package clubCazadoresLaPerdiz;

import java.util.ArrayList;
import java.util.Scanner;

public class Main {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		
		Scanner sc = new Scanner(System.in);
		
		ArrayList<Socio> socios = new ArrayList<>();
		ArrayList<Cazador> cazadores = new ArrayList<>();
		ArrayList<Caceria> cacerias = new ArrayList<>();
		
		int opcion;
		
		do {
			System.out.println("\n-----Gestor Club Cazadores La Perdiz-----");
			System.out.println("1. Dar de alta un socio.");
			System.out.println("2. Listar todos los socios.");
			System.out.println("3. Marcar cuota como pagada.");
			System.out.println("4. Buscar por número de socio.");
			System.out.println("5. Buscar socio por nombre.");
			System.out.println("6. Listar socios cuota impagada.");
			System.out.println("7. crear caceria.");
			System.out.println("8. Añadir cazor a caceria.");
			System.out.println("9. Rqanking de cazadores.");
			System.out.println("10. Salir");
			System.out.println("Elige una opción");
			opcion = sc.nextInt();
			sc.nextLine();
			
			switch(opcion) {
				case 1:
					darAltaSocio(sc, socios);
					break;
					
				case 2:
					listarSocios(socios);
					break;
					
				case 3:
					marcarCuotaPagada(sc, socios);
					break;
					
				case 4:
					buscarSocioPorNumero(sc, socios);
					break;
					
				case 5:
					buscarSocioPorNombre(sc, socios);
					break;
					
				case 6:
					listarMorosos(socios);
					break;
					
				case 7:
					System.out.println("Saliendo del programa...");
					break;
					
				case 8:
					System.out.println("Opción no válida.");
				}
		} while (opcion != 7);
		
		sc.close();
	}

	
	//Metodo para dar de alta a un socio
	public static void darAltaSocio(Scanner sc, ArrayList<Socio> socios) {
		System.out.println("Nombre: ");
		String nombre = sc.nextLine();
		
		System.out.println("DNI: ");
		String dni = sc.nextLine();
		
		System.out.println("Número de socio: ");
		int numeroSocio = sc.nextInt();
		sc.nextLine();
		
		boolean repetido = false;
		
		for(Socio s : socios) {
			if(s.getNumeroSocio() == numeroSocio) {
				System.out.println("Ya existe un socio con ese número.");
				repetido = true;
			}
		}
		
		if(!repetido) {
			System.out.println("Fecha de alta (dd/mm/aaaa): ");
			String fechaAlta = sc.nextLine();
			Socio nuevoSocio = new Socio(nombre, dni, numeroSocio, fechaAlta);
			socios.add(nuevoSocio);
			System.out.println("Socio dado de alta correctamente.");
		}
	}
	
	//Metodo para listar a los socios
	public static void listarSocios(ArrayList<Socio> socios) {
		if(socios.isEmpty()) {
			System.out.println("No hay socios registrados todavía.");
		}
		
		System.out.println("\n--- Lista de socios ---");
		for(Socio s : socios) {
			System.out.println(s);
		}
	}
	
	//Metodo para marcar cuota pagada
	public static void marcarCuotaPagada(Scanner sc, ArrayList<Socio> socios) {
		System.out.println("Introduce el número de socio: ");
		int numeroSocio = sc.nextInt();
		sc.nextLine();
		
		boolean encontrado = false;
		for(Socio s : socios) {
			if(s.getNumeroSocio() == numeroSocio) {
				s.setCuotaPagada(true);
				System.out.println("Cuota marcada como pagada para: "+ s.getNombre());
				encontrado = true;
			}
		}
		if(!encontrado) {
			System.out.println("No se ha encontrado nigún socio con ese número.");
		}
	}
		
		
		//Metodo para buscar socios por numero de socio
		public static void buscarSocioPorNumero(Scanner sc, ArrayList<Socio> socios) {
			System.out.println("Introduce el número de soicio a buscar: ");
			int numeroSocio = sc.nextInt();
			sc.nextLine();
			
			boolean encontrado = false;
			
			for(Socio s : socios) {
				if(s.getNumeroSocio() == numeroSocio) {
					System.out.println(s);
					encontrado = true;
				}
			}
			
			if(!encontrado) {
				System.out.println("No existe ningún socio con ese número.");
			}
	}
		
		
		//Metodo buscar socios por nombre
		public static void buscarSocioPorNombre(Scanner sc, ArrayList<Socio> socios) {
			System.out.println("Introduce el nombre a buscar: ");
			
			String nombreBuscado = sc.nextLine();
			
			boolean encontrado = false;
			
			for(Socio s : socios) {
				if(s.getNombre().equalsIgnoreCase(nombreBuscado)) {
					System.out.println(s);
					encontrado = true;
				}
			}
			
			if(!encontrado) {
				System.out.println("No existe nigún socio con ese nombre.");
			}
		}
		
		
		//Metodo listar morosos
		public static void listarMorosos(ArrayList<Socio> socios) {
			boolean hayMorosos = false;
			System.out.println("\n--- Socios con cuota pendiente ---");
			
			for(Socio s : socios) {
				if(!s.isCuotaPagada()) {
					System.out.println(s);
					hayMorosos = true;
				}
			}
			
			if(!hayMorosos) {
				System.out.println("No hay socios con cuota impagada. ¡Todos al día!");
			}
		}
			
		//Metodo alta cazador
		public static void altaCazador(Scanner sc, ArrayList<Cazador> cazadores) {
			System.out.println("Nombre: ");
			String nombre = sc.nextLine();
			System.out.println("DNI: ");
			String dni = sc.nextLine();
			System.out.println("Número de socio: ");
			int numeroSocio = sc.nextInt();
			sc.nextLine();
			System.out.println("Fecha de Alta (dd/mm/aaaa: ");
			String fechaAlta = sc.nextLine();
			System.out.println("Tipo de licencia: ");
			String licencia = sc.nextLine();
			
			cazadores.add(new Cazador(nombre, dni, numeroSocio, false, fechaAlta, licencia, numeroSocio));
			System.out.println("Cazador dado de alta.");
			
		}	
			//Metodo crear caceria
			public static void crearCaceria(Scanner sc, ArrayList<Caceria> cacerias) {
				System.out.println("Fecha: ");
				String fecha = sc.nextLine();
				System.out.println("Lugar: ");
				String lugar = sc.nextLine();
				System.out.println("Tipo (jabalí, perdiz, conejo, tordo, torcaz): ");
				String tipo = sc.nextLine();
				
				cacerias.add(new Caceria(fecha, lugar, tipo));
				System.out.println("Caceria creada.");
		}
			
		//Metodo para hacer el ranking de los cazadores
		public static void rankingCazadores(ArrayList<Cazador> cazadores) {
			ArrayList<Cazador> copia = new ArrayList<>(cazadores);
			copia.sort((a, b)-> b.getPiezasCobradas() - a.getPiezasCobradas());
			
			System.out.println("\n--- Ranking de cazadores ---");
			int posicion = 1;
			for(Cazador c: copia) {
				System.out.println(posicion + ". " + c.getNombre() + " - " + c.getPiezasCobradas() + " piezas");
				posicion ++;
			}
		}
		
		//Metodo para apuntar a un cazador a una caceria
		public static void anadirCazadorACaceria(Scanner sc, ArrayList<Cazador> cazadores, ArrayList<Caceria> cacerias) {
			
			//Mostrar las cacerias que hay, ppara que el cazador elija
			System.out.println("Cacerias disponiblees: ");
			for(int i = 0; i<cacerias.size(); i++) {
				System.out.println(i + ". " + cacerias.get(i));
			}
			
			System.out.println("Elige el numero de caceria: ");
			int indiceCaceria = sc.nextInt();
			sc.nextLine();
			
			Caceria caceriaElegida = cacerias.get(indiceCaceria);
			
			//pedir el numero de socio del cazador
			System.out.println("Número de socio del cazador a apuntar: ");
			int numeroSocio = sc.nextInt();
			sc.nextLine();
			
		
			//Buscar el cazador en la lista
			boolean encontrado = false;
			
			for(Cazador c : cazadores) {
				if(c.getNumeroSocio()== numeroSocio) {
					caceriaElegida.anadirParticipante(c);
					System.out.println("Cazador apuntado correctamente.");
					encontrado = true;
				}
			}
			
			if(!encontrado) {
				System.out.println("No se ha encontrado ese cazador.");
			}
		}
			
		//Metodo para registrar las piezas cobradas
		public static void registrarPieza(Scanner sc, ArrayList<Cazador> cazadores, ArrayList<Caceria> cacerias) {
			System.out.println("Cacerias disponibles: ");
			for(int i = 0; i<cacerias.size(); i++) {
				System.out.println(i + ". " + cacerias.get(i));
			}
			System.out.println("Elige el número de cacería: ");
			int indiceCaceria = sc.nextInt();
			sc.nextLine();
		
			Caceria caceriaElegida = cacerias.get(indiceCaceria);
			
			System.out.println("Número de socio del cazador que cobró la pieza: ");
			int numeroSocio = sc.nextInt();
			sc.nextLine();
			
			boolean encontrado = false;
			
			for(Cazador c : cazadores) {
				if(c.getNumeroSocio() == numeroSocio) {
					
					System.out.println("Especie: ");
					String especie = sc.nextLine();
					
					System.out.println("Peso (Kg): ");
					double peso = sc.nextDouble();
					sc.nextLine();
					
					Pieza nuevaPieza = new Pieza(especie, peso, c);
					caceriaElegida.registrarPieza(nuevaPieza);
					
					System.out.println("Pieza registrada correctamente.");
					encontrado = true;
					}
			}
			
			if(!encontrado) {
				System.out.println("No se ha encontrado ese cazador.");
			}
		}
}




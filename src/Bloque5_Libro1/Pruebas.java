package Bloque5_Libro1;

public class Pruebas {

	public static void main(String[] args) {
		
		//FUNCIONAMIENTO DEL IF ELSE
		int nota = 6;
		
		if (nota<5) System.out.println("Suspenso");
			else if (nota<7) System.out.println("Aprobado");
				else if (nota<9) System.out.println("Notable");
					else System.out.println("Sobresaliente");
		
		//SWITCH CON FLECHAS
		int diaSemana = 4;
		
		switch(diaSemana) {
		
			case 1-> System.out.println("Lunes");
			case 2-> System.out.println("Martes");
			case 3-> System.out.println("Miercoles");
			case 4-> System.out.println("Jueves");
			case 5-> System.out.println("Viernes");
			case 6-> System.out.println("sabado");
			case 7-> System.out.println("Domingo");
			
			default -> System.out.println("Ese dia de la semana no EXISTE !!!!");
			
		}
			
		//OPERADOR TERNARIO
		boolean carnet = false;
		System.out.println(carnet ? "Tienes Carnet" : "No tienes Carnet");
		
		
		
		
	}
}

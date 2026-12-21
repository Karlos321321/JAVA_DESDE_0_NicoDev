package Bloque4_Libro1;
import java.util.Scanner;

public class ConversorDivisas {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Dime una cantidad en Euros ");
		double euros = sc.nextDouble();
		
		System.out.println("Cual es el tipo de cambio de Euros a Dolares ?");
		double cambioDolares = sc.nextDouble();
		
		double TotalDolares = euros*cambioDolares;
		
		System.out.printf("%nEuros a convertir: %-4.2f€%nTipo de cambio: %7.2f%n" , euros , cambioDolares);
		
		System.out.printf("%n%.2f€ equivalen a %.2f$%n" ,euros,TotalDolares);
		
		sc.close();
		
	
	}
}

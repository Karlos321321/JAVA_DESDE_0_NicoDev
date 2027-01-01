package Bloque5_Libro1;
import java.util.Scanner;

public class MayorDeEdad {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Que edad tienes ?? ");
		int edad = sc.nextInt();
		
		if (edad>17) System.out.println("Eres mayor de edad !!!!");
		else System.out.println("Eres menor de edad !!!!");

		sc.close();
	}
}

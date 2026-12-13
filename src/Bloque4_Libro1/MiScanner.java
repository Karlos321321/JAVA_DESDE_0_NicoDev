package Bloque4_Libro1;
import java.util.Scanner;

public class MiScanner {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner entrada = new Scanner(System.in);
		
		System.out.print("Cuantos años tienes ?");
		int edad = entrada.nextInt();
		
		System.out.println("Tienes " + edad + " años");

		entrada.close();

	}
}

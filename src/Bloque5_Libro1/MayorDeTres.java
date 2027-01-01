package Bloque5_Libro1;
import java.util.Scanner;

public class MayorDeTres {

	public static void main(String[] args) {
			
			Scanner sc = new Scanner(System.in);
			
			System.out.println("Introduce un numero ...");
			int a = sc.nextInt();
			
			System.out.println("Introduce un segundo numero ...");
			int b = sc.nextInt();
			
			System.out.println("Introduce un tercer numero ...");
			int c = sc.nextInt();
			
			System.out.println("\nPrimer numero: " + a);
			System.out.println("Segundo numero: " + b);
			System.out.println("Tercer numero: " + c + "\n");
			
			
			int mayor = 0;
			
			if (b>=a && b>=c) mayor = b;
				else if (c>=a && c>=b) mayor = c;
					else mayor = a;
				
					
			System.out.println("El nunero mayor de los tres es --> " + mayor);
			
			sc.close();
			

	}
}

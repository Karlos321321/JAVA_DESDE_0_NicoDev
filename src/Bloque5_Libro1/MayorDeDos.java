package Bloque5_Libro1;

import java.util.Scanner;

public class MayorDeDos {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Introduce un numero ...");
		int a = sc.nextInt();
		
		System.out.println("Introduce un segundo numero ...");
		int b = sc.nextInt();
		
		System.out.println("Primer numero: " + a);
		System.out.println("Segundo numero: " + b + "\n");
		
		
		if (a>b) System.out.println(a + " es mayor que " + b);
			else if (a<b) System.out.println(b + " es mayor que " + a);
				else System.out.println(a + " y " + b + " son iguales");
		
		sc.close();
		
	}
}

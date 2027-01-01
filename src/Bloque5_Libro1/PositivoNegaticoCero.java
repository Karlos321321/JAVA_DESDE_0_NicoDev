package Bloque5_Libro1;

import java.util.Scanner;

public class PositivoNegaticoCero {

	public static void main(String[] args) {
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Introduce un numero ... ");
		int numero = sc.nextInt();
		
		if (numero<0) System.out.println(numero + " es numero negativo !!!");
		else if (numero==0) System.out.println(numero + " es el numero CERO !!!");
		else System.out.println(numero + " es un numero Positivo !!!");
		
		sc.close();

	}
}

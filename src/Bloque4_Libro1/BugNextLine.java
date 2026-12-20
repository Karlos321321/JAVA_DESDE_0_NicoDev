package Bloque4_Libro1;
import java.util.Scanner;

public class BugNextLine {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		Scanner sc = new Scanner(System.in);
		
		System.out.println("Que edad tienes ? ");
		int edad = sc.nextInt();
		
		sc.nextLine();
		
		System.out.println("Como te llamas? ");
		String nombre = sc.nextLine();
		
		System.out.println("Hola " + nombre + ", tienes " + edad + "años");
		
		sc.close();	

	}
}  

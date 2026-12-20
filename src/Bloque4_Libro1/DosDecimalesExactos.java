package Bloque4_Libro1;
import java.util.Scanner;

public class DosDecimalesExactos {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		 Scanner sc = new Scanner(System.in);
		 
		 System.out.println("Precio del Producto --> ");
		 double precio = sc.nextDouble();
		 
		 System.out.printf("Precio Formateado: %.2f euros%n" , precio);
		 System.out.printf("Precio Formateado: %.4f euros%n" , precio);
		 System.out.printf("Precio Formateado: %.0f euros%n" , precio);
		 
		 sc.close();

	}
}

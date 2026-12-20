package Bloque4_Libro1;

public class TablaAlineada {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		System.out.printf("%-10s %8s %5s%n" , "Producto" , "Precio" , "Stock");
		System.out.printf("%-10s %8s %5s%n" , "--------" , "------" , "-----");
		System.out.printf("%-10s %8.2f %5d%n" , "Pan" , 1.20 , 12);
		System.out.printf("%-10s %8.2f %5d%n" , "Leche" , 1.85 , 2);
		System.out.printf("%-10s %8.2f %5d%n" , "Manzanas" , 3.45 , 123);

	}
}

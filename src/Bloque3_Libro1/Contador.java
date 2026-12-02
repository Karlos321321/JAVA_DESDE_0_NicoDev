package Bloque3_Libro1;

public class Contador {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int contador = 0;
		System.out.println("Inicial: " + contador);
		
		contador++;
		System.out.println("Despues de ++: " + contador);
		
		contador+= 5;
		System.out.println("Despues de +=5: " + contador);
		
		contador/= 2;
		System.out.println("Despues de /=2: " + contador);

		contador--;
		System.out.println("Despues de -=1: " + contador);

	}

}

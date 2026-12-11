package Bloque3_Libro1;

public class Conducir {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		int edad = 22;
		boolean tieneCarnet = true;
		
		boolean puedeConducir = (edad >=18 && tieneCarnet);
		boolean menorOSincarnet = (edad<18 || !tieneCarnet);
		
		System.out.println(puedeConducir);
		System.out.println(menorOSincarnet);

	}

}
